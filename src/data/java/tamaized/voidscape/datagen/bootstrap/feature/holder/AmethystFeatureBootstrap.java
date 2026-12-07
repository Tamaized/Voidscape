package tamaized.voidscape.datagen.bootstrap.feature.holder;

import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import tamaized.beanification.Component;
import tamaized.voidscape.features.ClusterFeature;

@Component
public class AmethystFeatureBootstrap extends FeatureBootstrapHolder {

	@Override
	public String name() {
		return "amethyst";
	}

	@Override
	public Feature make(BootstrapContext<Feature> context) {
		return new ClusterFeature(
			BlockStateProvider.holderOf(Blocks.AMETHYST_BLOCK),
			BlockPredicate.matchesBlocks(Blocks.END_STONE),
			0.5F,
			9
		);
	}
}
