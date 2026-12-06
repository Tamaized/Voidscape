package tamaized.voidscape.advancement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancements.triggers.SimpleCriterionTrigger;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import java.util.Optional;

public class ItemMatchesAdvancementTrigger extends SimpleCriterionTrigger<ItemMatchesAdvancementTrigger.Instance> {

	private final Codec<Instance> codec = RecordCodecBuilder.create(instance -> instance.group(
		LootItemCondition.CODEC.optionalFieldOf("player").forGetter(Instance::player),
		ItemStackTemplate.CODEC.fieldOf("item").forGetter(Instance::item)
	).apply(instance, Instance::new));

	@Override
	public Codec<Instance> codec() {
		return codec;
	}

	public void trigger(ServerPlayer player, ItemStack stack) {
		this.trigger(player, instance -> instance.test(stack));
	}

	public record Instance(Optional<Holder<LootItemCondition>> player, ItemStackTemplate item) implements SimpleInstance {

		@Override
		public Optional<Holder<LootItemCondition>> player() {
			return player;
		}

		public boolean test(ItemStack item) {
			return ItemStack.isSameItem(item, this.item);
		}
	}

}
