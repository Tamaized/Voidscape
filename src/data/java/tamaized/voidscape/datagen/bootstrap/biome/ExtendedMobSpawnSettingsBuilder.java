package tamaized.voidscape.datagen.bootstrap.biome;

//import com.aetherteam.aether.Aether;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.MobSpawnSettings;

import java.util.stream.Stream;

public class ExtendedMobSpawnSettingsBuilder extends MobSpawnSettings.Builder {

	public ExtendedMobSpawnSettingsBuilder() {
		super();
		Stream.of(MobCategory.values())
			//.filter(c -> !c.getName().startsWith(Aether.MODID))
			.forEach(this::noSpawns);
	}

}
