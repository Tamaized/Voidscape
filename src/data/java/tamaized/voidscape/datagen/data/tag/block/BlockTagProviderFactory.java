package tamaized.voidscape.datagen.data.tag.block;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import tamaized.beanification.Component;
import tamaized.beanification.Directory;
import tamaized.datagenutil.data.tag.ExposedTagProvider;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Component
public class BlockTagProviderFactory {

	@Directory(IBlockTagProviderFactory.class)
	List<IBlockTagProviderFactory> factories;

	public ExposedTagProvider<Block> make(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		return new ExposedTagProvider<>(output, Registries.BLOCK, registries) {
			@Override
			protected void addTags(HolderLookup.Provider provider) {
				factories.stream()
					.sorted(Comparator.comparing(f -> f.getClass().getName()))
					.forEach(f -> f.make(this, provider));
			}
		};
	}

}
