package tamaized.voidscape.datagen.bootstrap;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.neoforge.data.event.DatapackRegistryGatherer;
import tamaized.beanification.Component;
import tamaized.voidscape.datagen.bootstrap.loot.BlockLootTableSubProvider;
import tamaized.voidscape.datagen.bootstrap.loot.ChestLootTableSubProvider;
import tamaized.voidscape.datagen.bootstrap.loot.EntityLootTableSubProvider;

import java.util.List;
import java.util.Set;

@Component
public class LootTableBootstrap implements IBootstrap {

	@Override
	public void bootstrap(DatapackRegistryGatherer gatherer) {
		gatherer.add(
			Registries.LOOT_TABLE,
			new LootTableProvider(
				Set.of(),
				List.of(
					new LootTableProvider.SubProviderEntry(BlockLootTableSubProvider::new, LootContextParamSets.BLOCK),
					new LootTableProvider.SubProviderEntry(ChestLootTableSubProvider::new, LootContextParamSets.CHEST),
					new LootTableProvider.SubProviderEntry(EntityLootTableSubProvider::new, LootContextParamSets.ENTITY)
				)
			)
		);
	}

}
