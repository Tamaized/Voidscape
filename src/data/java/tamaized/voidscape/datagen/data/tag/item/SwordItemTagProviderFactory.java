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
public class SwordItemTagProviderFactory implements IItemTagProviderFactory {

	@Autowired
	private ModToolSetComponentDirectory tools;

	@Override
	public void make(ExposedTagProvider<Item> accessor, HolderLookup.Provider provider) {
		accessor.tag(ItemTags.SWORDS).addAll(List.of(
			tools.voidicCrystalToolSet().VOIDIC_CRYSTAL_SWORD.key(),
			tools.corruptToolSet().CORRUPT_SWORD.key(),
			tools.titaniteToolSet().TITANITE_SWORD.key(),
			tools.ichorToolSet().ICHOR_SWORD.key(),
			tools.astralToolSet().ASTRAL_SWORD.key()
		));
	}
}
