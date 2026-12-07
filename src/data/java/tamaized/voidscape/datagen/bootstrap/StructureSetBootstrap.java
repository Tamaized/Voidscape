package tamaized.voidscape.datagen.bootstrap;

import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.data.event.DatapackRegistryGatherer;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.beanification.Directory;
import tamaized.voidscape.datagen.bootstrap.structureset.StructureSetBootstrapHolder;

import java.util.List;

@Component
public class StructureSetBootstrap implements IBootstrap {

	@Directory(StructureSetBootstrapHolder.class)
	private List<StructureSetBootstrapHolder> structureSets;

	@Autowired
	private StructureBootstrap structureBootstrap;

	@Override
	public int priority() {
		return structureBootstrap.priority() + 1;
	}

	@Override
	public void bootstrap(DatapackRegistryGatherer gatherer) {
		gatherer.add(Registries.STRUCTURE_SET, context -> structureSets.forEach(structureSet -> structureSet.getOrMake(context)));
	}

}
