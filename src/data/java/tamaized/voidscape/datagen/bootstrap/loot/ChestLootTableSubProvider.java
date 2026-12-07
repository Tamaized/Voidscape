package tamaized.voidscape.datagen.bootstrap.loot;

import net.minecraft.data.loot.LootTableSubProvider;
import tamaized.beanification.Configurable;
import tamaized.beanification.Directory;
import tamaized.voidscape.datagen.bootstrap.loot.chest.IChestLootTable;

import java.util.List;

@Configurable
public class ChestLootTableSubProvider implements LootTableSubProvider {

	@Directory(IChestLootTable.class)
	private List<IChestLootTable> lootTables;

	private final LootTableSubProvider.Context output;

	public ChestLootTableSubProvider(LootTableSubProvider.Context output) {
		this.output = output;
	}

	@Override
	public void run() {
		lootTables.forEach(table -> output.accept(table.key(), table.lootTable()));
	}

}
