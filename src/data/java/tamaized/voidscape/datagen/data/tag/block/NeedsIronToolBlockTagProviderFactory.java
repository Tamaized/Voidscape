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
public class NeedsIronToolBlockTagProviderFactory implements IBlockTagProviderFactory {

	@Autowired
	private ModBlockComponentDirectory blocks;

	@Override
	public void make(ExposedTagProvider<Block> accessor, HolderLookup.Provider provider) {
		accessor.tag(BlockTags.NEEDS_IRON_TOOL).addAll(List.of(
			blocks.machineBlocks().MACHINE_LIQUIFIER.key(),
			blocks.machineBlocks().MACHINE_DEFUSER.key(),
			blocks.machineBlocks().MACHINE_GERMINATOR.key(),
			blocks.machineBlocks().MACHINE_WELL.key(),
			blocks.machineBlocks().MACHINE_COOP.key(),
			blocks.machineBlocks().MACHINE_HATCHERY.key(),
			blocks.machineBlocks().MACHINE_INFUSER.key(),
			blocks.machineBlocks().MACHINE_COLLECTOR.key()
		));
	}
}
