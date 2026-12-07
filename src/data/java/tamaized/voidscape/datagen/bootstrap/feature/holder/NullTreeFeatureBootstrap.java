package tamaized.voidscape.datagen.bootstrap.feature.holder;

import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.voidscape.registry.ModBlockComponentDirectory;

@Component
public class NullTreeFeatureBootstrap extends FeatureBootstrapHolder {

	@Autowired
	private ModBlockComponentDirectory blocks;

	@Override
	public String name() {
		return "null_tree";
	}

	@Override
	public Feature make(BootstrapContext<Feature> context) {
		return new TreeFeature.Builder(
			BlockStateProvider.of(blocks.nullBiomeBlocks().NULL_WHITE.get()),
			new StraightTrunkPlacer(4, 2, 0),
			BlockStateProvider.of(blocks.nullBiomeBlocks().NULL_WHITE.get()),
			new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.ZERO, 3),
			new TwoLayersFeatureSize(1, 0, 1),
			BlockStateProvider.holderOf(blocks.nullBiomeBlocks().NULL_BLACK.get())
		)
			.ignoreVines()
			.build();
	}
}
