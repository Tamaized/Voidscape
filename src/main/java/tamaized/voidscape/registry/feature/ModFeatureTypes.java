package tamaized.voidscape.registry.feature;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.Registries;
import tamaized.beanification.Component;
import tamaized.regutil.RegUtil;
import tamaized.voidscape.features.ClusterFeature;
import tamaized.voidscape.features.FluidFeature;
import tamaized.voidscape.features.SpireFeature;
import tamaized.voidscape.features.ThunderVinesFeature;

import java.util.function.Supplier;

@Component
public class ModFeatureTypes {

	public final Supplier<MapCodec<SpireFeature>> SPIRE = RegUtil.register(Registries.FEATURE_TYPE, "spire", () -> SpireFeature.CODEC);

	public final Supplier<MapCodec<FluidFeature>> FLUID = RegUtil.register(Registries.FEATURE_TYPE, "fluid", () -> FluidFeature.CODEC);

	public final Supplier<MapCodec<ClusterFeature>> CLUSTER = RegUtil.register(Registries.FEATURE_TYPE, "cluster", () -> ClusterFeature.CODEC);

	public final Supplier<MapCodec<ThunderVinesFeature>> THUNDER_VINES = RegUtil.register(Registries.FEATURE_TYPE, "thunder_vines", () -> ThunderVinesFeature.CODEC);

}
