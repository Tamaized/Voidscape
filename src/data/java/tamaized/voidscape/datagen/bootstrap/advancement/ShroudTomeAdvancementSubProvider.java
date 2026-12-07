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
public class ShroudTomeAdvancementSubProvider extends AbstractAdvancementSubProvider {

	@Autowired
	private ShroudRiftCloseAdvancementSubProvider parent;

	@Autowired
	private ModItemComponentDirectory items;

	@Override
	protected String name() {
		return "shroud_tome";
	}

	@Override
	public AdvancementHolder make(BootstrapContext<Advancement> output) {
		return Advancement.Builder.advancement()
			.parent(parent.getOrMake(output))
			.display(
				items.toolSetComponentDirectory().spellTomeSet().SHROUD_TOME.get(),
				title(),
				description(),
				AdvancementType.CHALLENGE,
				true,
				true,
				false
			)
			.requirements(AdvancementRequirements.Strategy.AND)
			.addCriterion("shroud_tome", InventoryChangeTrigger.TriggerInstance.hasItems(
				items.toolSetComponentDirectory().spellTomeSet().SHROUD_TOME.get()
			))
			.sendsTelemetryEvent()
			.save(output, location());
	}

}
