package tamaized.voidscape.registry.fluid;

import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.common.SoundActions;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.regutil.RegUtil;
import tamaized.voidscape.fluid.VoidicFluid;

import java.util.function.Supplier;

@Component
public class ModFluids {

	@Autowired
	private ModFluidBuckets fluidBuckets;

	public final Supplier<FlowingFluid> VOIDIC = RegUtil.register(Registries.FLUID, "voidic", () -> new VoidicFluid(
		Fluid.Properties.of()
			.bucketItem(fluidBuckets.VOIDIC.key())
			.soundEvent(SoundEvents.BUCKET_FILL_LAVA)
			.sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY_LAVA)
			.lightEmission(1)
	));

}
