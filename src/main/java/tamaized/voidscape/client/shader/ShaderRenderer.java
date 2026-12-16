package tamaized.voidscape.client.shader;

import com.google.common.base.Suppliers;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPassLayout;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.DynamicGpuData;
import net.minecraft.client.renderer.DynamicGpuDataStorage;
import net.minecraft.client.renderer.DynamicGpuDataStorageMapped;
import net.minecraft.client.renderer.RenderPassLayouts;
import net.minecraft.client.renderer.texture.TextureHandle;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RenderFrameEvent;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.joml.Vector4fc;
import org.jspecify.annotations.Nullable;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.beanification.connector.fml.EventBusPostConstruct;
import tamaized.beanification.connector.fml.RequiresDist;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.function.Supplier;

@Component
@RequiresDist(Dist.CLIENT)
public class ShaderRenderer {

	@Autowired
	@RequiresDist(Dist.CLIENT)
	private Shaders shaders;

	private final Vector4fc noColorModulation = new Vector4f(1F, 1F, 1F, 1F);

	private final Supplier<DynamicGpuDataStorage<AlphaUniform>> alphaStorage = Suppliers.memoize(() ->
		new DynamicGpuDataStorageMapped<>("Voidscape Alpha UBO", AlphaUniform.SIZE, GpuBuffer.USAGE_UNIFORM, 2));

	private final Supplier<DynamicGpuDataStorage<AuroraUniform>> auroraStorage = Suppliers.memoize(() ->
		new DynamicGpuDataStorageMapped<>("Voidscape Aurora UBO", AuroraUniform.SIZE, GpuBuffer.USAGE_UNIFORM, 2));

	@Nullable
	private GpuBuffer auroraVertexBuffer;

	@Nullable
	private PrimitiveTopology auroraTopology;

	private int auroraIndexCount;

	@EventBusPostConstruct(EventBusPostConstruct.Bus.GAME)
	private void init(IEventBus gameBus) {
		gameBus.addListener(RenderFrameEvent.Post.class, _ -> {
			alphaStorage.get().endFrame();
			auroraStorage.get().endFrame();
		});
	}

	public void draw(RenderPipeline pipeline, MeshData mesh) {
		draw(pipeline, mesh, noColorModulation, Map.of(), null, null);
	}

	public void draw(RenderPipeline pipeline, MeshData mesh, Map<String, Identifier> textures) {
		draw(pipeline, mesh, noColorModulation, textures, null, null);
	}

	public void draw(RenderPipeline pipeline, MeshData mesh, Vector4fc colorModulator) {
		draw(pipeline, mesh, colorModulator, Map.of(), null, null);
	}

	public void drawOptimalAlpha(RenderPipeline pipeline, MeshData mesh, Vector4fc colorModulator, Map<String, Identifier> textures, float alpha) {
		draw(pipeline, mesh, colorModulator, textures, shaders.ALPHA_UNIFORM, alphaStorage.get().writeData(new AlphaUniform(alpha)));
	}

	public void prepareAurora(MeshData mesh) {
		GpuDevice device = RenderSystem.getDevice();
		try (mesh) {
			ByteBuffer vertices = mesh.vertexBuffer();
			if (auroraVertexBuffer == null || auroraVertexBuffer.size() < vertices.remaining()) {
				if (auroraVertexBuffer != null)
					auroraVertexBuffer.close();
				auroraVertexBuffer = device.createBuffer(() -> "Voidscape aurora vertices", GpuBuffer.USAGE_VERTEX | GpuBuffer.USAGE_COPY_DST, vertices.remaining());
			}
			device.createCommandEncoder().writeToBuffer(auroraVertexBuffer.slice(), vertices);
			auroraTopology = mesh.drawState().primitiveTopology();
			auroraIndexCount = mesh.drawState().indexCount();
		}
		RenderSystem.getSequentialBuffer(auroraTopology).requestIndexCount(auroraIndexCount);
	}

	public void drawAurora(RenderPass pass, RenderPipeline pipeline, Vector4fc colorModulator, int seed, float x, float y, float z) {
		if (auroraVertexBuffer == null || auroraTopology == null)
			return;
		RenderSystem.AutoStorageIndexBuffer sequential = RenderSystem.getSequentialBuffer(auroraTopology);
		pass.setPipeline(RenderSystem.getCompiledPipeline(pipeline, pass.activeSubpass()));
		RenderSystem.bindDefaultUniforms(pass);
		pass.setUniform("DynamicTransforms", writeTransform(colorModulator));
		pass.setUniform(shaders.AURORA_UNIFORM, auroraStorage.get().writeData(new AuroraUniform(seed, x, y, z)));
		pass.setVertexBuffer(0, auroraVertexBuffer.slice());
		pass.setIndexBuffer(sequential.getBuffer(), sequential.type());
		pass.drawIndexed(auroraIndexCount, 1, 0, 0, 0);
	}

