package tamaized.voidscape.datagen.bootstrap.advancement;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.data.worldgen.BootstrapContext;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.voidscape.registry.fluid.ModFluidBuckets;

@Component
public class BucketAdvancementSubProvider extends AbstractAdvancementSubProvider {

	@Autowired
	private LiquidAdvancementSubProvider parent;

	@Autowired
	private ModFluidBuckets buckets;

	@Override
	protected String name() {
		return "bucket";
	}

	@Override
	public AdvancementHolder make(BootstrapContext<Advancement> output) {
		return Advancement.Builder.advancement()
			.parent(parent.getOrMake(output))
			.display(
				buckets.VOIDIC.get(),
				title(),
				description(),
				AdvancementType.TASK,
				true,
				true,
				false
			)
			.requirements(AdvancementRequirements.Strategy.OR)
			.addCriterion("bucket", InventoryChangeTrigger.TriggerInstance.hasItems(
				buckets.VOIDIC.get()
			))
			.sendsTelemetryEvent()
			.save(output, location());
	}

}
