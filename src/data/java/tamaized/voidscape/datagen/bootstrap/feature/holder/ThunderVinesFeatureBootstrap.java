package tamaized.voidscape.datagen.bootstrap.feature.holder;

import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.level.levelgen.feature.Feature;
import tamaized.beanification.Component;
import tamaized.voidscape.features.ThunderVinesFeature;

@Component
public class ThunderVinesFeatureBootstrap extends FeatureBootstrapHolder {

	@Override
	public String name() {
		return "thunder_vines";
	}

	@Override
	public Feature make(BootstrapContext<Feature> context) {
		return new ThunderVinesFeature();
	}
}