	private void draw(RenderPipeline pipeline, MeshData mesh, Vector4fc colorModulator, Map<String, Identifier> textures, @Nullable String uniformName, @Nullable GpuBufferSlice uniform) {
		GpuDevice device = RenderSystem.getDevice();
		GpuBufferSlice transforms = writeTransform(colorModulator);
		try (mesh) {
			MeshData.DrawState drawState = mesh.drawState();
			ByteBuffer indices = mesh.indexBuffer();
			RenderTarget mainRenderTarget = Minecraft.getInstance().gameRenderer.mainRenderTarget();
			GpuTextureView colorTextureView = mainRenderTarget.getColorTextureView();
			if (colorTextureView == null)
				return;
			GpuTextureView depthTextureView = pipeline.wantsDepthTexture() ? mainRenderTarget.getDepthTextureView() : null;
			RenderPassLayout layout = depthTextureView == null ? RenderPassLayouts.COLOR_ONLY : RenderPassLayout.simple(
				"Voidscape Color + Depth",
				colorTextureView.texture().getFormat(),
				depthTextureView.texture().getFormat()
			);
			TextureManager textureManager = Minecraft.getInstance().getTextureManager();
			Map<String, TextureHandle> resolvedTextures = new HashMap<>(textures.size());
			textures.forEach((name, location) -> resolvedTextures.put(name, textureManager.getTexture(location)));
			try (GpuBuffer ownedIndexBuffer = indices == null ? null : device.createBuffer(() -> "Voidscape shader indices", GpuBuffer.USAGE_INDEX, indices);
				 GpuBuffer vertexBuffer = device.createBuffer(() -> "Voidscape shader vertices", GpuBuffer.USAGE_VERTEX, mesh.vertexBuffer());
				 RenderPass pass = device.createCommandEncoder().createRenderPass(
					 () -> pipeline.getLocation().toString(),
					 layout,
					 colorTextureView,
					 Optional.empty(),
					 depthTextureView,
					 OptionalDouble.empty())
			) {
				pass.setPipeline(RenderSystem.getCompiledPipeline(pipeline, pass.activeSubpass()));
				resolvedTextures.forEach((name, texture) -> pass.setUniform(name, texture.textureView(), texture.sampler()));
				RenderSystem.bindDefaultUniforms(pass);
				pass.setUniform("DynamicTransforms", transforms);
				if (uniformName != null && uniform != null)
					pass.setUniform(uniformName, uniform);
				pass.setVertexBuffer(0, vertexBuffer.slice());
				if (ownedIndexBuffer == null) {
					RenderSystem.AutoStorageIndexBuffer sequential = RenderSystem.getSequentialBuffer(drawState.primitiveTopology());
					pass.setIndexBuffer(sequential.getBuffer(drawState.indexCount()), sequential.type());
				} else {
					pass.setIndexBuffer(ownedIndexBuffer, drawState.indexType());
				}
				pass.drawIndexed(drawState.indexCount(), 1, 0, 0, 0);
			}
		}
	}

	private GpuBufferSlice writeTransform(Vector4fc colorModulator) {
		return RenderSystem.getDynamicUniforms().writeTransform(new DynamicGpuData.Transform(
			RenderSystem.getModelViewMatrixCopy(),
			colorModulator,
			new Vector3f(),
			new Matrix4f()
		));
	}

	private record AlphaUniform(float alpha) implements DynamicGpuDataStorage.DynamicGpuData {

		private static final int SIZE = new Std140SizeCalculator().putFloat().get();

		@Override
		public void write(ByteBuffer buffer) {
			Std140Builder.intoBuffer(buffer).putFloat(alpha);
		}

	}

	private record AuroraUniform(int seed, float x, float y, float z) implements DynamicGpuDataStorage.DynamicGpuData {

		private static final int SIZE = new Std140SizeCalculator().putInt().putVec3().get();

		@Override
		public void write(ByteBuffer buffer) {
			Std140Builder.intoBuffer(buffer).putInt(seed).putVec3(x, y, z);
		}

	}

}
