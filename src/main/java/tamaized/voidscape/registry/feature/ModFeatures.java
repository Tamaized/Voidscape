package tamaized.voidscape.registry.feature;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.levelgen.feature.Feature;
import tamaized.beanification.Component;
import tamaized.voidscape.Voidscape;

@Component
public class ModFeatures {

	public final ResourceKey<Feature> THUNDER_FUNGUS = create("thunder_fungus");

	public final ResourceKey<Feature> THUNDER_FOREST_VEGETATION_BONEMEAL = create("thunder_forest_vegetation_bonemeal");

	private ResourceKey<Feature> create(String name) {
		return ResourceKey.create(Registries.FEATURE, Identifier.fromNamespaceAndPath(Voidscape.MODID, name));
	}

}
