package tamaized.voidscape.datagen.bootstrap.feature.holder;

import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BlockStateProviders;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import tamaized.beanification.Component;

@Component
public class OakTreeFeatureBootstrap extends FeatureBootstrapHolder {

	@Override
	public String name() {
		return "oak_tree";
	}

	@Override
	public Feature make(BootstrapContext<Feature> context) {
		return new TreeFeature.Builder(
			BlockStateProvider.of(Blocks.OAK_LOG.defaultBlockState()
				.setValue(RotatedPillarBlock.AXIS, Direction.Axis.Y)
			),
			new StraightTrunkPlacer(4, 2, 0),
			BlockStateProvider.of(Blocks.OAK_LEAVES.defaultBlockState()
				.setValue(LeavesBlock.DISTANCE, 7)
				.setValue(LeavesBlock.PERSISTENT, false)
			),
			new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.ZERO, 3),
			new TwoLayersFeatureSize(1, 0, 1),
			context.lookup(Registries.BLOCK_STATE_PROVIDER).getOrThrow(BlockStateProviders.SOIL_BENEATH_TREE)
		)
			.ignoreVines()
			.build();
	}
}
