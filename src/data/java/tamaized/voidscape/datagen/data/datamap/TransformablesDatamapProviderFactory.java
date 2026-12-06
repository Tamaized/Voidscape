package tamaized.voidscape.datagen.data.datamap;

import net.minecraft.core.HolderLookup;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;
import net.neoforged.neoforge.registries.datamaps.builtin.Transformable;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.voidscape.datagen.bootstrap.RegistryProvider;
import tamaized.voidscape.registry.ModBlockComponentDirectory;
import tamaized.voidscape.registry.block.ThunderForestBiomeBlocks;

@Component
public class TransformablesDatamapProviderFactory {

	@Autowired
	private RegistryProvider registryProvider;

	@Autowired
	private ModBlockComponentDirectory blocks;

	public DataMapProvider make(GatherDataEvent event) {
		return new DataMapProvider(
			event.getGenerator().getPackOutput(),
			registryProvider.retrieve(event)
		) {
			@Override
			protected void gather(HolderLookup.Provider provider) {
				ThunderForestBiomeBlocks thunder = blocks.thunderForestBiomeBlocks();
				builder(NeoForgeDataMaps.TRANSFORMABLES)
					.add(thunder.THUNDER_STEM, Transformable.stripping(thunder.THUNDER_STEM.get(), thunder.THUNDER_STEM_STRIPPED.get()), false)
					.add(thunder.THUNDER_HYPHAE, Transformable.stripping(thunder.THUNDER_HYPHAE.get(), thunder.THUNDER_HYPHAE_STRIPPED.get()), false)
					.build();
			}
		};
	}

}
