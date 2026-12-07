package tamaized.voidscape.datagen.bootstrap;

import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.data.event.DatapackRegistryGatherer;
import tamaized.beanification.Component;
import tamaized.beanification.Directory;
import tamaized.voidscape.datagen.bootstrap.feature.configured.ConfiguredFeatureBootstrapHolder;

import java.util.List;

@Component
public class ConfiguredFeatureBootstrap implements IBootstrap {

	@Directory(ConfiguredFeatureBootstrapHolder.class)
	private List<ConfiguredFeatureBootstrapHolder> configuredFeatures;

	@Override
	public void bootstrap(DatapackRegistryGatherer gatherer) {
		gatherer.add(Registries.CONFIGURED_FEATURE, context -> configuredFeatures.forEach(configuredFeature -> configuredFeature.getOrMake(context)));
	}

}
