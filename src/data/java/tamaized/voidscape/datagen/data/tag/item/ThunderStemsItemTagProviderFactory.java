package tamaized.voidscape.datagen.data.tag.item;

import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Item;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.datagenutil.data.tag.ExposedTagProvider;
import tamaized.voidscape.registry.ModBlockComponentDirectory;
import tamaized.voidscape.registry.ModItemTags;

import java.util.List;

@Component
public class ThunderStemsItemTagProviderFactory implements IItemTagProviderFactory {

	@Autowired
	private ModItemTags itemTags;

	@Autowired
	private ModBlockComponentDirectory blocks;

	@Override
	public void make(ExposedTagProvider<Item> accessor, HolderLookup.Provider provider) {
		accessor.tag(itemTags.THUNDER_STEMS).addAll(List.of(
			blocks.thunderForestBiomeBlocks().THUNDER_STEM_ITEM.key(),
			blocks.thunderForestBiomeBlocks().THUNDER_HYPHAE_ITEM.key(),
			blocks.thunderForestBiomeBlocks().THUNDER_STEM_STRIPPED_ITEM.key(),
			blocks.thunderForestBiomeBlocks().THUNDER_HYPHAE_STRIPPED_ITEM.key()
		));
	}
}
