package tamaized.voidscape.features;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.GrowingPlantHeadBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import tamaized.beanification.Autowired;
import tamaized.voidscape.registry.block.ThunderForestBiomeBlocks;
import tamaized.voidscape.util.DirectionUtil;

public record ThunderVinesFeature() implements Feature {

	@Autowired
	private static DirectionUtil directionUtil;

	@Autowired
	private static ThunderForestBiomeBlocks thunderForestBiomeBlocks;

	public static final MapCodec<ThunderVinesFeature> CODEC = MapCodec.unit(ThunderVinesFeature::new);

	@Override
	public MapCodec<ThunderVinesFeature> codec() {
		return CODEC;
	}

	@Override
	public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin) {
		if (!level.isEmptyBlock(origin)) {
			return false;
		} else {
			BlockState blockstate = level.getBlockState(origin.above());
			if (!blockstate.is(thunderForestBiomeBlocks.THUNDER_WART.get())) {
				return false;
			} else {
				placeRoofWart(level, random, origin);
				placeRoofVines(level, random, origin);
				return true;
			}
		}
	}

	private void placeRoofWart(LevelAccessor pLevel, RandomSource pRandom, BlockPos pPos) {
		pLevel.setBlock(pPos, thunderForestBiomeBlocks.THUNDER_WART.get().defaultBlockState(), 2);
		BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos();
		BlockPos.MutableBlockPos blockpos$mutableblockpos1 = new BlockPos.MutableBlockPos();

		for(int i = 0; i < 200; ++i) {
			blockpos$mutableblockpos.setWithOffset(pPos, pRandom.nextInt(6) - pRandom.nextInt(6), pRandom.nextInt(2) - pRandom.nextInt(5), pRandom.nextInt(6) - pRandom.nextInt(6));
			if (pLevel.isEmptyBlock(blockpos$mutableblockpos)) {
				int j = 0;

				for(Direction direction : directionUtil.getAllDirections()) {
					BlockState blockstate = pLevel.getBlockState(blockpos$mutableblockpos1.setWithOffset(blockpos$mutableblockpos, direction));
					if (blockstate.is(thunderForestBiomeBlocks.THUNDER_WART.get())) {
						++j;
					}

					if (j > 1) {
						break;
					}
				}

				if (j == 1) {
					pLevel.setBlock(blockpos$mutableblockpos, thunderForestBiomeBlocks.THUNDER_WART.get().defaultBlockState(), 2);
				}
			}
		}

	}

	private void placeRoofVines(LevelAccessor pLevel, RandomSource pRandom, BlockPos pPos) {
		BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos();

		for(int i = 0; i < 100; ++i) {
			blockpos$mutableblockpos.setWithOffset(pPos, pRandom.nextInt(8) - pRandom.nextInt(8), pRandom.nextInt(2) - pRandom.nextInt(7), pRandom.nextInt(8) - pRandom.nextInt(8));
			if (pLevel.isEmptyBlock(blockpos$mutableblockpos)) {
				BlockState blockstate = pLevel.getBlockState(blockpos$mutableblockpos.above());
				if (blockstate.is(thunderForestBiomeBlocks.THUNDER_WART.get())) {
					int j = Mth.nextInt(pRandom, 1, 8);
					if (pRandom.nextInt(6) == 0) {
						j *= 2;
					}

					if (pRandom.nextInt(5) == 0) {
						j = 1;
					}

					int k = 17;
					int l = 25;
					placeWeepingVinesColumn(pLevel, pRandom, blockpos$mutableblockpos, j, 17, 25);
				}
			}
		}

	}

	private void placeWeepingVinesColumn(LevelAccessor pLevel, RandomSource pRandom, BlockPos.MutableBlockPos pPos, int pHeight, int pMinAge, int pMaxAge) {
		for(int i = 0; i <= pHeight; ++i) {
			if (pLevel.isEmptyBlock(pPos)) {
				if (i == pHeight || !pLevel.isEmptyBlock(pPos.below())) {
					pLevel.setBlock(pPos, thunderForestBiomeBlocks.THUNDER_VINES.get().defaultBlockState().setValue(GrowingPlantHeadBlock.AGE, Mth.nextInt(pRandom, pMinAge, pMaxAge)), 2);
					break;
				}

				pLevel.setBlock(pPos, thunderForestBiomeBlocks.THUNDER_VINES_PLANT.get().defaultBlockState(), 2);
			}

			pPos.move(Direction.DOWN);
		}

	}

}
