package tamaized.voidscape.registry.block;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredHolder;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.regutil.RegUtil;
import tamaized.voidscape.block.EtherealPlantBlock;
import tamaized.voidscape.registry.ModItemProperties;

import java.util.function.Supplier;

@Component
public class EtherealFruitBlocks {

	@Autowired
	private ModItemProperties itemProperties;

	public final DeferredHolder<Block, Block> VOID = RegUtil.register(Registries.BLOCK, "ethereal_fruit_void",
		(id) -> new EtherealPlantBlock(Block.Properties.of()
			.setId(ResourceKey.create(Registries.BLOCK, id))
			.sound(BlockSoundSets.CROP)
			.mapColor(MapColor.COLOR_PURPLE)
			.noCollision()
			.instabreak()
			.pushReaction(PushReaction.POPPED)
			.offsetType(BlockBehaviour.OffsetType.XYZ)
		)
	);
	public final Supplier<Item> VOID_ITEM = RegUtil.register(Registries.ITEM, VOID.getId().getPath() + "_block",
		(id) -> new BlockItem(
			VOID.get(),
			itemProperties.DEFAULT.apply(id).overrideDescription(VOID.get().getDescriptionId())
		)
	);

	public final DeferredHolder<Block, Block> NULL = RegUtil.register(Registries.BLOCK, "ethereal_fruit_null",
		(id) -> new EtherealPlantBlock(Block.Properties.of()
			.setId(ResourceKey.create(Registries.BLOCK, id))
			.sound(BlockSoundSets.CROP)
			.mapColor(MapColor.COLOR_LIGHT_GRAY)
			.noCollision()
			.instabreak()
			.pushReaction(PushReaction.POPPED)
			.offsetType(BlockBehaviour.OffsetType.XYZ)
		)
	);
	public final Supplier<Item> NULL_ITEM = RegUtil.register(Registries.ITEM, NULL.getId().getPath() + "_block",
		(id) -> new BlockItem(
			NULL.get(),
			itemProperties.DEFAULT.apply(id).overrideDescription(NULL.get().getDescriptionId())
		)
	);

	public final DeferredHolder<Block, Block> OVERWORLD = RegUtil.register(Registries.BLOCK, "ethereal_fruit_overworld",
		(id) -> new EtherealPlantBlock(Block.Properties.of()
			.setId(ResourceKey.create(Registries.BLOCK, id))
			.sound(BlockSoundSets.CROP)
			.mapColor(MapColor.COLOR_CYAN)
			.noCollision()
			.instabreak()
			.pushReaction(PushReaction.POPPED)
			.offsetType(BlockBehaviour.OffsetType.XYZ)
		)
	);
	public final Supplier<Item> OVERWORLD_ITEM = RegUtil.register(Registries.ITEM, OVERWORLD.getId().getPath() + "_block",
		(id) -> new BlockItem(
			OVERWORLD.get(),
			itemProperties.DEFAULT.apply(id).overrideDescription(OVERWORLD.get().getDescriptionId())
		)
	);

	public final DeferredHolder<Block, Block> NETHER = RegUtil.register(Registries.BLOCK, "ethereal_fruit_nether",
		(id) -> new EtherealPlantBlock(Block.Properties.of()
			.setId(ResourceKey.create(Registries.BLOCK, id))
			.sound(BlockSoundSets.CROP)
			.mapColor(MapColor.COLOR_RED)
			.noCollision()
			.instabreak()
			.pushReaction(PushReaction.POPPED)
			.offsetType(BlockBehaviour.OffsetType.XYZ)
		)
	);
	public final Supplier<Item> NETHER_ITEM = RegUtil.register(Registries.ITEM, NETHER.getId().getPath() + "_block",
		(id) -> new BlockItem(
			NETHER.get(),
			itemProperties.DEFAULT.apply(id).overrideDescription(NETHER.get().getDescriptionId())
		)
	);

	public final DeferredHolder<Block, Block> END = RegUtil.register(Registries.BLOCK, "ethereal_fruit_end",
		(id) -> new EtherealPlantBlock(Block.Properties.of()
			.setId(ResourceKey.create(Registries.BLOCK, id))
			.sound(BlockSoundSets.CROP)
			.mapColor(MapColor.COLOR_PINK)
			.noCollision()
			.instabreak()
			.pushReaction(PushReaction.POPPED)
			.offsetType(BlockBehaviour.OffsetType.XYZ)
		)
	);
	public final Supplier<Item> END_ITEM = RegUtil.register(Registries.ITEM, END.getId().getPath() + "_block",
		(id) -> new BlockItem(
			END.get(),
			itemProperties.DEFAULT.apply(id).overrideDescription(END.get().getDescriptionId())
		)
	);

}
