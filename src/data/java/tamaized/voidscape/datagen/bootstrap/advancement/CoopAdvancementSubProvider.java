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
import tamaized.voidscape.registry.ModBlockComponentDirectory;

import java.util.Optional;
@Component
public class CoopAdvancementSubProvider extends AbstractAdvancementSubProvider {

	@Autowired
	private GerminatedAdvancementSubProvider parent;

	@Autowired
	private ModAdvancementTriggers advancementTriggers;

	@Autowired
	private ModBlockComponentDirectory blocks;

	@Override
	protected String name() {
		return "coop";
	}

	@Override
	public AdvancementHolder make(BootstrapContext<Advancement> output) {
		return Advancement.Builder.advancement()
			.parent(parent.getOrMake(output))
			.display(
				blocks.machineBlocks().MACHINE_COOP_ITEM.get(),
				title(),
				description(),
				AdvancementType.TASK,
				true,
				true,
				false
			)
			.requirements(AdvancementRequirements.Strategy.OR)
			.addCriterion("coop", advancementTriggers.COOP_TRIGGER.get().createCriterion(
				new GenericAdvancementTrigger.Instance(Optional.empty())
			))
			.sendsTelemetryEvent()
			.save(output, location());
	}

}
