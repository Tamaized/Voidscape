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
public class AxeItemTagProviderFactory implements IItemTagProviderFactory {

	@Autowired
	private ModToolSetComponentDirectory tools;

	@Override
	public void make(ExposedTagProvider<Item> accessor, HolderLookup.Provider provider) {
		accessor.tag(ItemTags.AXES).addAll(List.of(
			tools.voidicCrystalToolSet().VOIDIC_CRYSTAL_AXE.key(),
			tools.corruptToolSet().CORRUPT_AXE.key(),
			tools.titaniteToolSet().TITANITE_AXE.key(),
			tools.ichorToolSet().ICHOR_AXE.key(),
			tools.astralToolSet().ASTRAL_AXE.key(),
			tools.entropicToolSet().ENTROPIC_AXE.key()
		));
	}
}
