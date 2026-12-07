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
public class HeadArmorItemTagProviderFactory implements IItemTagProviderFactory {

	@Autowired
	private ModArmorSetComponentDirectory armor;

	@Override
	public void make(ExposedTagProvider<Item> accessor, HolderLookup.Provider provider) {
		accessor.tag(ItemTags.HEAD_ARMOR).addAll(List.of(
			armor.voidicCrystalArmorSet().VOIDIC_CRYSTAL_HELMET.key(),
			armor.corruptArmorSet().CORRUPT_HELMET.key(),
			armor.titaniteArmorSet().TITANITE_HELMET.key(),
			armor.ichorArmorSet().ICHOR_HELMET.key(),
			armor.astralArmorSet().ASTRAL_HELMET.key(),
			armor.shroudArmorSet().SHROUD_HELMET.key(),
			armor.entropicArmorSet().ENTROPIC_HELMET.key()
		));
	}
}
