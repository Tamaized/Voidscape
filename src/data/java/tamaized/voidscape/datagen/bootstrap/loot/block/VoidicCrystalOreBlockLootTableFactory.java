package tamaized.voidscape.datagen.bootstrap.loot.block;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyExplosionDecay;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.voidscape.registry.ModBlockComponentDirectory;
import tamaized.voidscape.registry.ModItemComponentDirectory;

import java.util.function.BiConsumer;
import java.util.function.Supplier;

@Component
public class VoidicCrystalOreBlockLootTableFactory implements IBlockLootTable {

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
		add.accept(
			blocks.oreBlocks().VOIDIC_CRYSTAL_ORE.get(),
			LootTable.lootTable().withPool(
				LootPool.lootPool().add(
					LootItem.lootTableItem(items.materialItems().VOIDIC_CRYSTAL.get())
						.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3)))
						.apply(ApplyExplosionDecay.explosionDecay())
				)
			)
		);
	}

}
