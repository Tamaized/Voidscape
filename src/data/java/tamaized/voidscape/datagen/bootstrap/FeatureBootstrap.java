package tamaized.voidscape.datagen.bootstrap;

import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.data.event.DatapackRegistryGatherer;
import tamaized.beanification.Component;
import tamaized.beanification.Directory;
import tamaized.voidscape.datagen.bootstrap.feature.holder.FeatureBootstrapHolder;

import java.util.List;

@Component
public class FeatureBootstrap implements IBootstrap {

	@Directory(FeatureBootstrapHolder.class)
	private List<FeatureBootstrapHolder> features;

	@Override
	public void bootstrap(DatapackRegistryGatherer gatherer) {
		gatherer.add(Registries.FEATURE, context -> features.forEach(feature -> feature.getOrMake(context)));
	}

}
