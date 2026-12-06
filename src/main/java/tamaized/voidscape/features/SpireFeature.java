package tamaized.voidscape.features;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import tamaized.beanification.Autowired;
import tamaized.voidscape.biome.LayeredBiomeProvider;
import tamaized.voidscape.registry.block.SpireBlocks;

import static com.mojang.serialization.Codec.BOOL;

public record SpireFeature(boolean invert) implements Feature {

	@Autowired
	private static SpireBlocks spireBlocks;

	public static final MapCodec<SpireFeature> CODEC = RecordCodecBuilder.mapCodec(
		schema -> schema.group(
			BOOL.fieldOf("invert").orElse(false).forGetter(SpireFeature::invert)
		).apply(schema, SpireFeature::new)
	);

	@Override
	public MapCodec<SpireFeature> codec() {
		return CODEC;
	}

	@Override
	public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin) {
		BlockPos.MutableBlockPos pos = origin.mutable();
		if (pos.getX() <= 48 && pos.getX() >= -48 && pos.getZ() <= 48 && pos.getZ() >= -48)
			return false;
		int base = pos.getY();
		int length = random.nextInt(25) + 5;
		boolean canGen = false;
		int antiYLimit = chunkGenerator.getBiomeSource() instanceof LayeredBiomeProvider provider ? provider.getLayerY(0) : level.getMinY() + 32;
		while ((invert ? base + length < antiYLimit : base < level.getMaxY() - length) &&
				!(canGen = checkForRoom(level, pos.set(pos.getX(), invert ? base + length : base, pos.getZ()), length, invert)))
			base++;
		if (canGen) {
			genSpire(level, pos.set(pos.getX(), base + length * (invert ? 0 : 1), pos.getZ()), length, random, 5, invert);
			level.setBlock(pos, (invert ? spireBlocks.ANTIROCK : spireBlocks.THUNDERROCK).get().defaultBlockState(), Block.UPDATE_KNOWN_SHAPE | Block.UPDATE_CLIENTS);
			return true;
		}
		return false;
	}

	private boolean checkForRoom(WorldGenLevel level, BlockPos pos, int len, boolean invert) {
		if (!level.getBlockState(pos).is(Blocks.BEDROCK))
			return false;
		for (int i = 0; i < len; i++) {
			BlockPos p = invert ? pos.below(i + 1) : pos.above(i + 1);
			if (p.getY() <= 0)
				return false;
			if (!level.getBlockState(p).isAir())
				return false;
		}
		return true;
	}

	private void genSpire(WorldGenLevel level, BlockPos pos, int len, RandomSource rand, int chance, boolean invert) {
		final int flag = 16 | 2;
		for (int y = len; y > 0; y--) {
			level.setBlock(invert ? pos.above(len - y) : pos.below(len - y), Blocks.BEDROCK.defaultBlockState(), flag);
			if (rand.nextInt(chance) == 0) {
				Direction dir = Direction.Plane.HORIZONTAL.getRandomDirection(rand);
				if (level.getBlockState(pos.relative(dir)).isAir()) {
					genSpire(level, (invert ? pos.above(len - y) : pos.below(len - y)).relative(dir), y, rand, chance * 2, invert);
				}
			}
		}
	}

}
