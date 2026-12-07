package tamaized.voidscape.datagen.bootstrap;

import net.neoforged.neoforge.data.event.DatapackRegistryGatherer;

public interface IBootstrap {

	default int priority() {
		return 0;
	}

	void bootstrap(DatapackRegistryGatherer gatherer);

}
