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
public class LegArmorItemTagProviderFactory implements IItemTagProviderFactory {

	@Autowired
	private ModArmorSetComponentDirectory armor;

	@Override
	public void make(ExposedTagProvider<Item> accessor, HolderLookup.Provider provider) {
		accessor.tag(ItemTags.LEG_ARMOR).addAll(List.of(
			armor.voidicCrystalArmorSet().VOIDIC_CRYSTAL_LEGS.key(),
			armor.corruptArmorSet().CORRUPT_LEGS.key(),
			armor.titaniteArmorSet().TITANITE_LEGS.key(),
			armor.ichorArmorSet().ICHOR_LEGS.key(),
			armor.astralArmorSet().ASTRAL_LEGS.key(),
			armor.shroudArmorSet().SHROUD_LEGS.key(),
			armor.entropicArmorSet().ENTROPIC_LEGS.key(),
			armor.axiomArmorSet().AXIOM_LEGS.key()
		));
	}
}
