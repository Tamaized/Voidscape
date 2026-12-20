package tamaized.voidscape.features.placements;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.InclusiveRange;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;

import java.util.function.Consumer;

public record RandomYPlacementMod(int y) implements PlacementModifier {

	public static final MapCodec<RandomYPlacementMod> CODEC = RecordCodecBuilder.mapCodec(
		schema -> schema.group(
			Codec.INT.fieldOf("y").orElse(0).forGetter(c -> c.y)
		).apply(schema, RandomYPlacementMod::new)
	);

	@Override
	public MapCodec<RandomYPlacementMod> codec() {
		return CODEC;
	}

	@Override
	public void modify(PlacementContext context, RandomSource random, BlockPos pos, Consumer<BlockPos> output) {
		output.accept(pos.above(random.nextInt(y) - y / 2));
	}

	@Override
	public InclusiveRange<Integer> modifyXzDomain(InclusiveRange<Integer> inputDomain) {
		return inputDomain;
	}

}
