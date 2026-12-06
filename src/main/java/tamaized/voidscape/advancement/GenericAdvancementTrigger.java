package tamaized.voidscape.advancement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancements.triggers.SimpleCriterionTrigger;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import java.util.Optional;

public class GenericAdvancementTrigger extends SimpleCriterionTrigger<GenericAdvancementTrigger.Instance> {

	private final Codec<Instance> codec = RecordCodecBuilder.create(instance -> instance.group(
		LootItemCondition.CODEC.optionalFieldOf("player").forGetter(Instance::player)
	).apply(instance, Instance::new));

	public void trigger(ServerPlayer player) {
		this.trigger(player, _ -> true);
	}

	@Override
	public Codec<Instance> codec() {
		return codec;
	}

	public record Instance(Optional<Holder<LootItemCondition>> player) implements SimpleInstance {

		@Override
		public Optional<Holder<LootItemCondition>> player() {
			return player;
		}
	}

}
