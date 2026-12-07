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
public class PickaxeItemTagProviderFactory implements IItemTagProviderFactory {

	@Autowired
	private ModToolSetComponentDirectory tools;

	@Override
	public void make(ExposedTagProvider<Item> accessor, HolderLookup.Provider provider) {
		accessor.tag(ItemTags.PICKAXES).addAll(List.of(
			tools.voidicCrystalToolSet().VOIDIC_CRYSTAL_PICKAXE.key(),
			tools.charredToolSet().CHARRED_WARHAMMER.key(),
			tools.titaniteToolSet().TITANITE_PICKAXE.key(),
			tools.ichorToolSet().ICHOR_PICKAXE.key(),
			tools.astralToolSet().ASTRAL_PICKAXE.key()
		));
	}
}
