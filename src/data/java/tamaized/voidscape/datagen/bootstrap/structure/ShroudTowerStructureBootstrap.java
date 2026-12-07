package tamaized.voidscape.datagen.bootstrap.structure;

import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.util.random.Weighted;
import net.minecraft.util.random.WeightedList;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureSpawnOverride;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.voidscape.registry.ModBiomes;
import tamaized.voidscape.registry.ModEntities;
import tamaized.voidscape.structure.ShroudTowerStructure;

import java.util.Map;

@Component
public class ShroudTowerStructureBootstrap extends StructureBootstrapHolder {

	@Autowired
	private ModBiomes biomes;

	@Autowired
	private ModEntities entities;

	@Override
	public String name() {
		return "shroud_tower";
	}

	@Override
	public Structure make(BootstrapContext<Structure> context) {
		return new ShroudTowerStructure(new Structure.StructureSettings.Builder(HolderSet.direct(
			context.lookup(Registries.BIOME).getOrThrow(biomes.VOID)
		))
			.generationStep(GenerationStep.Decoration.RAW_GENERATION)
			.terrainAdapation(TerrainAdjustment.BEARD_BOX)
			.spawnOverrides(Map.of(
				MobCategory.MONSTER,
				new StructureSpawnOverride(
					StructureSpawnOverride.BoundingBoxType.STRUCTURE,
					WeightedList.<MobSpawnSettings.SpawnerData>of(new Weighted<>(new MobSpawnSettings.SpawnerData(
						entities.NULL_SERVANT.get(),
						UniformInt.of(1, 3)
					), 100))
				)
			))
			.build());
	}
}
