package tamaized.voidscape.datagen.bootstrap.advancement;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.predicates.LocationPredicate;
import net.minecraft.advancements.triggers.PlayerTrigger;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.voidscape.registry.ModDimensions;
import tamaized.voidscape.registry.ModItemComponentDirectory;

@Component
public class RootAdvancementSubProvider extends AbstractAdvancementSubProvider {

	@Autowired
	private ModItemComponentDirectory items;

	@Autowired
	private ModDimensions dimensions;

	@Override
	protected String name() {
		return "root";
	}

	@Override
	public AdvancementHolder make(BootstrapContext<Advancement> output) {
		return Advancement.Builder.advancement()
			.rootDisplay(
				items.materialItems().VOIDIC_CRYSTAL.get(),
				title(),
				description(),
				Identifier.withDefaultNamespace("block/bedrock"),
				AdvancementType.TASK,
				true,
				true,
				false
			)
			.requirements(AdvancementRequirements.Strategy.OR)
			.addCriterion("in_void", PlayerTrigger.TriggerInstance.located(
				LocationPredicate.Builder.location().setDimension(dimensions.VOID)
			))
			.sendsTelemetryEvent()
			.save(output, location());
	}

}
