package tamaized.voidscape.datagen.bootstrap.feature.holder;

import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import tamaized.beanification.Component;
import tamaized.voidscape.features.ClusterFeature;

@Component
public class CoalFeatureBootstrap extends FeatureBootstrapHolder {

	@Override
	public String name() {
		return "coal";
	}

	@Override
	public Feature make(BootstrapContext<Feature> context) {
		return new ClusterFeature(
			BlockStateProvider.holderOf(Blocks.COAL_ORE),
			BlockPredicate.matchesBlocks(Blocks.STONE),
			0.5F,
			9
		);
	}
}
