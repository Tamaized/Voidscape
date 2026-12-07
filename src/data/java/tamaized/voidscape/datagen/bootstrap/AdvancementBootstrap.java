package tamaized.voidscape.datagen.bootstrap;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.advancements.AdvancementProvider;
import net.minecraft.data.advancements.AdvancementSubProvider;
import net.neoforged.neoforge.data.event.DatapackRegistryGatherer;
import tamaized.beanification.Component;
import tamaized.beanification.Directory;
import tamaized.voidscape.datagen.bootstrap.advancement.AbstractAdvancementSubProvider;

import java.util.List;

@Component
public class AdvancementBootstrap implements IBootstrap {

	@Directory(AbstractAdvancementSubProvider.class)
	private List<AdvancementSubProvider.Factory> subProviders;

	@Override
	public void bootstrap(DatapackRegistryGatherer gatherer) {
		gatherer.add(Registries.ADVANCEMENT, context -> new AdvancementProvider(subProviders).run(context));
	}

}
