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
public class FootArmorItemTagProviderFactory implements IItemTagProviderFactory {

	@Autowired
	private ModArmorSetComponentDirectory armor;

	@Override
	public void make(ExposedTagProvider<Item> accessor, HolderLookup.Provider provider) {
		accessor.tag(ItemTags.FOOT_ARMOR).addAll(List.of(
			armor.voidicCrystalArmorSet().VOIDIC_CRYSTAL_BOOTS.key(),
			armor.corruptArmorSet().CORRUPT_BOOTS.key(),
			armor.titaniteArmorSet().TITANITE_BOOTS.key(),
			armor.ichorArmorSet().ICHOR_BOOTS.key(),
			armor.astralArmorSet().ASTRAL_BOOTS.key(),
			armor.entropicArmorSet().ENTROPIC_BOOTS.key(),
			armor.axiomArmorSet().AXIOM_BOOTS.key()
		));
	}
}
