package tamaized.voidscape.block;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealSource;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import tamaized.beanification.Autowired;
import tamaized.beanification.Configurable;
import tamaized.voidscape.registry.feature.ModFeatures;

@Configurable
public class ThunderNyliumBlock extends Block implements BonemealableBlock {

	@Autowired
	private ModFeatures features;

	public ThunderNyliumBlock(Properties properties) {
		super(properties);
	}

	@Override
	public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state, BonemealSource source) {
		return level.getBlockState(pos.above()).isAir() && level.isInsideBuildHeight(pos.above());
	}

	@Override
	public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state, BonemealSource source) {
		return true;
	}

	@Override
	public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state, BonemealSource source) {
		BlockPos abovePos = pos.above();
		ChunkGenerator generator = level.getChunkSource().getGenerator();
		place(features.THUNDER_FOREST_VEGETATION_BONEMEAL, level, generator, random, abovePos);
	}

	private void place(ResourceKey<Feature> featureKey, ServerLevel level, ChunkGenerator generator, RandomSource random, BlockPos pos) {
		if (level.isInsideBuildHeight(pos))
			level.registryAccess().get(featureKey).ifPresent(holder -> holder.value().place(level, generator, random, pos));
	}

}
