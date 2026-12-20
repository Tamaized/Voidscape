package tamaized.voidscape.features.placements;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;

public record UnderBlockPlacementFilter(BlockState state) implements PlacementFilter {

	public static final MapCodec<UnderBlockPlacementFilter> CODEC = RecordCodecBuilder.mapCodec(
		schema -> schema.group(
			BlockState.CODEC.fieldOf("state").forGetter(c -> c.state)
		).apply(schema, UnderBlockPlacementFilter::new)
	);

	@Override
	public MapCodec<UnderBlockPlacementFilter> codec() {
		return CODEC;
	}

	@Override
	public boolean shouldPlace(PlacementContext context, RandomSource random, BlockPos pos) {
		for (int i = 1; i < 14; i++) {
			BlockPos check = pos.above(i);
			if (check.getY() > context.level().getMaxY())
				break;
			if (context.getBlockState(check).is(state.getBlock()))
				return true;
		}
		return false;
	}

}