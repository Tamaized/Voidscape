package tamaized.voidscape.client;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.util.Mth;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.PrepareRenderBuffersEvent;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import org.joml.Vector4f;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.beanification.connector.fml.EventBusPostConstruct;
import tamaized.beanification.connector.fml.RequiresDist;
import tamaized.voidscape.client.shader.ShaderRenderer;
import tamaized.voidscape.client.shader.Shaders;
import tamaized.voidscape.registry.ModBiomes;
import tamaized.voidscape.util.ByteBufferBuilderFactory;

@Component
@RequiresDist(Dist.CLIENT)
public class ThunderAuroraRenderer {

	@Autowired
	@RequiresDist(Dist.CLIENT)
	private ModBiomes biomes;

	@Autowired
	@RequiresDist(Dist.CLIENT)
	private ShaderRenderer shaderRenderer;

	@Autowired
	@RequiresDist(Dist.CLIENT)
	private Shaders shaders;

	@Autowired
	@RequiresDist(Dist.CLIENT)
	private ByteBufferBuilderFactory byteBufferBuilderFactory;

	private int aurora, lastAurora;

	@EventBusPostConstruct(EventBusPostConstruct.Bus.GAME)
	private void setup(IEventBus bus) {
		bus.addListener(ClientTickEvent.Post.class, event -> {
			Minecraft mc = Minecraft.getInstance();

			if (mc.isPaused())
				return;

			lastAurora = aurora;
			if (mc.level != null && mc.getCameraEntity() != null) {
				Holder<Biome> biome = mc.level.getBiome(mc.getCameraEntity().blockPosition());
				if (biome.is(biomes.THUNDER_FOREST) || biome.is(biomes.THUNDERSPIRES))
					aurora++;
				else
					aurora--;
				aurora = Mth.clamp(aurora, 0, 60);
			} else {
				aurora = 0;
			}
		});
		bus.addListener(PrepareRenderBuffersEvent.class, event -> {
			if (aurora > 0 || lastAurora > 0) {
				Minecraft mc = Minecraft.getInstance();
				try (ByteBufferBuilder byteBufferBuilder = byteBufferBuilderFactory.quad(DefaultVertexFormat.POSITION_COLOR, 1)) {
					BufferBuilder buffer = new BufferBuilder(byteBufferBuilder, PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_COLOR);

					final float scale = 2048F * (mc.options.getEffectiveRenderDistance() * 16F / 32F);
					Vec3 pos = event.getLevelRenderState().cameraRenderState.pos;
					float y = (float) (256F - pos.y());
					buffer.addVertex(-scale, y, scale).setColor(1F, 1F, 1F, 1F);
					buffer.addVertex(-scale, y, -scale).setColor(1F, 1F, 1F, 1F);
					buffer.addVertex(scale, y, -scale).setColor(1F, 1F, 1F, 1F);
					buffer.addVertex(scale, y, scale).setColor(1F, 1F, 1F, 1F);

					shaderRenderer.prepareAurora(buffer.buildOrThrow());
				}
			}
		});
		bus.addListener(RenderLevelStageEvent.AfterWeather.class, event -> drawAurora(
			event.getLevelRenderState().cameraRenderState.pos,
			event.getRenderPass(),
			shaders.THUNDER_AURORA
		));
		bus.addListener(RenderLevelStageEvent.OitTranslucent.class, event -> drawAurora(
			event.getLevelRenderState().cameraRenderState.pos,
			event.getRenderPass(),
			shaders.OIT_THUNDER_AURORA.getPipeline(event.getOitStage())
		));
	}

	private void drawAurora(Vec3 cameraPos, RenderPass pass, RenderPipeline pipeline) {
		Minecraft mc = Minecraft.getInstance();
		if (mc.level == null)
			return;

		if (aurora > 0 || lastAurora > 0) {
			float alpha = Mth.lerp(mc.getDeltaTracker().getGameTimeDeltaTicks(), lastAurora, aurora) / 60F * 0.5F;
			shaderRenderer.drawAurora(
				pass,
				pipeline,
				new Vector4f(1F, 1F, 1F, alpha),
				Mth.abs((int) mc.level.getBiomeManager().biomeZoomSeed),
				(float) cameraPos.x(),
				(float) cameraPos.y(),
				(float) cameraPos.z()
			);
		}
	}

}
