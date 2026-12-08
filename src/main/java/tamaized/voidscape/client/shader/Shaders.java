package tamaized.voidscape.client.shader;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.pipeline.BindGroupLayout;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.UniformType;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.oit.OitPipelineSet;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterRenderPipelinesEvent;
import net.neoforged.neoforge.client.stencil.StencilOperation;
import net.neoforged.neoforge.client.stencil.StencilPerFaceTest;
import net.neoforged.neoforge.client.stencil.StencilTest;
import tamaized.beanification.Component;
import tamaized.beanification.connector.fml.EventBusPostConstruct;
import tamaized.beanification.connector.fml.RequiresDist;
import tamaized.voidscape.Voidscape;

import java.util.Optional;

@Component
@RequiresDist(Dist.CLIENT)
public class Shaders {

	public final String ALPHA_UNIFORM = "VoidscapeAlpha";
	public final String AURORA_UNIFORM = "VoidscapeAurora";

	private final int STENCIL_INDEX = 10;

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

	public final RenderPipeline POSITION_COLOR =RenderPipeline.builder(MATRICES_PROJECTION_SNIPPET)
		.withLocation(id("pipeline/position_color"))
		.withVertexShader("core/position_color")
		.withFragmentShader("core/position_color")
		.withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
		.withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR)
		.withPrimitiveTopology(PrimitiveTopology.QUADS)
		.build();

	public final RenderPipeline POSITION_TEX_COLOR = RenderPipeline.builder(MATRICES_PROJECTION_SNIPPET)
		.withLocation(id("pipeline/position_tex_color"))
		.withVertexShader("core/position_tex_color")
		.withFragmentShader("core/position_tex_color")
		.withBindGroupLayout(BindGroupLayouts.SAMPLER0)
		.withCull(false)
		.withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
		.withVertexBinding(0, DefaultVertexFormat.POSITION_TEX_COLOR)
		.withPrimitiveTopology(PrimitiveTopology.QUADS)
		.withDepthStencilState(DepthStencilState.DEFAULT)
		.build();

	public final RenderPipeline POSITION_TEX_COLOR_NO_DEPTH_WRITE = RenderPipeline.builder(POSITION_TEX_COLOR_SNIPPET)
		.withLocation(id("pipeline/position_tex_color_no_depth_write"))
		.withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
		.withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
		.build();

	public final OitPipelineSet OIT_POSITION_TEX_COLOR_NO_DEPTH_WRITE = OitPipelineSet.builder(
		id("position_tex_color_no_depth_write"),
		RenderPipeline.builder(POSITION_TEX_COLOR_SNIPPET)
	).build();

	public final RenderPipeline STENCIL_ZERO_POS_COLOR = RenderPipeline.builder(MATRICES_PROJECTION_SNIPPET)
		.withLocation(id("pipeline/stencil_zero_pos_color"))
		.withVertexShader("core/position_color")
		.withFragmentShader("core/position_color")
		.withColorTargetState(new ColorTargetState(Optional.empty(), GpuFormat.RGBA8_UNORM, ColorTargetState.WRITE_NONE))
		.withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR)
		.withPrimitiveTopology(PrimitiveTopology.QUADS)
		.withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false, 0F, 0F, new StencilTest(
			new StencilPerFaceTest(StencilOperation.REPLACE, StencilOperation.REPLACE, StencilOperation.REPLACE, CompareOp.ALWAYS_PASS),
			0xFF,
			0xFF,
			0
		)))
		.build();

	public final RenderPipeline OPTIMAL_ALPHA_LESSTHAN_POS_TEX_COLOR = RenderPipeline.builder(MATRICES_PROJECTION_SNIPPET)
		.withLocation(id("pipeline/optimal_alpha_lessthan_pos_tex_color"))
		.withVertexShader(id("core/optimal_alpha/pos_tex_color"))
		.withFragmentShader(id("core/optimal_alpha/pos_tex_color"))
		.withBindGroupLayout(BindGroupLayouts.SAMPLER0)
		.withBindGroupLayout(BindGroupLayout.builder().withUniform(ALPHA_UNIFORM, UniformType.UNIFORM_BUFFER).build())
		.withColorTargetState(new ColorTargetState(Optional.empty(), GpuFormat.RGBA8_UNORM, ColorTargetState.WRITE_NONE))
		.withVertexBinding(0, DefaultVertexFormat.POSITION_TEX_COLOR)
		.withPrimitiveTopology(PrimitiveTopology.QUADS)
		.withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false, 0F, 0F, new StencilTest(
			new StencilPerFaceTest(StencilOperation.KEEP, StencilOperation.KEEP, StencilOperation.REPLACE, CompareOp.ALWAYS_PASS),
			0xFF,
			0xFF,
			STENCIL_INDEX
		)))
		.build();

	public final RenderPipeline STENCIL_MASKED_GUI = RenderPipeline.builder(RenderPipelines.GUI_SNIPPET)
		.withLocation(id("pipeline/stencil_masked_gui"))
		.withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false, 0F, 0F, new StencilTest(
			new StencilPerFaceTest(StencilOperation.KEEP, StencilOperation.KEEP, StencilOperation.KEEP, CompareOp.EQUAL),
			0xFF,
			0x00,
			STENCIL_INDEX
		)))
		.build();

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

	public final RenderPipeline VOIDSKY_WINGS = beginWingPipeline()
		.withShaderDefine("WingSpeed", 1.5F)
		.withShaderDefine("WingEffectScale", 1F)
		.build();

	public final OitPipelineSet OIT_VOIDSKY_WINGS = buildWingOitPipelines("voidsky_wings", 1.5F, 1F);

	public final RenderPipeline VOIDSKY_WINGS_ZOOM_FAR = beginWingPipeline()
		.withShaderDefine("WingSpeed", 1.5F)
		.withShaderDefine("WingEffectScale", 1.5F)
		.build();

	public final OitPipelineSet OIT_VOIDSKY_WINGS_ZOOM_FAR = buildWingOitPipelines("voidsky_wings_zoom_far", 1.5F, 1.5F);

	public final RenderPipeline VOIDSKY_WINGS_FAST = beginWingPipeline()
		.withShaderDefine("WingSpeed", 32.0F)
		.withShaderDefine("WingEffectScale", 1F)
		.build();

	public final OitPipelineSet OIT_VOIDSKY_WINGS_FAST = buildWingOitPipelines("voidsky_wings_fast", 32.0F, 1F);

	public final RenderPipeline VOIDSKY_WINGS_FAST_ZOOM_VERY_FAR = beginWingPipeline()
		.withShaderDefine("WingSpeed", 32.0F)
		.withShaderDefine("WingEffectScale", 6F)
		.build();

	public final OitPipelineSet OIT_VOIDSKY_WINGS_FAST_ZOOM_VERY_FAR = buildWingOitPipelines("voidsky_wings_fast_zoom_very_far", 32.0F, 6F);

	public final RenderPipeline THUNDER_AURORA = RenderPipeline.builder(AURORA_SNIPPET)
		.withLocation(id("pipeline/thunder_aurora"))
		.withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
		.withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
		.build();

	public final OitPipelineSet OIT_THUNDER_AURORA = OitPipelineSet.builder(
		id("thunder_aurora"),
		RenderPipeline.builder(AURORA_SNIPPET)
	).build();

	public final RenderPipeline SHROUD_RIFT = beginRiftPipeline()
		.withLocation(id("pipeline/shroud_rift"))
		.withFragmentShader(id("core/shroud_rift/rift"))
		.build();

	public final OitPipelineSet OIT_SHROUD_RIFT = buildRiftOitPipelines("shroud_rift", "core/shroud_rift/rift");

	public final RenderPipeline ENTROPIC_RIFT = beginRiftPipeline()
		.withLocation(id("pipeline/entropic_rift"))
		.withFragmentShader(id("core/shroud_rift/rift_red"))
		.build();

	public final OitPipelineSet OIT_ENTROPIC_RIFT = buildRiftOitPipelines("entropic_rift", "core/shroud_rift/rift_red");

	@EventBusPostConstruct
	private void init(IEventBus bus) {
		bus.addListener(RegisterRenderPipelinesEvent.class, event -> {
			event.registerPipeline(POSITION_COLOR);
			event.registerPipeline(POSITION_TEX_COLOR);
			event.registerPipeline(POSITION_TEX_COLOR_NO_DEPTH_WRITE);
			event.registerOitPipelineSet(OIT_POSITION_TEX_COLOR_NO_DEPTH_WRITE);
			event.registerPipeline(STENCIL_ZERO_POS_COLOR);
			event.registerPipeline(OPTIMAL_ALPHA_LESSTHAN_POS_TEX_COLOR);
			event.registerPipeline(STENCIL_MASKED_GUI);
			event.registerPipeline(VOIDSKY);
			event.registerPipeline(VOIDSKY_ENTITY);
			event.registerPipeline(VOIDSKY_WINGS);
			event.registerOitPipelineSet(OIT_VOIDSKY_WINGS);
			event.registerOitPipelineSet(OIT_VOIDSKY_WINGS_ZOOM_FAR);
			event.registerOitPipelineSet(OIT_VOIDSKY_WINGS_FAST);
			event.registerOitPipelineSet(OIT_VOIDSKY_WINGS_FAST_ZOOM_VERY_FAR);
			event.registerPipeline(THUNDER_AURORA);
			event.registerOitPipelineSet(OIT_THUNDER_AURORA);
			event.registerPipeline(SHROUD_RIFT);
			event.registerOitPipelineSet(OIT_SHROUD_RIFT);
			event.registerPipeline(ENTROPIC_RIFT);
			event.registerOitPipelineSet(OIT_ENTROPIC_RIFT);
		});
	}

	private RenderPipeline.Builder beginWingPipeline() {
		return RenderPipeline.builder(WING_SNIPPET)
			.withLocation(id("pipeline/voidsky_wings"))
			.withColorTargetState(new ColorTargetState(BlendFunction.ADDITIVE))
			.withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false));
	}

	private OitPipelineSet buildWingOitPipelines(String name, float speed, float effectScale) {
		return OitPipelineSet.builder(
			id(name),
			RenderPipeline.builder(WING_SNIPPET)
				.withShaderDefine("OIT_ADDITIVE")
				.withShaderDefine("WingSpeed", speed)
				.withShaderDefine("WingEffectScale", effectScale)
		).build();
	}

	private RenderPipeline.Builder beginRiftPipeline() {
		return RenderPipeline.builder(RIFT_SNIPPET)
			.withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
			.withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false));
	}

	private OitPipelineSet buildRiftOitPipelines(String name, String fragmentShader) {
		return OitPipelineSet.builder(
			id(name),
			RenderPipeline.builder(RIFT_SNIPPET).withFragmentShader(id(fragmentShader))
		).build();
	}

	private Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(Voidscape.MODID, path);
	}

}
