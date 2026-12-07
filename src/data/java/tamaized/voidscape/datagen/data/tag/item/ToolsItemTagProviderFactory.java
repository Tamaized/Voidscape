package tamaized.voidscape.datagen.data.tag.item;

import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.datagenutil.data.tag.ExposedTagProvider;
import tamaized.voidscape.registry.ModToolSetComponentDirectory;

import java.util.List;

@Component
public class ToolsItemTagProviderFactory implements IItemTagProviderFactory {

	@Autowired
	private ModToolSetComponentDirectory tools;

	@Override
	public void make(ExposedTagProvider<Item> accessor, HolderLookup.Provider provider) {
		accessor.tag(ItemTags.DURABILITY_ENCHANTABLE).addAll(List.of(
			tools.spellTomeSet().VOIDIC_TOME.key(),
			tools.spellTomeSet().CORRUPT_TOME.key(),
			tools.spellTomeSet().TITANITE_TOME.key(),
			tools.spellTomeSet().ICHOR_TOME.key(),
			tools.spellTomeSet().SHROUD_TOME.key()
		));
	}
}
