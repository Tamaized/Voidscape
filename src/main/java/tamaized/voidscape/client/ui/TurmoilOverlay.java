package tamaized.voidscape.client.ui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterHudLayersEvent;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.beanification.connector.fml.EventBusPostConstruct;
import tamaized.beanification.connector.fml.RequiresDist;
import tamaized.voidscape.Voidscape;
import tamaized.voidscape.client.shader.Shaders;
import tamaized.voidscape.data.Insanity;
import tamaized.voidscape.registry.ModDataAttachments;

@Component
@RequiresDist(Dist.CLIENT)
public class TurmoilOverlay {

	@Autowired
	@RequiresDist(Dist.CLIENT)
	private Shaders shaders;

	@Autowired
	@RequiresDist(Dist.CLIENT)
	private ModDataAttachments dataAttachments;

	private final Identifier TEXTURE_MASK = Identifier.fromNamespaceAndPath(Voidscape.MODID, "textures/mask/turmoil.png");
	private final Identifier TEXTURE_VOIDIC_INFUSION = Identifier.fromNamespaceAndPath(Voidscape.MODID, "textures/ui/voidic-infusion.png");
	private final Identifier TEXTURE_WATCHING_YOU = Identifier.fromNamespaceAndPath(Voidscape.MODID, "textures/ui/watching-you.png");

	private float deltaTick;
	private float lastDeltaTick;
	private float lastTeleportTick;

	@EventBusPostConstruct
	private void setup(IEventBus modBus, IEventBus bus) {
		bus.addListener(this::tick);
		modBus.addListener(this::renderOverlay);
	}

	private void tick(ClientTickEvent.Post event) {
		if (Minecraft.getInstance().isPaused() || Minecraft.getInstance().level == null)
			return;
		lastDeltaTick = deltaTick;
		if (Minecraft.getInstance().player != null) {
			Insanity data = Minecraft.getInstance().player.getData(dataAttachments.INSANITY);
			if (data.getTeleportTick() >= (lastTeleportTick + 20) || (lastTeleportTick == 0 && data.getTeleportTick() > 0)) {
				Minecraft.getInstance().player.playSound(SoundEvents.CONDUIT_AMBIENT_SHORT, 4F, 1F);
				lastTeleportTick = data.getTeleportTick();
			}
			if (data.getTeleportTick() < lastTeleportTick)
				lastTeleportTick = data.getTeleportTick();
			if (data.getTeleportTick() > deltaTick)
				deltaTick++;
			else if (data.getTeleportTick() < deltaTick)
				deltaTick--;
		}
	}

	private void renderOverlay(RegisterHudLayersEvent event) {
		event.registerAboveAll(Identifier.fromNamespaceAndPath(Voidscape.MODID, "turmoil"), graphics -> {
			Level world = Minecraft.getInstance().level;
			if (world != null && Minecraft.getInstance().player != null) {
				Insanity data = Minecraft.getInstance().player.getData(dataAttachments.INSANITY);
				renderParanoia(graphics, data);
				renderInfusion(graphics, data);
				float partialTick = Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
				float perc = Math.clamp(Mth.lerp(partialTick, lastDeltaTick, deltaTick) / 200F, 0F, 1F);
				if (perc > 0)
					blitFullscreen(graphics, shaders.OPTIMAL_ALPHA_LESSTHAN_POS_TEX_COLOR, TEXTURE_MASK, ARGB.colorFromFloat(perc, 0F, 0F, 0F));
			}
		});
	}

	private void renderParanoia(GuiGraphicsExtractor graphics, Insanity insanity) {
		if (insanity.getParanoia() < 500F)
			return;
		float perc = (insanity.getParanoia() - 500F) / 90F;
		perc = Math.clamp(perc, 0F, 1F);
		perc *= 0.25F;
		float endPerc = (insanity.getParanoia() - 590F) / 10F;
		endPerc = Math.clamp(endPerc, 0F, 1F);
		endPerc *= 0.15F;
		perc += endPerc;
		blitFullscreen(graphics, shaders.POSITION_TEX_COLOR, TEXTURE_WATCHING_YOU,ARGB.colorFromFloat(perc, 1F, 1F, 1F));
	}

	private void renderInfusion(GuiGraphicsExtractor graphics, Insanity insanity) {
		if (insanity.getInfusion() <= 0)
			return;
		float perc = insanity.getInfusion() / 600F;
		perc = Math.clamp(perc, 0F, 1F);
		blitFullscreen(graphics, shaders.POSITION_TEX_COLOR, TEXTURE_VOIDIC_INFUSION,ARGB.colorFromFloat(perc, 0.4F, 0F, 1F));
	}

	private void blitFullscreen(GuiGraphicsExtractor graphics, GuiPipeline pipeline, Identifier texture, int color) {
		int w = graphics.guiWidth();
		int h = graphics.guiHeight();
		graphics.blit(pipeline, texture, 0, 0, 0F, 0F, w, h, w, h, color);
	}

}
