package tamaized.voidscape.datagen.data.tag.block;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.world.level.block.Block;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.datagenutil.data.tag.ExposedTagProvider;
import tamaized.voidscape.registry.tool.VoidToolLadder;

@Component
public class IncorrectBlocksForVoidToolBlockTagProviderFactory implements IBlockTagProviderFactory {

	@Autowired
	private VoidToolLadder ladder;

	@Override
	public void make(ExposedTagProvider<Block> accessor, HolderLookup.Provider provider) {
		ladder.rungs().forEach(rung -> rung.incorrectBlocks().ifPresent(incorrectBlocks -> {
			TagAppender<Block> appender = accessor.tag(incorrectBlocks);
			ladder.blocksAbove(rung).forEach(appender::addTag);
		}));
	}
}
