package tamaized.voidscape.datagen.data.tag.item;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.world.item.Item;
import tamaized.beanification.Component;
import tamaized.beanification.Directory;
import tamaized.datagenutil.data.tag.ExposedTagProvider;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Component
public class ItemTagProviderFactory {

	@Directory(IItemTagProviderFactory.class)
	List<IItemTagProviderFactory> factories;

	public TagsProvider<Item> make(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		return new ExposedTagProvider<>(output, Registries.ITEM, registries) {
			@Override
			protected void addTags(HolderLookup.Provider provider) {
				factories.stream()
					.sorted(Comparator.comparing(f -> f.getClass().getName()))
					.forEach(f -> f.make(this, provider));
			}
		};
	}

}
