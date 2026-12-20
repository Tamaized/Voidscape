package tamaized.voidscape.datagen.generator;

import net.neoforged.neoforge.data.event.GatherDataEvent;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.voidscape.datagen.assets.bakedmodel.ModelProviderFactory;
import tamaized.voidscape.datagen.assets.equipment.EquipmentProviderFactory;
import tamaized.voidscape.datagen.assets.lang.LangProviderFactory;
import tamaized.voidscape.datagen.assets.particle.ParticleProviderFactory;

@Component
public class AssetsGenerator {

	@Autowired
	private ModelProviderFactory modelProviderFactory;

	@Autowired
	private LangProviderFactory langProviderFactory;

	@Autowired
	private ParticleProviderFactory particleProviderFactory;

	@Autowired
	private EquipmentProviderFactory equipmentProviderFactory;

	public void generate(GatherDataEvent.Client event) {
		event.addProvider(modelProviderFactory::make);
		event.addProvider(langProviderFactory::make);
		event.addProvider(particleProviderFactory::make);
		event.addProvider(equipmentProviderFactory::make);
	}

}
