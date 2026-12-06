package tamaized.voidscape.features.placements;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;

import java.util.function.Consumer;

public record UnderBlockPlacementMod(BlockState state) implements PlacementModifier {

	public static final MapCodec<UnderBlockPlacementMod> CODEC = RecordCodecBuilder.mapCodec(
		schema -> schema.group(
			BlockState.CODEC.fieldOf("state").forGetter(c -> c.state)
		).apply(schema, UnderBlockPlacementMod::new)
	);

	@Override
	public MapCodec<UnderBlockPlacementMod> codec() {
		return CODEC;
	}

	@Override
	public void modify(PlacementContext context, RandomSource random, BlockPos pos, Consumer<BlockPos> output) {
		for (int i = 1; i < 14; i++) {
			BlockPos check = pos.above(i);
			if (check.getY() > context.getLevel().getMaxY())
				break;
			if (context.getBlockState(check).is(state.getBlock())) {
				output.accept(pos);
				return;
			}
		}
	}

}