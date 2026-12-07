package tamaized.voidscape.datagen.data.tag.block;

import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.block.Block;
import tamaized.datagenutil.data.tag.ExposedTagProvider;

public interface IBlockTagProviderFactory {

	void make(ExposedTagProvider<Block> accessor, HolderLookup.Provider provider);

}
