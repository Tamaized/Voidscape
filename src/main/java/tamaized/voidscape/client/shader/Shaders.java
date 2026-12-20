package tamaized.voidscape.client.shader;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.UniformType;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.RenderPassLayouts;
import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterRenderPipelinesEvent;
import org.jspecify.annotations.Nullable;
import tamaized.beanification.Component;
import tamaized.beanification.connector.fml.EventBusPostConstruct;
import tamaized.beanification.connector.fml.RequiresDist;
import tamaized.voidscape.Voidscape;

import java.util.function.Function;
import java.util.function.Supplier;

@Component
@RequiresDist(Dist.CLIENT)
public class Shaders {

	public final String AURORA_UNIFORM = "VoidscapeAurora";

	private final RenderPipeline.Snippet MATRICES_PROJECTION_SNIPPET = RenderPipeline.builder(RenderPipelines.GLOBALS_SNIPPET)
		.withBindGroupLayout(BindGroupLayouts.PROJECTION)
		.withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS)
		.buildSnippet();

	private final RenderPipeline.Snippet WING_SNIPPET = RenderPipeline.builder(MATRICES_PROJECTION_SNIPPET)
		.withVertexShader(id("core/voidsky/wings"))
		.withFragmentShader(id("core/voidsky/wings"))
		.withBindGroupLayout(BindGroupLayouts.SAMPLER0_SAMPLER1)
		.withCull(false)
		.withVertexBinding(0, DefaultVertexFormat.POSITION_TEX_COLOR)
		.withPrimitiveTopology(PrimitiveTopology.QUADS)
		.buildSnippet();

	private final RenderPipeline.Snippet RIFT_SNIPPET = RenderPipeline.builder(MATRICES_PROJECTION_SNIPPET)
		.withVertexShader(id("core/shroud_rift/rift"))
		.withCull(false)
		.withVertexBinding(0, DefaultVertexFormat.POSITION_TEX_COLOR)
		.withPrimitiveTopology(PrimitiveTopology.QUADS)
		.buildSnippet();

	private final RenderPipeline.Snippet POSITION_TEX_COLOR_SNIPPET = RenderPipeline.builder(MATRICES_PROJECTION_SNIPPET)
		.withVertexShader("core/position_tex_color")
		.withFragmentShader(id("core/position_tex_color"))
		.withBindGroupLayout(BindGroupLayouts.SAMPLER0)
		.withCull(false)
		.withVertexBinding(0, DefaultVertexFormat.POSITION_TEX_COLOR)
		.withPrimitiveTopology(PrimitiveTopology.QUADS)
		.buildSnippet();

	private final RenderPipeline.Snippet AURORA_SNIPPET = RenderPipeline.builder(RenderPipelines.MATRICES_FOG_SNIPPET, RenderPipelines.GLOBALS_SNIPPET)
		.withVertexShader(id("core/aurora/aurora"))
		.withFragmentShader(id("core/aurora/aurora"))
		.withBindGroupLayout(BindGroupLayout.builder().withUniform(AURORA_UNIFORM, UniformType.UNIFORM_BUFFER).build())
		.withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR)
		.withPrimitiveTopology(PrimitiveTopology.QUADS)
		.buildSnippet();

	public final GuiPipeline POSITION_TEX_COLOR = GuiPipeline.of(() -> RenderPipeline.builder(MATRICES_PROJECTION_SNIPPET)
		.withLocation(id("pipeline/position_tex_color"))
		.withVertexShader("core/position_tex_color")
		.withFragmentShader("core/position_tex_color")
		.withBindGroupLayout(BindGroupLayouts.SAMPLER0)
		.withCull(false)
		.withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
		.withVertexBinding(0, DefaultVertexFormat.POSITION_TEX_COLOR)
		.withPrimitiveTopology(PrimitiveTopology.QUADS)
		.build());

	public final GuiPipeline OPTIMAL_ALPHA_LESSTHAN_POS_TEX_COLOR = GuiPipeline.of(() -> RenderPipeline.builder(MATRICES_PROJECTION_SNIPPET)
		.withLocation(id("pipeline/optimal_alpha_lessthan_pos_tex_color"))
		.withVertexShader(id("core/optimal_alpha/pos_tex_color"))
		.withFragmentShader(id("core/optimal_alpha/pos_tex_color"))
		.withBindGroupLayout(BindGroupLayouts.SAMPLER0)
		.withColorTargetState(ColorTargetState.DEFAULT)
		.withVertexBinding(0, DefaultVertexFormat.POSITION_TEX_COLOR)
		.withPrimitiveTopology(PrimitiveTopology.QUADS)
		.build());

	public final RenderPipeline VOIDSKY = RenderPipeline.builder(MATRICES_PROJECTION_SNIPPET)
		.withLocation(id("pipeline/voidsky"))
		.withVertexShader(id("core/voidsky/sky"))
		.withFragmentShader(id("core/voidsky/sky"))
		.withBindGroupLayout(BindGroupLayouts.SAMPLER1)
		.withColorTargetState(new ColorTargetState(BlendFunction.ADDITIVE))
		.withVertexBinding(0, DefaultVertexFormat.POSITION)
		.withPrimitiveTopology(PrimitiveTopology.QUADS)
		.build();

	public final RenderPipeline VOIDSKY_ENTITY = RenderPipeline.builder(MATRICES_PROJECTION_SNIPPET)
		.withLocation(id("pipeline/voidsky_entity"))
		.withVertexShader(id("core/voidsky/entity"))
		.withFragmentShader(id("core/voidsky/entity"))
		.withBindGroupLayout(BindGroupLayouts.SAMPLER1)
		.withColorTargetState(ColorTargetState.DEFAULT)
		.withVertexBinding(0, DefaultVertexFormat.ENTITY)
		.withPrimitiveTopology(PrimitiveTopology.QUADS)
		.withDepthStencilState(DepthStencilState.DEFAULT)
		.build();

	@EventBusPostConstruct
	private void init(IEventBus bus) {
		bus.addListener(RegisterRenderPipelinesEvent.class, event -> {
			event.registerStaticPipeline(POSITION_TEX_COLOR.pipeline(), RenderPassLayouts.COLOR_ONLY);
			event.registerStaticPipeline(OPTIMAL_ALPHA_LESSTHAN_POS_TEX_COLOR.pipeline(), RenderPassLayouts.COLOR_ONLY);
			event.registerStaticPipeline(VOIDSKY, RenderPassLayouts.COLOR_ONLY);
			event.registerStaticPipeline(VOIDSKY_ENTITY, RenderPassLayouts.COLOR_DEPTH);
			event.registerDynamicPipelines((registrar, _) -> {
				registerOitPipeline(registrar, this::positionTexColorNoDepthWrite);
				registerOitPipeline(registrar, this::voidskyWings);
				registerOitPipeline(registrar, this::voidskyWingsZoomFar);
				registerOitPipeline(registrar, this::voidskyWingsFast);
				registerOitPipeline(registrar, this::voidskyWingsFastZoomVeryFar);
				registerOitPipeline(registrar, this::thunderAurora);
				registerOitPipeline(registrar, this::shroudRift);
				registerOitPipeline(registrar, this::entropicRift);
			});
		});
	}

	private void registerOitPipeline(RegisterRenderPipelinesEvent.DynamicPipelineRegistrar registrar, Function<@Nullable OitStage, RenderPipeline> pipeline) {
		registrar.register(pipeline.apply(null), RenderPassLayouts.COLOR_DEPTH);
		registrar.registerOit(pipeline);
	}

	public RenderPipeline positionTexColorNoDepthWrite(@Nullable OitStage stage) {
		return oitPipeline("position_tex_color_no_depth_write", stage, false, () -> RenderPipeline.builder(POSITION_TEX_COLOR_SNIPPET));
	}

	public RenderPipeline voidskyWings(@Nullable OitStage stage) {
		return wingPipeline("voidsky_wings", stage, 1.5F, 1F);
	}

	public RenderPipeline voidskyWingsZoomFar(@Nullable OitStage stage) {
		return wingPipeline("voidsky_wings_zoom_far", stage, 1.5F, 1.5F);
	}

	public RenderPipeline voidskyWingsFast(@Nullable OitStage stage) {
		return wingPipeline("voidsky_wings_fast", stage, 32F, 1F);
	}

	public RenderPipeline voidskyWingsFastZoomVeryFar(@Nullable OitStage stage) {
		return wingPipeline("voidsky_wings_fast_zoom_very_far", stage, 32F, 6F);
	}

	public RenderPipeline thunderAurora(@Nullable OitStage stage) {
		return oitPipeline("thunder_aurora", stage, false, () -> RenderPipeline.builder(AURORA_SNIPPET));
	}

	public RenderPipeline shroudRift(@Nullable OitStage stage) {
		return riftPipeline("shroud_rift", stage, "core/shroud_rift/rift");
	}

	public RenderPipeline entropicRift(@Nullable OitStage stage) {
		return riftPipeline("entropic_rift", stage, "core/shroud_rift/rift_red");
	}

	private RenderPipeline wingPipeline(String name, @Nullable OitStage stage, float speed, float effectScale) {
		return oitPipeline(name, stage, true, () -> RenderPipeline.builder(WING_SNIPPET)
			.withShaderDefine("WingSpeed", speed)
			.withShaderDefine("WingEffectScale", effectScale)
		);
	}

	private RenderPipeline riftPipeline(String name, @Nullable OitStage stage, String fragmentShader) {
		return oitPipeline(name, stage, false, () -> RenderPipeline.builder(RIFT_SNIPPET).withFragmentShader(id(fragmentShader)));
	}

	private RenderPipeline oitPipeline(String name, @Nullable OitStage oitStage, boolean additive, Supplier<RenderPipeline.Builder> builder) {
		Identifier id = id(name);
		return RenderPipelines.dynamicPipeline(oitStage, id, stage -> RenderPipelines.finishDynamicPipeline(
			builder.get(),
			id,
			true,
			stage,
			nonOitBuilder -> nonOitBuilder
				.withColorTargetState(new ColorTargetState(additive ? BlendFunction.ADDITIVE : BlendFunction.TRANSLUCENT))
				.withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false)),
			oitBuilder -> {
				if (additive)
					oitBuilder.withShaderDefine("OIT_ADDITIVE");
			},
			null,
			null
		));
	}

	private Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(Voidscape.MODID, path);
	}

}
