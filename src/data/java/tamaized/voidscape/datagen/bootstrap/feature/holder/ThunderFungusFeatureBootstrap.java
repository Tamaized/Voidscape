package tamaized.voidscape.datagen.bootstrap.feature.holder;

import net.minecraft.core.Direction;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.HugeFungusFeature;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.voidscape.datagen.util.HugeFungusConfiguredFeatureUtil;
import tamaized.voidscape.registry.ModBlockComponentDirectory;

@Component
public class ThunderFungusFeatureBootstrap extends FeatureBootstrapHolder {

	@Autowired
	private ModBlockComponentDirectory blocks;

	@Autowired
	private HugeFungusConfiguredFeatureUtil hugeFungusConfiguredFeatureUtil;

	@Override
	public String name() {
		return "thunder_fungus";
	}

	@Override
	public Feature make(BootstrapContext<Feature> context) {
		return new HugeFungusFeature(
			blocks.thunderForestBiomeBlocks().THUNDER_NYLIUM.get().defaultBlockState(),
			blocks.thunderForestBiomeBlocks().THUNDER_STEM.get().defaultBlockState().setValue(RotatedPillarBlock.AXIS, Direction.Axis.Y),
			blocks.thunderForestBiomeBlocks().THUNDER_WART.get().defaultBlockState(),
			Blocks.SHROOMLIGHT.defaultBlockState(),
			hugeFungusConfiguredFeatureUtil.BLOCK_PREDICATE,
			false
		);
	}
}
