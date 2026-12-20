package tamaized.voidscape.client;

import com.google.common.base.Suppliers;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.blockentity.AbstractEndPortalRenderer;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.client.renderer.state.level.SkyRenderState;
import net.minecraft.client.renderer.texture.TextureHandle;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.CustomSkyboxRenderer;
import net.neoforged.neoforge.client.registries.NeoForgeClientRegistries;
import net.neoforged.neoforge.registries.RegisterEvent;
import org.joml.Matrix4fc;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.beanification.connector.fml.EventBusPostConstruct;
import tamaized.beanification.connector.fml.RequiresDist;
import tamaized.voidscape.client.shader.Shaders;
import tamaized.voidscape.registry.ModDimensions;
import tamaized.voidscape.util.ByteBufferBuilderFactory;

import java.util.function.Supplier;

@Component
@RequiresDist(Dist.CLIENT)
public class VoidSkyRenderer implements CustomSkyboxRenderer {

	@Autowired
	@RequiresDist(Dist.CLIENT)
	private Shaders shaders;

	@Autowired
	@RequiresDist(Dist.CLIENT)
	private ModDimensions dimensions;

	@Autowired
	@RequiresDist(Dist.CLIENT)
	private ByteBufferBuilderFactory byteBufferBuilderFactory;

	private final Supplier<GpuBuffer> vertexBuffer = Suppliers.memoize(() -> {
		try (ByteBufferBuilder byteBufferBuilder = byteBufferBuilderFactory.quad(DefaultVertexFormat.POSITION, 6)) {
			BufferBuilder buffer = new BufferBuilder(byteBufferBuilder, PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);

			float diameter = 200.0F;
			float radius = diameter / 2F;

			float x = -radius;
			float y = -radius;
			float z = -radius;

			buffer.addVertex(x, y, z);
			buffer.addVertex(x + diameter, y, z);
			buffer.addVertex(x + diameter, y + diameter, z);
			buffer.addVertex(x, y + diameter, z);

			buffer.addVertex(x, y + diameter, z + diameter);
			buffer.addVertex(x + diameter, y + diameter, z + diameter);
			buffer.addVertex(x + diameter, y, z + diameter);
			buffer.addVertex(x, y, z + diameter);

			buffer.addVertex(x, y + diameter, z);
			buffer.addVertex(x, y + diameter, z + diameter);
			buffer.addVertex(x, y, z + diameter);
			buffer.addVertex(x, y, z);

			buffer.addVertex(x + diameter, y, z);
			buffer.addVertex(x + diameter, y, z + diameter);
			buffer.addVertex(x + diameter, y + diameter, z + diameter);
			buffer.addVertex(x + diameter, y + diameter, z);

			buffer.addVertex(x, y + diameter, z);
			buffer.addVertex(x + diameter, y + diameter, z);
			buffer.addVertex(x + diameter, y + diameter, z + diameter);
			buffer.addVertex(x, y + diameter, z + diameter);

			buffer.addVertex(x, y, z + diameter);
			buffer.addVertex(x + diameter, y, z + diameter);
			buffer.addVertex(x + diameter, y, z);
			buffer.addVertex(x, y, z);

			try (MeshData mesh = buffer.buildOrThrow()) {
				return RenderSystem.getDevice().createBuffer(() -> "Voidscape void sky vertices", GpuBuffer.USAGE_VERTEX, mesh.vertexBuffer());
			}
		}
	});

	@EventBusPostConstruct
	private void init(IEventBus bus) {
		bus.addListener(RegisterEvent.class, event -> event.register(NeoForgeClientRegistries.Keys.CUSTOM_SKYBOX_RENDERER, dimensions.VOID.identifier(), () -> this));
	}

	@Override
	public boolean renderSky(RenderPass renderPass, LevelRenderState levelRenderState, SkyRenderState skyRenderState, Matrix4fc modelViewMatrix) {
		RenderSystem.AutoStorageIndexBuffer sequential = RenderSystem.getSequentialBuffer(PrimitiveTopology.QUADS);
		GpuBuffer indexBuffer = sequential.getBuffer(36);
		TextureHandle texture = Minecraft.getInstance().getTextureManager().getTexture(AbstractEndPortalRenderer.END_PORTAL_LOCATION);
		renderPass.setPipeline(RenderSystem.getCompiledPipeline(shaders.VOIDSKY, renderPass.activeSubpass()));
		RenderSystem.bindDefaultUniforms(renderPass);
		renderPass.setUniform("DynamicTransforms", RenderSystem.getDynamicUniforms().writeTransform(RenderSystem.getModelViewMatrixCopy()));
		renderPass.setUniform("Sampler1", texture.textureView(), texture.sampler());
		renderPass.setVertexBuffer(0, vertexBuffer.get().slice());
		renderPass.setIndexBuffer(indexBuffer, sequential.type());
		renderPass.drawIndexed(36, 1, 0, 0, 0);
		return true;
	}

}
