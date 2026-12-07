package tamaized.voidscape.datagen.data.tag.item;

import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.datagenutil.data.tag.ExposedTagProvider;
import tamaized.voidscape.registry.ModArmorSetComponentDirectory;

import java.util.List;

@Component
public class ChestArmorItemTagProviderFactory implements IItemTagProviderFactory {

	@Autowired
	private ModArmorSetComponentDirectory armor;

	@Override
	public void make(ExposedTagProvider<Item> accessor, HolderLookup.Provider provider) {
		accessor.tag(ItemTags.CHEST_ARMOR).addAll(List.of(
			armor.voidicCrystalArmorSet().VOIDIC_CRYSTAL_CHEST.key(),
			armor.corruptArmorSet().CORRUPT_CHEST.key(),
			armor.titaniteArmorSet().TITANITE_CHEST.key(),
			armor.ichorArmorSet().ICHOR_CHEST.key(),
			armor.astralArmorSet().ASTRAL_CHEST.key(),
			armor.shroudArmorSet().SHROUD_CHEST.key(),
			armor.entropicArmorSet().ENTROPIC_CHEST.key(),
			armor.axiomArmorSet().AXIOM_CHEST.key()
		));
	}
}
