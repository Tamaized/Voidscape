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
public class MineableBlockTagProviderFactory implements IBlockTagProviderFactory {

	@Autowired
	private ModBlockComponentDirectory blocks;

	@Override
	public void make(ExposedTagProvider<Block> accessor, HolderLookup.Provider provider) {
		accessor.tag(BlockTags.MINEABLE_WITH_AXE).addAll(List.of(
			blocks.thunderForestBiomeBlocks().THUNDER_STEM.key(),
			blocks.thunderForestBiomeBlocks().THUNDER_STEM_STRIPPED.key(),
			blocks.thunderForestBiomeBlocks().THUNDER_HYPHAE.key(),
			blocks.thunderForestBiomeBlocks().THUNDER_HYPHAE_STRIPPED.key(),
			blocks.thunderForestBiomeBlocks().THUNDER_PLANKS.key(),
			blocks.thunderForestBiomeBlocks().THUNDER_STAIRS.key(),
			blocks.thunderForestBiomeBlocks().THUNDER_SLAB.key()
		));

		accessor.tag(BlockTags.MINEABLE_WITH_HOE).add(
			blocks.thunderForestBiomeBlocks().THUNDER_WART.key()
		);

		accessor.tag(BlockTags.MINEABLE_WITH_PICKAXE).addAll(List.of(
			blocks.oreBlocks().VOIDIC_CRYSTAL_ORE.key(),
			blocks.materialBlocks().VOIDIC_CRYSTAL_BLOCK.key(),
			blocks.materialBlocks().CHARRED_BRICK.key(),
			blocks.materialBlocks().SHROUD_BRICK.key(),
			blocks.materialBlocks().SHROUD_BRICK_STAIRS.key(),
			blocks.oreBlocks().TITANITE_ORE.key(),
			blocks.oreBlocks().FLESH_ORE.key(),
			blocks.oreBlocks().STRANGE_ORE.key(),
			blocks.oreBlocks().CRACKED_ASTRALROCK.key(),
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
