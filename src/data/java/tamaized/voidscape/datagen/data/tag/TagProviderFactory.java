package tamaized.voidscape.datagen.data.tag;

import net.neoforged.neoforge.data.event.GatherDataEvent;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.voidscape.datagen.data.tag.block.BlockTagProviderFactory;
import tamaized.voidscape.datagen.data.tag.damagetype.DamageTypeTagProviderFactory;
import tamaized.voidscape.datagen.data.tag.entity.EntityTypeTagProviderFactory;
import tamaized.voidscape.datagen.data.tag.item.ItemTagProviderFactory;

@Component
public class TagProviderFactory {

	@Autowired
	private BlockTagProviderFactory blockTagProviderFactory;

	@Autowired
	private ItemTagProviderFactory itemTagProviderFactory;

	@Autowired
	private DamageTypeTagProviderFactory damageTypeTagProviderFactory;

	@Autowired
	private EntityTypeTagProviderFactory entityTypeTagProviderFactory;

	public void generate(GatherDataEvent event) {
		event.addProvider(blockTagProviderFactory::make);
		event.addProvider(itemTagProviderFactory::make);
		event.addProvider(damageTypeTagProviderFactory::make);
		event.addProvider(entityTypeTagProviderFactory::make);
	}

}
