package tamaized.voidscape.datagen.bootstrap.loot.block;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.voidscape.datagen.util.BlockLootTableUtil;
import tamaized.voidscape.registry.ModBlockComponentDirectory;
import tamaized.voidscape.registry.ModItemComponentDirectory;

import java.util.function.BiConsumer;
import java.util.function.Supplier;

@Component
public class BasicSilkTouchBlockLootTablesFactory implements IBlockLootTable {

	@Autowired
	private BlockLootTableUtil blockLootTableUtil;

	@Autowired
	private ModBlockComponentDirectory blocks;

	@Autowired
	private ModItemComponentDirectory items;

	@Override
	public void add(
		BlockLootSubProvider provider,
		HolderGetter<Item> itemProvider,
		HolderGetter<Enchantment> enchantmentProvider,
		HolderGetter<Block> blockProvider,
		BiConsumer<Block, LootTable.Builder> add,
		Supplier<Holder<LootItemCondition>> hasSilkTouch
	) {
		add(add, hasSilkTouch, blocks.oreBlocks().TITANITE_ORE, items.materialItems().TITANITE_CHUNK, blocks.oreBlocks().TITANITE_ORE_ITEM);
		add(add, hasSilkTouch, blocks.oreBlocks().FLESH_ORE, items.materialItems().FLESH_CHUNK, blocks.oreBlocks().FLESH_ORE_ITEM);
		add(add, hasSilkTouch, blocks.oreBlocks().STRANGE_ORE, items.materialItems().STRANGE_PEARL, blocks.oreBlocks().STRANGE_ORE_ITEM);
	}

	private void add(
		BiConsumer<Block, LootTable.Builder> add,
		Supplier<Holder<LootItemCondition>> hasSilkTouch,
		Supplier<Block> block,
		Supplier<Item> item,
		Supplier<Item> itemFromSilk
	) {
		add.accept(block.get(), blockLootTableUtil.silkTouch(item, itemFromSilk, hasSilkTouch));
	}

}
