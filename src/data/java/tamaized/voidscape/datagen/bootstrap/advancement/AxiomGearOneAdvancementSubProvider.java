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
public class AxiomGearOneAdvancementSubProvider extends AbstractAdvancementSubProvider {

	@Autowired
	private EntropicRiftCloseAdvancementSubProvider parent;

	@Autowired
	private ModItemComponentDirectory items;

	@Override
	protected String name() {
		return "axiom_rift_close_one";
	}

	@Override
	public AdvancementHolder make(BootstrapContext<Advancement> output) {
		return Advancement.Builder.advancement()
			.parent(parent.getOrMake(output))
			.display(
				items.materialItems().AXIOMATIC_GEAR_LEFT.get(),
				title(),
				description(),
				AdvancementType.CHALLENGE,
				true,
				true,
				false
			)
			.requirements(AdvancementRequirements.Strategy.OR)
			.addCriterion("gear", InventoryChangeTrigger.TriggerInstance.hasItems(
				items.materialItems().AXIOMATIC_GEAR_LEFT.get()
			))
			.sendsTelemetryEvent()
			.save(output, location());
	}

}
