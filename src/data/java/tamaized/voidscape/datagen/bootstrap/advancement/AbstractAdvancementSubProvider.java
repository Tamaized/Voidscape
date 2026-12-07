package tamaized.voidscape.datagen.bootstrap.advancement;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.data.advancements.AdvancementSubProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.Nullable;
import tamaized.voidscape.Voidscape;

import java.util.Optional;

public abstract class AbstractAdvancementSubProvider implements AdvancementSubProvider.Factory {

	@Nullable
	private AdvancementHolder holder;

	@Override
	public AdvancementSubProvider create(BootstrapContext<Advancement> output) {
		return new AdvancementSubProvider(output) {
			@Override
			public void generate() {
				makeIfEmpty(output);
			}
		};
	}

	private void makeIfEmpty(BootstrapContext<Advancement> output) {
		if (holder == null)
			makeAndSet(output);
	}

	private AdvancementHolder makeAndSet(BootstrapContext<Advancement> output) {
		holder = make(output);
		return holder;
	}

	public final Optional<AdvancementHolder> get() {
		return Optional.ofNullable(holder);
	}

	public final AdvancementHolder getOrMake(BootstrapContext<Advancement> output) {
		return get().orElseGet(() -> makeAndSet(output));
	}

	public abstract AdvancementHolder make(BootstrapContext<Advancement> output);

	protected abstract String name();

	protected final Component title() {
		return Component.translatable("advancement." + Voidscape.MODID + "." + name());
	}

	protected final Component description() {
		return Component.translatable("advancement." + Voidscape.MODID + "." + name() + ".desc");
	}

	protected final String location() {
		return Identifier.fromNamespaceAndPath(Voidscape.MODID, name()).toString();
	}

}
