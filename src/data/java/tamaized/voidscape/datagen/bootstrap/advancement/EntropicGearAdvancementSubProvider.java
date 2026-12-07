package tamaized.voidscape.datagen.bootstrap.advancement;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.data.worldgen.BootstrapContext;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.voidscape.registry.ModItemComponentDirectory;

@Component
public class EntropicGearAdvancementSubProvider extends AbstractAdvancementSubProvider {

	@Autowired
	private EntropicRiftCloseAdvancementSubProvider parent;

	@Autowired
	private ModItemComponentDirectory items;

	@Override
	protected String name() {
		return "entropic_gear";
	}

	@Override
	public AdvancementHolder make(BootstrapContext<Advancement> output) {
		return Advancement.Builder.advancement()
			.parent(parent.getOrMake(output))
			.display(
				items.toolSetComponentDirectory().entropicToolSet().ENTROPIC_AXE.get(),
				title(),
				description(),
				AdvancementType.CHALLENGE,
				true,
				true,
				false
			)
			.requirements(AdvancementRequirements.Strategy.AND)
			.addCriterion("entropic_axe", InventoryChangeTrigger.TriggerInstance.hasItems(
				items.toolSetComponentDirectory().entropicToolSet().ENTROPIC_AXE.get()
			))
			.addCriterion("entropic_shield", InventoryChangeTrigger.TriggerInstance.hasItems(
				items.toolSetComponentDirectory().entropicToolSet().ENTROPIC_SHIELD.get()
			))
			.addCriterion("entropic_helmet", InventoryChangeTrigger.TriggerInstance.hasItems(
				items.modArmorSetComponentDirectory().entropicArmorSet().ENTROPIC_HELMET.get()
			))
			.addCriterion("entropic_chest", InventoryChangeTrigger.TriggerInstance.hasItems(
				items.modArmorSetComponentDirectory().entropicArmorSet().ENTROPIC_CHEST.get()
			))
			.addCriterion("entropic_legs", InventoryChangeTrigger.TriggerInstance.hasItems(
				items.modArmorSetComponentDirectory().entropicArmorSet().ENTROPIC_LEGS.get()
			))
			.addCriterion("entropic_boots", InventoryChangeTrigger.TriggerInstance.hasItems(
				items.modArmorSetComponentDirectory().entropicArmorSet().ENTROPIC_BOOTS.get()
			))
			.sendsTelemetryEvent()
			.save(output, location());
	}

}
