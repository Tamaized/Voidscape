package tamaized.voidscape.datagen.data.tag.item;

import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Item;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.datagenutil.data.tag.ExposedTagProvider;
import tamaized.voidscape.registry.ModItemTags;
import tamaized.voidscape.registry.ModToolSetComponentDirectory;

import java.util.List;

@Component
public class VoidToolLadderItemTagProviderFactory implements IItemTagProviderFactory {

	@Autowired
	private ModItemTags itemTags;

	@Autowired
	private ModToolSetComponentDirectory tools;

	@Override
	public void make(ExposedTagProvider<Item> accessor, HolderLookup.Provider provider) {
		accessor.tag(itemTags.VOIDIC_CRYSTAL_TOOLS).addAll(List.of(
			tools.voidicCrystalToolSet().VOIDIC_CRYSTAL_SWORD.key(),
			tools.voidicCrystalToolSet().VOIDIC_CRYSTAL_BOW.key(),
			tools.voidicCrystalToolSet().VOIDIC_CRYSTAL_XBOW.key(),
			tools.voidicCrystalToolSet().VOIDIC_CRYSTAL_SHIELD.key(),
			tools.voidicCrystalToolSet().VOIDIC_CRYSTAL_AXE.key(),
			tools.voidicCrystalToolSet().VOIDIC_CRYSTAL_PICKAXE.key()
		));

		accessor.tag(itemTags.CHARRED_TOOLS).add(
			tools.charredToolSet().CHARRED_WARHAMMER.key()
		);

		accessor.tag(itemTags.CORRUPT_TOOLS).addAll(List.of(
			tools.corruptToolSet().CORRUPT_SWORD.key(),
			tools.corruptToolSet().CORRUPT_BOW.key(),
			tools.corruptToolSet().CORRUPT_XBOW.key(),
			tools.corruptToolSet().CORRUPT_AXE.key()
		));

		accessor.tag(itemTags.TITANITE_TOOLS).addAll(List.of(
			tools.titaniteToolSet().TITANITE_HOE.key(),
			tools.titaniteToolSet().TITANITE_SWORD.key(),
			tools.titaniteToolSet().TITANITE_BOW.key(),
			tools.titaniteToolSet().TITANITE_XBOW.key(),
			tools.titaniteToolSet().TITANITE_AXE.key(),
			tools.titaniteToolSet().TITANITE_PICKAXE.key()
		));

		accessor.tag(itemTags.ICHOR_TOOLS).addAll(List.of(
			tools.ichorToolSet().ICHOR_SWORD.key(),
			tools.ichorToolSet().ICHOR_BOW.key(),
			tools.ichorToolSet().ICHOR_XBOW.key(),
			tools.ichorToolSet().ICHOR_AXE.key(),
			tools.ichorToolSet().ICHOR_PICKAXE.key()
		));

		accessor.tag(itemTags.ASTRAL_TOOLS).addAll(List.of(
			tools.astralToolSet().ASTRAL_SWORD.key(),
			tools.astralToolSet().ASTRAL_AXE.key(),
			tools.astralToolSet().ASTRAL_PICKAXE.key(),
			tools.astralToolSet().ASTRAL_SHOVEL.key(),
			tools.astralToolSet().ASTRAL_BOW.key(),
			tools.astralToolSet().ASTRAL_XBOW.key(),
			tools.entropicToolSet().ENTROPIC_AXE.key(),
			tools.entropicToolSet().ENTROPIC_SHIELD.key(),
			tools.axiomToolSet().AXIOM_XBOW.key()
		));
	}
}
