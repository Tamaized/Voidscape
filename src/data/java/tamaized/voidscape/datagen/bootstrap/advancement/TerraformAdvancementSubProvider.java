package tamaized.voidscape.datagen.bootstrap.advancement;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.ItemStackTemplate;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.voidscape.advancement.ItemMatchesAdvancementTrigger;
import tamaized.voidscape.registry.ModAdvancementTriggers;
import tamaized.voidscape.registry.ModItemComponentDirectory;

import java.util.Optional;
@Component
public class TerraformAdvancementSubProvider extends AbstractAdvancementSubProvider {

	@Autowired
	private AstralCrystalAdvancementSubProvider parent;

	@Autowired
	private ModAdvancementTriggers advancementTriggers;

	@Autowired
	private ModItemComponentDirectory items;

	@Override
	protected String name() {
		return "terraform";
	}

	@Override
	public AdvancementHolder make(BootstrapContext<Advancement> output) {
		return Advancement.Builder.advancement()
			.parent(parent.getOrMake(output))
			.display(
				items.toolSetComponentDirectory().astralToolSet().ASTRAL_SHOVEL.get(),
				title(),
				description(),
				AdvancementType.CHALLENGE,
				true,
				true,
				false
			)
			.requirements(AdvancementRequirements.Strategy.OR)
			.addCriterion("terraform", advancementTriggers.THREE_BY_THREE.get().createCriterion(
				new ItemMatchesAdvancementTrigger.Instance(
					Optional.empty(),
					new ItemStackTemplate(items.toolSetComponentDirectory().astralToolSet().ASTRAL_SHOVEL)
				)
			))
			.sendsTelemetryEvent()
			.save(output, location());
	}

}
