package tamaized.voidscape.datagen.bootstrap.feature.holder;

import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.SimpleBlockFeature;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import tamaized.beanification.Component;

@Component
public class CrimsonFungusBlockFeatureBootstrap extends FeatureBootstrapHolder {

	@Override
	public String name() {
		return "crimson_fungus_block";
	}

	@Override
	public Feature make(BootstrapContext<Feature> context) {
		return new SimpleBlockFeature(BlockStateProvider.of(Blocks.CRIMSON_FUNGUS));
	}
}
