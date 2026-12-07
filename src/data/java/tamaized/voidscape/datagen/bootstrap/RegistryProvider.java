package tamaized.voidscape.datagen.bootstrap;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import tamaized.beanification.Component;
import tamaized.beanification.Directory;
import tamaized.beanification.connector.fml.EventBusPostConstruct;
import tamaized.voidscape.Voidscape;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@Component
public class RegistryProvider {

	@Directory(IBootstrap.class)
	private List<IBootstrap> bootstraps;

	@EventBusPostConstruct
	private void register(IEventBus bus) {
		bus.addListener(GatherDataRegistryEntriesEvent.class, event -> bootstraps.stream()
			.sorted(Comparator.comparingInt(IBootstrap::priority))
			.forEach(bootstrap -> bootstrap.bootstrap(event)));
	}

	public CompletableFuture<HolderLookup.Provider> retrieve(GatherDataEvent event) {
		return event.getReloadableLookupProvider();
	}

	public <T> Optional<ResourceKey<T>> findKeyFrom(HolderLookup.Provider provider, ResourceKey<Registry<T>> registry, T t) {
		return provider.lookupOrThrow(registry).listElements()
			.filter(b -> b.value() == t)
			.findAny().orElseThrow()
			.unwrapKey();
	}

	public <T> Stream<T> filterStreamForModFrom(HolderLookup.Provider provider, ResourceKey<Registry<T>> registry) {
		return provider.lookupOrThrow(registry)
			.listElements()
			.filter(r -> r.key().identifier().getNamespace().equals(Voidscape.MODID))
			.map(Holder.Reference::value);
	}

}
