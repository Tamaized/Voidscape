package tamaized.voidscape.datagen.bootstrap.advancement;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.data.worldgen.BootstrapContext;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.voidscape.advancement.GenericAdvancementTrigger;
import tamaized.voidscape.registry.ModAdvancementTriggers;
import tamaized.voidscape.registry.ModItemComponentDirectory;

import java.util.Optional;
@Component
public class InfusedAdvancementSubProvider extends AbstractAdvancementSubProvider {

	@Autowired
	private RootAdvancementSubProvider parent;

	@Autowired
	private ModAdvancementTriggers advancementTriggers;

	@Autowired
	private ModItemComponentDirectory items;

	@Override
	protected String name() {
		return "infused";
	}

	@Override
	public AdvancementHolder make(BootstrapContext<Advancement> output) {
		return Advancement.Builder.advancement()
			.parent(parent.getOrMake(output))
			.display(
				items.etherealFruitItems().ETHEREAL_FRUIT_VOID.get(),
				title(),
				description(),
				AdvancementType.TASK,
				true,
				true,
				false
			)
			.requirements(AdvancementRequirements.Strategy.OR)
			.addCriterion("infused", advancementTriggers.INFUSED_TRIGGER.get().createCriterion(
				new GenericAdvancementTrigger.Instance(Optional.empty())
			))
			.sendsTelemetryEvent()
			.save(output, location());
	}

}
