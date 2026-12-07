package tamaized.voidscape.datagen.bootstrap.feature.holder;

import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.level.levelgen.feature.Feature;
import tamaized.beanification.Component;
import tamaized.voidscape.features.SpireFeature;

@Component
public class ThunderspiresFeatureBootstrap extends FeatureBootstrapHolder {

	@Override
	public String name() {
		return "thunderspires";
	}

	@Override
	public Feature make(BootstrapContext<Feature> context) {
		return new SpireFeature(
			false
		);
	}
}
