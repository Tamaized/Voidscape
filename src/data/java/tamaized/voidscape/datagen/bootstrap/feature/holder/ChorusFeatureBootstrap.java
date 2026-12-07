package tamaized.voidscape.datagen.bootstrap.feature.holder;

import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.level.levelgen.feature.ChorusPlantFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import tamaized.beanification.Component;

@Component
public class ChorusFeatureBootstrap extends FeatureBootstrapHolder {

	@Override
	public String name() {
		return "chorus";
	}

	@Override
	public Feature make(BootstrapContext<Feature> context) {
		return new ChorusPlantFeature();
	}
}
