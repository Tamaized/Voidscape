package tamaized.voidscape.features;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public record ClusterFeature(Holder<BlockStateProvider> provider, BlockPredicate predicate, float chance, int max) implements Feature {

	public static final MapCodec<ClusterFeature> CODEC = RecordCodecBuilder.mapCodec(
		schema -> schema.group(
			BlockStateProvider.CODEC.fieldOf("to_place").forGetter(ClusterFeature::provider),
			BlockPredicate.CODEC.fieldOf("predicate").forGetter(ClusterFeature::predicate),
			Codec.FLOAT.fieldOf("chance").forGetter(ClusterFeature::chance),
			Codec.INT.fieldOf("max").forGetter(ClusterFeature::max)
		).apply(schema, ClusterFeature::new)
	);

	@Override
	public MapCodec<ClusterFeature> codec() {
		return CODEC;
	}

	@Override
	public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin) {
		int count = 0;
		boolean flag = false;
		for (int x = -1; x <= 1; x++) {
			for (int y = -1; y <= 1; y++) {
				for (int z = -1; z <= 1; z++) {
					BlockPos pos = origin.offset(x, y, z);
					if (random.nextFloat() <= chance && place(level, pos, provider.value().getState(level, random, pos), predicate)) {
						flag = true;
						count++;
						if (count >= max)
							return true;
					}
				}
			}
		}
		return flag;
	}

	private boolean place(WorldGenLevel level, BlockPos pos, BlockState state, BlockPredicate predicate) {
		if (predicate.test(level, pos) && state.canSurvive(level, pos)) {
			if (state.getBlock() instanceof DoublePlantBlock) {
				if (!level.isEmptyBlock(pos.above())) {
					return false;
				}
				DoublePlantBlock.placeAt(level, state, pos, 2);
			} else {
				level.setBlock(pos, state, 2);
			}
			return true;
		} else {
			return false;
		}
	}

}
