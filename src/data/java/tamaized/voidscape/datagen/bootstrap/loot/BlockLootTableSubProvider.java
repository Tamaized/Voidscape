package tamaized.voidscape.datagen.bootstrap.loot;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import tamaized.beanification.Configurable;
import tamaized.beanification.Directory;
import tamaized.voidscape.Voidscape;
import tamaized.voidscape.datagen.bootstrap.loot.block.IBlockLootTable;

import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

@Configurable
public class BlockLootTableSubProvider extends BlockLootSubProvider {

	@Directory(IBlockLootTable.class)
	List<IBlockLootTable> lootTables;

	public BlockLootTableSubProvider(LootTableSubProvider.Context output) {
		super(Set.of(), FeatureFlags.REGISTRY.allFlags(), output);
	}

	@Override
	public void generate() {
		getKnownBlocksStream().forEach(e -> add(e, LootTable.lootTable()));
		lootTables.forEach(table -> table.add(this, items, enchantments, blocks, this::add, this::hasSilkTouch));
	}

	@Override
	protected Iterable<Block> getKnownBlocks() {
		return getKnownBlocksStream().toList();
	}

	private Stream<Block> getKnownBlocksStream() {
		return BuiltInRegistries.BLOCK.listElements()
			.filter(r -> r.key().identifier().getNamespace().equals(Voidscape.MODID))
			.map(Holder.Reference::value)
			.filter(b -> b.getLootTable().isPresent());
	}
}
