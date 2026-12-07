package tamaized.voidscape.datagen.bootstrap.recipe.misc;

import net.minecraft.core.HolderGetter;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.datagenutil.data.recipe.RecipeHolder;
import tamaized.datagenutil.data.recipe.RecipeProviderUtil;
import tamaized.voidscape.Voidscape;
import tamaized.voidscape.registry.ModBlockComponentDirectory;
import tamaized.voidscape.registry.ModItemComponentDirectory;

@Component
public class FleshBlockRecipeGenerator extends RecipeHolder {

	@Autowired
	private ModBlockComponentDirectory blocks;

	@Autowired
	private ModItemComponentDirectory items;

	@Autowired
	private RecipeProviderUtil recipeProviderUtil;

	@Override
	public void make(HolderGetter<Item> itemProvider, RecipeOutput recipeOutput) {
		ShapedRecipeBuilder.shaped(
				itemProvider,
				RecipeCategory.BUILDING_BLOCKS,
				blocks.materialBlocks().FLESH_BLOCK.get()
			)
			.pattern("CCC")
			.pattern("CCC")
			.pattern("CCC")
			.define('C', items.materialItems().FLESH_CHUNK.get())
			.unlockedBy("has_template", recipeProviderUtil.has(itemProvider, items.materialItems().FLESH_CHUNK.get()))
			.save(recipeOutput);

		ShapelessRecipeBuilder.shapeless(
				itemProvider,
				RecipeCategory.MISC,
				items.materialItems().FLESH_CHUNK.get(),
				9
			)
			.requires(blocks.materialBlocks().FLESH_BLOCK.get())
			.unlockedBy("has_template", recipeProviderUtil.has(itemProvider, items.materialItems().FLESH_CHUNK.get()))
			.save(recipeOutput, Identifier.fromNamespaceAndPath(Voidscape.MODID, "flesh_block_reverse").toString());
	}

}
