package tamaized.voidscape.client;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import net.minecraft.client.renderer.blockentity.AbstractEndPortalRenderer;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.client.renderer.state.level.SkyRenderState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.CustomSkyboxRenderer;
import net.neoforged.neoforge.client.event.RegisterCustomEnvironmentEffectRendererEvent;
import org.joml.Matrix4fc;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.beanification.connector.fml.EventBusPostConstruct;
import tamaized.beanification.connector.fml.RequiresDist;
import tamaized.voidscape.client.shader.ShaderRenderer;
import tamaized.voidscape.client.shader.Shaders;
import tamaized.voidscape.registry.ModDimensions;
import tamaized.voidscape.util.ByteBufferBuilderFactory;

import java.util.Map;

@Component
@RequiresDist(Dist.CLIENT)
public class VoidSkyRenderer implements CustomSkyboxRenderer {

	@Autowired
	@RequiresDist(Dist.CLIENT)
	private Shaders shaders;

	@Autowired
	@RequiresDist(Dist.CLIENT)
	private ShaderRenderer shaderRenderer;

	@Autowired
	@RequiresDist(Dist.CLIENT)
	private ModDimensions dimensions;

	@Autowired
	@RequiresDist(Dist.CLIENT)
	private ByteBufferBuilderFactory byteBufferBuilderFactory;

	@EventBusPostConstruct
	private void init(IEventBus bus) {
		bus.addListener(RegisterCustomEnvironmentEffectRendererEvent.class, event -> event.registerSkyboxRenderer(dimensions.VOID.identifier(), this));
	}

	private void render() {

		// 4 vertices in a quad, 6 faces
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

			shaderRenderer.draw(shaders.VOIDSKY, buffer.buildOrThrow(), Map.of(
				"Sampler1", AbstractEndPortalRenderer.END_PORTAL_LOCATION
			));
		}
	}

	@Override
	public boolean renderSky(LevelRenderState levelRenderState, SkyRenderState skyRenderState, Matrix4fc modelViewMatrix, GpuBufferSlice skyFog) {
		render();
		return true;
	}

}
