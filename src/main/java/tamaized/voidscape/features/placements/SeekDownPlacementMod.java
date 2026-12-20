package tamaized.voidscape.features.placements;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.InclusiveRange;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;

import java.util.function.Consumer;

import static com.mojang.serialization.Codec.BOOL;

public record SeekDownPlacementMod(boolean check_below) implements PlacementModifier {

	public static final MapCodec<SeekDownPlacementMod> CODEC = RecordCodecBuilder.mapCodec(
		schema -> schema.group(
			BOOL.fieldOf("check_below").orElse(false).forGetter(c -> c.check_below)
		).apply(schema, SeekDownPlacementMod::new)
	);

	@Override
	public MapCodec<SeekDownPlacementMod> codec() {
		return CODEC;
	}

	@Override
	public void modify(PlacementContext context, RandomSource random, BlockPos pos, Consumer<BlockPos> output) {
		final int y = pos.getY();
		BlockPos.MutableBlockPos seek = pos.mutable().move(Direction.UP, random.nextInt(15));
		BlockPos.MutableBlockPos check = seek.mutable().move(Direction.DOWN, 1);
		while ((check_below ? check : seek).getY() > y && seek.getY() > context.level().getMinY() && context.level().getBlockState(check_below ? check : seek).isAir()) {
			seek.move(Direction.DOWN, 1);
			check.move(Direction.DOWN, 1);
		}
		output.accept(seek);
	}

	@Override
	public InclusiveRange<Integer> modifyXzDomain(InclusiveRange<Integer> inputDomain) {
		return inputDomain;
	}

}
