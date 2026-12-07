package tamaized.voidscape.datagen.bootstrap.feature.holder;

import net.minecraft.core.HolderSet;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.OverlayFeature;
import net.minecraft.world.level.levelgen.feature.SimpleBlockFeature;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.OffsetPlacement;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.voidscape.registry.ModBlockComponentDirectory;

@Component
public class ThunderForestVegetationBonemealFeatureBootstrap extends FeatureBootstrapHolder {

	@Autowired
	private ModBlockComponentDirectory blocks;

	@Override
	public String name() {
		return "thunder_forest_vegetation_bonemeal";
	}

	@Override
	public Feature make(BootstrapContext<Feature> context) {
		return new OverlayFeature(HolderSet.direct(PlacementUtils.inlinePlaced(
			new SimpleBlockFeature(new WeightedStateProvider(WeightedList.<BlockState>builder()
				.add(
					blocks.thunderForestBiomeBlocks().THUNDER_ROOTS.get().defaultBlockState(),
					87
				)
				.add(
					blocks.thunderForestBiomeBlocks().THUNDER_FUNGUS.get().defaultBlockState(),
					11
				)
			)),
			CountPlacement.of(9),
			OffsetPlacement.ofTriangle(2, 0),
			BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE)
		)));
	}
}
