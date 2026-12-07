package tamaized.voidscape.datagen.data.tag.block;

import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.datagenutil.data.tag.ExposedTagProvider;
import tamaized.voidscape.registry.ModBlockComponentDirectory;

import java.util.List;

@Component
public class DragonImmuneBlockTagProviderFactory implements IBlockTagProviderFactory {

	@Autowired
	private ModBlockComponentDirectory blocks;

	@Override
	public void make(ExposedTagProvider<Block> accessor, HolderLookup.Provider provider) {
		accessor.tag(BlockTags.DRAGON_IMMUNE).addAll(List.of(
			blocks.oreBlocks().VOIDIC_CRYSTAL_ORE.key(),
			blocks.spireBlocks().THUNDERROCK.key(),
			blocks.spireBlocks().ANTIROCK.key(),
			blocks.nullBiomeBlocks().NULL_BLACK.key(),
			blocks.nullBiomeBlocks().NULL_WHITE.key(),
			blocks.spireBlocks().ASTRALROCK.key(),
			blocks.thunderForestBiomeBlocks().THUNDER_NYLIUM.key(),
			blocks.oreBlocks().CRACKED_ASTRALROCK.key()
		));
	}
}
