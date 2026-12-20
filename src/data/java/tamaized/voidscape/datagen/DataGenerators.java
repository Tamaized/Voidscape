package tamaized.voidscape.datagen;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.beanification.Directory;
import tamaized.beanification.connector.fml.EventBusPostConstruct;
import tamaized.voidscape.datagen.bootstrap.IBootstrap;
import tamaized.voidscape.datagen.generator.AssetsGenerator;
import tamaized.voidscape.datagen.generator.DataGenerator;

import java.util.Comparator;
import java.util.List;


@Component
public class DataGenerators {

	@Directory(IBootstrap.class)
	private List<IBootstrap> bootstraps;

	@Autowired
	private AssetsGenerator assetsGenerator;

	@Autowired
	private DataGenerator dataGenerator;

	@EventBusPostConstruct
	private void register(IEventBus bus) {
		bus.addListener(GatherDataRegistryEntriesEvent.class, event -> bootstraps.stream()
			.sorted(Comparator.comparingInt(IBootstrap::priority))
			.forEach(bootstrap -> bootstrap.bootstrap(event)));

		bus.addListener(GatherDataEvent.Client.class, event -> {
			assetsGenerator.generate(event);
			dataGenerator.generate(event);
		});
	}

}
