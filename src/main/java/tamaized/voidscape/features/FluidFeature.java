package tamaized.voidscape.features;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.material.FluidState;

public record FluidFeature(FluidState state) implements Feature {

	public static final MapCodec<FluidFeature> CODEC = RecordCodecBuilder.mapCodec(
		schema -> schema.group(
			FluidState.CODEC.fieldOf("state").forGetter(FluidFeature::state)
		).apply(schema, FluidFeature::new)
	);

	@Override
	public MapCodec<FluidFeature> codec() {
		return CODEC;
	}

	@Override
	public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin) {
		level.setBlock(origin, state.createLegacyBlock(), Block.UPDATE_CLIENTS);
		level.scheduleTick(origin, state.getType(), 0);
		return true;
	}

}
