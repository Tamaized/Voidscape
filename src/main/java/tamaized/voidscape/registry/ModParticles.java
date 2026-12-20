package tamaized.voidscape.registry;

import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterParticleGroupsEvent;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import tamaized.beanification.Component;
import tamaized.beanification.connector.fml.EventBusPostConstruct;
import tamaized.beanification.connector.fml.RequiresDist;
import tamaized.regutil.RegUtil;
import tamaized.voidscape.Voidscape;
import tamaized.voidscape.client.particle.ParticleAxiomSpark;
import tamaized.voidscape.client.particle.ParticleGroupAxiomSpark;
import tamaized.voidscape.client.particle.ParticleSpellCloud;
import tamaized.voidscape.particle.ParticleTypeSpellCloud;

@Component
public class ModParticles {

	public final DeferredHolder<ParticleType<?>, ParticleType<ParticleTypeSpellCloud.Options>> SPELL_CLOUD = RegUtil.register(Registries.PARTICLE_TYPE, "spell_cloud", ParticleTypeSpellCloud::new);

	public final DeferredHolder<ParticleType<?>, SimpleParticleType> AXIOM_SPARK = RegUtil.register(Registries.PARTICLE_TYPE, "axiom_spark", () -> new SimpleParticleType(false));

	@EventBusPostConstruct
	@RequiresDist(Dist.CLIENT)
	private void setup(IEventBus bus) {
		ParticleRenderType axiomSparkRenderType = new ParticleRenderType(Identifier.fromNamespaceAndPath(Voidscape.MODID, "axiom_spark").toString(), "AS");

		DependentDeferredRegister.ParticleProviders providers = DependentDeferredRegister.createParticleProviders(Voidscape.MODID);
		providers.registerSpriteRegistration(SPELL_CLOUD, ParticleSpellCloud.Factory::new);
		providers.registerProvider(AXIOM_SPARK, () -> new ParticleAxiomSpark.Provider(axiomSparkRenderType));
		providers.register(bus);

		bus.addListener(RegisterParticleGroupsEvent.class, event -> event.register(axiomSparkRenderType, ParticleGroupAxiomSpark::new));
	}

}
