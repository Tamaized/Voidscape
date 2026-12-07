package tamaized.voidscape.datagen.bootstrap.feature.holder;

import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluids;
import tamaized.beanification.Component;
import tamaized.voidscape.features.FluidFeature;

@Component
public class WaterFeatureBootstrap extends FeatureBootstrapHolder {

	@Override
	public String name() {
		return "water";
	}

	@Override
	public Feature make(BootstrapContext<Feature> context) {
		return new FluidFeature(
			Fluids.WATER.defaultFluidState()
				.setValue(FlowingFluid.FALLING, true)
		);
	}
}
