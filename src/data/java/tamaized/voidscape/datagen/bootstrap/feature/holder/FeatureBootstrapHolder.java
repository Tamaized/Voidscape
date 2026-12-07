package tamaized.voidscape.datagen.bootstrap.feature.holder;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.levelgen.feature.Feature;
import org.jetbrains.annotations.Nullable;
import tamaized.voidscape.Voidscape;

import java.util.Optional;

public abstract class FeatureBootstrapHolder {

	@Nullable
	private Holder.Reference<Feature> ref;

	@Nullable
	private BootstrapContext<Feature> registeredIn;

	public ResourceKey<Feature> key() {
		return ResourceKey.create(Registries.FEATURE, Identifier.fromNamespaceAndPath(Voidscape.MODID, name()));
	}

	public abstract String name();

	public Holder.Reference<Feature> getOrMake(BootstrapContext<Feature> context) {
		if (ref == null || registeredIn != context) {
			ref = context.register(key(), make(context));
			registeredIn = context;
		}
		return ref;
	}

	public Optional<Holder.Reference<Feature>> get() {
		return Optional.ofNullable(ref);
	}

	public abstract Feature make(BootstrapContext<Feature> context);

}
