package tamaized.voidscape.datagen.data.tag.entity;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import tamaized.beanification.Component;
import tamaized.beanification.Directory;
import tamaized.datagenutil.data.tag.ExposedEntityTypeTagProvider;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Component
public class EntityTypeTagProviderFactory {

	@Directory(IEntityTypeTagProviderFactory.class)
	List<IEntityTypeTagProviderFactory> factories;

	public EntityTypeTagsProvider make(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		return new ExposedEntityTypeTagProvider(output, registries) {
			@Override
			protected void addTags(HolderLookup.Provider provider) {
				factories.stream()
					.sorted(Comparator.comparing(f -> f.getClass().getName()))
					.forEach(f -> f.make(this, provider));
			}
		};
	}

}
