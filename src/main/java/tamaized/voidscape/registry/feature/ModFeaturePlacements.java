package tamaized.voidscape.registry.feature;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.Registries;
import tamaized.beanification.Component;
import tamaized.regutil.RegUtil;
import tamaized.voidscape.features.placements.RandomYPlacementMod;
import tamaized.voidscape.features.placements.SeekDownPlacementMod;
import tamaized.voidscape.features.placements.UnderBlockPlacementMod;

import java.util.function.Supplier;

@Component
public class ModFeaturePlacements {

	public final Supplier<MapCodec<RandomYPlacementMod>> RANDOM_Y = RegUtil.register(Registries.PLACEMENT_MODIFIER_TYPE, "random_y", () -> RandomYPlacementMod.CODEC);

	public final Supplier<MapCodec<SeekDownPlacementMod>> SEEK_DOWN = RegUtil.register(Registries.PLACEMENT_MODIFIER_TYPE, "seek", () -> SeekDownPlacementMod.CODEC);

	public final Supplier<MapCodec<UnderBlockPlacementMod>> UNDER_BLOCK = RegUtil.register(Registries.PLACEMENT_MODIFIER_TYPE, "under_block", () -> UnderBlockPlacementMod.CODEC);

}
