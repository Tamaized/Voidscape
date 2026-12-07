package tamaized.voidscape.datagen.bootstrap.loot.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.voidscape.datagen.bootstrap.loot.EntityLootTableSubProvider;
import tamaized.voidscape.registry.ModEntities;
import tamaized.voidscape.registry.ModItemComponentDirectory;

import java.util.function.BiConsumer;

@Component
public class VoidsWrathEntityLootTable implements IEntityLootTable {

	@Autowired
	private ModEntities entities;

	@Autowired
	private ModItemComponentDirectory items;

	@Override
	public void add(EntityLootTableSubProvider provider, BiConsumer<EntityType<?>, LootTable.Builder> add) {
		add.accept(
			entities.VOIDS_WRATH.get(),
			LootTable.lootTable().withPool(LootPool.lootPool()
				.add(LootItem.lootTableItem(items.materialItems().CHARRED_BONE.get())
					.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 1)))
					.apply(EnchantedCountIncreaseFunction.lootingMultiplier(provider.enchantments(), ContextFloatProviders.between(0F, 1F)))
				)
			));
	}

}
