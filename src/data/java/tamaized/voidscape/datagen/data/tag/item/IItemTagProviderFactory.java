package tamaized.voidscape.datagen.data.tag.item;

import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Item;
import tamaized.datagenutil.data.tag.ExposedTagProvider;

public interface IItemTagProviderFactory {

	void make(ExposedTagProvider<Item> accessor, HolderLookup.Provider provider);

}
