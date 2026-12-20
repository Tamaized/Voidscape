package tamaized.voidscape.datagen.data.datamap;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;
import net.neoforged.neoforge.registries.datamaps.builtin.Transformable;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.voidscape.registry.ModBlockComponentDirectory;
import tamaized.voidscape.registry.block.ThunderForestBiomeBlocks;

import java.util.concurrent.CompletableFuture;

@Component
public class TransformablesDatamapProviderFactory {

	@Autowired
	private ModBlockComponentDirectory blocks;

	public DataMapProvider make(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		return new DataMapProvider(output, registries) {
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
