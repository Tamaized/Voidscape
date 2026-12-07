package tamaized.voidscape.datagen.bootstrap.feature.holder;

import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.voidscape.features.ClusterFeature;
import tamaized.voidscape.registry.ModBlockComponentDirectory;

@Component
public class FleshFeatureBootstrap extends FeatureBootstrapHolder {

	@Autowired
	private ModBlockComponentDirectory blocks;

	@Override
	public String name() {
		return "flesh";
	}

	@Override
	public Feature make(BootstrapContext<Feature> context) {
		return new ClusterFeature(
			BlockStateProvider.holderOf(blocks.oreBlocks().FLESH_ORE.get()),
			BlockPredicate.matchesBlocks(Blocks.NETHERRACK),
			0.05F,
			1
		);
	}
}
