package tamaized.voidscape.datagen.bootstrap.feature.holder;

import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.SimpleBlockFeature;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.voidscape.registry.ModBlockComponentDirectory;

@Component
public class ThunderFungusBlockFeatureBootstrap extends FeatureBootstrapHolder {

	@Autowired
	private ModBlockComponentDirectory blocks;

	@Override
	public String name() {
		return "thunder_fungus_block";
	}

	@Override
	public Feature make(BootstrapContext<Feature> context) {
		return new SimpleBlockFeature(BlockStateProvider.of(blocks.thunderForestBiomeBlocks().THUNDER_FUNGUS.get()));
	}
}
