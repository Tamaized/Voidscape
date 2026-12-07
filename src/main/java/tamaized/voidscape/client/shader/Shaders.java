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

	public final RenderPipeline POSITION_COLOR = RenderPipeline.builder(MATRICES_PROJECTION_SNIPPET)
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

	public final RenderPipeline POSITION_TEX_COLOR_NO_DEPTH_WRITE = RenderPipeline.builder(MATRICES_PROJECTION_SNIPPET)
		.withLocation(id("pipeline/position_tex_color_no_depth_write"))
		.withVertexShader("core/position_tex_color")
		.withFragmentShader("core/position_tex_color")
		.withBindGroupLayout(BindGroupLayouts.SAMPLER0)
		.withCull(false)
		.withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
		.withVertexBinding(0, DefaultVertexFormat.POSITION_TEX_COLOR)
		.withPrimitiveTopology(PrimitiveTopology.QUADS)
		.withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
		.build();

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
		.withColorTargetState(new ColorTargetState(BlendFunction.ADDITIVE))
		.withVertexBinding(0, DefaultVertexFormat.ENTITY)
		.withPrimitiveTopology(PrimitiveTopology.QUADS)
		.withDepthStencilState(DepthStencilState.DEFAULT)
		.build();

	public final RenderPipeline VOIDSKY_WINGS = beginWingPipeline()
		.withShaderDefine("WingSpeed", 1.5F)
		.withShaderDefine("WingEffectScale", 1F)
		.build();

	public final RenderPipeline VOIDSKY_WINGS_ZOOM_FAR = beginWingPipeline()
		.withShaderDefine("WingSpeed", 1.5F)
		.withShaderDefine("WingEffectScale", 1.5F)
		.build();

	public final RenderPipeline VOIDSKY_WINGS_FAST = beginWingPipeline()
		.withShaderDefine("WingSpeed", 32.0F)
		.withShaderDefine("WingEffectScale", 1F)
		.build();
	public final RenderPipeline VOIDSKY_WINGS_FAST_ZOOM_VERY_FAR = beginWingPipeline()
		.withShaderDefine("WingSpeed", 32.0F)
		.withShaderDefine("WingEffectScale", 6F)
		.build();

	public final RenderPipeline THUNDER_AURORA = RenderPipeline.builder(RenderPipelines.MATRICES_FOG_SNIPPET, RenderPipelines.GLOBALS_SNIPPET)
		.withLocation(id("pipeline/thunder_aurora"))
		.withVertexShader(id("core/aurora/aurora"))
		.withFragmentShader(id("core/aurora/aurora"))
		.withBindGroupLayout(BindGroupLayout.builder().withUniform(AURORA_UNIFORM, UniformType.UNIFORM_BUFFER).build())
		.withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
		.withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR)
		.withPrimitiveTopology(PrimitiveTopology.QUADS)
		.withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
		.build();

	public final RenderPipeline SHROUD_RIFT = RenderPipeline.builder(MATRICES_PROJECTION_SNIPPET)
		.withLocation(id("pipeline/shroud_rift"))
		.withVertexShader(id("core/shroud_rift/rift"))
		.withFragmentShader(id("core/shroud_rift/rift"))
		.withCull(false)
		.withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
		.withVertexBinding(0, DefaultVertexFormat.POSITION_TEX_COLOR)
		.withPrimitiveTopology(PrimitiveTopology.QUADS)
		.withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
		.build();

	public final RenderPipeline ENTROPIC_RIFT = RenderPipeline.builder(MATRICES_PROJECTION_SNIPPET)
		.withLocation(id("pipeline/shroud_rift"))
		.withVertexShader(id("core/shroud_rift/rift"))
		.withFragmentShader(id("core/shroud_rift/rift_red"))
		.withCull(false)
		.withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
		.withVertexBinding(0, DefaultVertexFormat.POSITION_TEX_COLOR)
		.withPrimitiveTopology(PrimitiveTopology.QUADS)
		.withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
		.build();

	@EventBusPostConstruct
	private void init(IEventBus bus) {
		bus.addListener(RegisterRenderPipelinesEvent.class, event -> {
			event.registerPipeline(POSITION_COLOR);
			event.registerPipeline(POSITION_TEX_COLOR);
			event.registerPipeline(POSITION_TEX_COLOR_NO_DEPTH_WRITE);
			event.registerPipeline(STENCIL_ZERO_POS_COLOR);
			event.registerPipeline(OPTIMAL_ALPHA_LESSTHAN_POS_TEX_COLOR);
			event.registerPipeline(STENCIL_MASKED_GUI);
			event.registerPipeline(VOIDSKY);
			event.registerPipeline(VOIDSKY_ENTITY);
			event.registerPipeline(VOIDSKY_WINGS);
			event.registerPipeline(THUNDER_AURORA);
			event.registerPipeline(SHROUD_RIFT);
		});
	}

	private RenderPipeline.Builder beginWingPipeline() {
		return RenderPipeline.builder(MATRICES_PROJECTION_SNIPPET)
			.withLocation(id("pipeline/voidsky_wings"))
			.withVertexShader(id("core/voidsky/wings"))
			.withFragmentShader(id("core/voidsky/wings"))
			.withBindGroupLayout(BindGroupLayouts.SAMPLER0_SAMPLER1)
			.withCull(false)
			.withColorTargetState(new ColorTargetState(BlendFunction.ADDITIVE))
			.withVertexBinding(0, DefaultVertexFormat.POSITION_TEX_COLOR)
			.withPrimitiveTopology(PrimitiveTopology.QUADS)
			.withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false));
	}

	private Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(Voidscape.MODID, path);
	}

}
