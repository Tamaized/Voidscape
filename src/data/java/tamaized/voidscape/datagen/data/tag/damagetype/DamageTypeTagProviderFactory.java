package tamaized.voidscape.datagen.data.tag.damagetype;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.world.damagesource.DamageType;
import tamaized.beanification.Component;
import tamaized.beanification.Directory;
import tamaized.datagenutil.data.tag.ExposedTagProvider;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Component
public class DamageTypeTagProviderFactory {

	@Directory(IDamageTypeTagProviderFactory.class)
	List<IDamageTypeTagProviderFactory> factories;

	public ExposedTagProvider<DamageType> make(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		return new ExposedTagProvider<>(output, Registries.DAMAGE_TYPE, registries) {
			@Override
			protected void addTags(HolderLookup.Provider provider) {
				factories.stream()
					.sorted(Comparator.comparing(f -> f.getClass().getName()))
					.forEach(f -> f.make(this, provider));
			}
		};
	}

}
