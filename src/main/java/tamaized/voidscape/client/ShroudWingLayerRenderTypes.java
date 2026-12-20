package tamaized.voidscape.client;

import com.google.common.base.Suppliers;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.renderer.blockentity.AbstractEndPortalRenderer;
import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.neoforged.api.distmarker.Dist;
import org.jspecify.annotations.Nullable;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.beanification.connector.fml.RequiresDist;
import tamaized.voidscape.Voidscape;
import tamaized.voidscape.client.shader.Shaders;

import java.util.Locale;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

@Component
@RequiresDist(Dist.CLIENT)
public class ShroudWingLayerRenderTypes {

	@Autowired
	@RequiresDist(Dist.CLIENT)
	private Shaders shaders;

	private final Identifier TEXTURE = Identifier.fromNamespaceAndPath(Voidscape.MODID, "textures/mask/shroud-wing.png");

	public final Supplier<RenderType> WRAPPED_POS_TEX_COLOR = Suppliers.memoize(() -> RenderType.create(
		Voidscape.MODID + "_wings_wrapped",
		renderSetup(shaders::positionTexColorNoDepthWrite).createRenderSetup()
	));

	public final Function<WingVisualType, RenderType> WINGS = Util.memoize((type) -> RenderType.create(
		Voidscape.MODID + "_wings_" + type.name().toLowerCase(Locale.ROOT),
		renderSetup(stage -> type.pipeline.apply(shaders, stage)).withTexture("Sampler1", type.getTexture()).createRenderSetup()
	));

	private RenderSetup.RenderSetupBuilder renderSetup(Function<@Nullable OitStage, RenderPipeline> pipeline) {
		return RenderSetup.builder(pipeline)
			.withTexture("Sampler0", TEXTURE)
			.affectsCrumbling()
			.sortOnUpload()
			.setOutline(RenderSetup.OutlineProperty.AFFECTS_OUTLINE);
	}

	public enum WingVisualType {
		SKY(Shaders::voidskyWings, AbstractEndPortalRenderer.END_PORTAL_LOCATION),
		ARTI(Shaders::voidskyWingsZoomFar, projection("arti")),
		TOXIC(Shaders::voidskyWingsFast, projection("toxic")),
		EYES(Shaders::voidskyWingsFastZoomVeryFar, projection("eyes"));

		private final BiFunction<Shaders, @Nullable OitStage, RenderPipeline> pipeline;

		private final Identifier texture;

		WingVisualType(BiFunction<Shaders, @Nullable OitStage, RenderPipeline> pipeline, Identifier texture) {
			this.pipeline = pipeline;
			this.texture = texture;
		}

		public Identifier getTexture() {
			return texture;
		}

		private static Identifier projection(String name) {
			return Identifier.fromNamespaceAndPath(Voidscape.MODID, "textures/projection/" + name + ".png");
		}
	}

}
