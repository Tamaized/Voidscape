package tamaized.voidscape.datagen.bootstrap.loot;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.loot.EntityLootSubProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.storage.loot.LootTable;
import tamaized.beanification.Configurable;
import tamaized.beanification.Directory;
import tamaized.voidscape.Voidscape;
import tamaized.voidscape.datagen.bootstrap.loot.entity.IEntityLootTable;

import java.util.List;
import java.util.stream.Stream;

@Configurable
public class EntityLootTableSubProvider extends EntityLootSubProvider {

	@Directory(IEntityLootTable.class)
	private List<IEntityLootTable> lootTables;

	public EntityLootTableSubProvider(LootTableSubProvider.Context output) {
		super(FeatureFlags.REGISTRY.allFlags(), output);
	}

	@Override
	public void generate() {
		getKnownEntityTypes()
			.map(Holder.Reference::value)
			.filter(e -> e.getDefaultLootTable().isPresent())
			.forEach(e -> add(e, LootTable.lootTable()));
		lootTables.forEach(table -> table.add(this, this::add));
	}

	public HolderGetter<Enchantment> enchantments() {
		return enchantments;
	}

	@Override
	protected Stream<Holder.Reference<EntityType<?>>> getKnownEntityTypes() {
		return BuiltInRegistries.ENTITY_TYPE.listElements()
			.filter(r -> r.key().identifier().getNamespace().equals(Voidscape.MODID));
	}
}
