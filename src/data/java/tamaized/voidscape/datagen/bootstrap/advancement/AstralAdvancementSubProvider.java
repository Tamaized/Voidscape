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
public class AstralAdvancementSubProvider extends AbstractAdvancementSubProvider {

	@Autowired
	private CrackedAdvancementSubProvider parent;

	@Autowired
	private ModItemComponentDirectory items;

	@Override
	protected String name() {
		return "astral";
	}

	@Override
	public AdvancementHolder make(BootstrapContext<Advancement> output) {
		return Advancement.Builder.advancement()
			.parent(parent.getOrMake(output))
			.display(
				items.materialItems().ASTRAL_ESSENCE.get(),
				title(),
				description(),
				AdvancementType.TASK,
				true,
				true,
				false
			)
			.requirements(AdvancementRequirements.Strategy.OR)
			.addCriterion("astral", InventoryChangeTrigger.TriggerInstance.hasItems(
				items.materialItems().ASTRAL_ESSENCE.get()
			))
			.sendsTelemetryEvent()
			.save(output, location());
	}

}
