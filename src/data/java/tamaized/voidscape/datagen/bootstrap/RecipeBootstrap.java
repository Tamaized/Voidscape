package tamaized.voidscape.datagen.bootstrap;

import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.data.recipes.RecipeProvider;
import tamaized.beanification.Component;
import tamaized.beanification.Directory;
import tamaized.datagenutil.data.recipe.RecipeHolder;

import java.util.List;

@Component
public class RecipeBootstrap implements IBootstrap {

	@Directory(RecipeHolder.class)
	private List<RecipeHolder> recipeGenerators;

	@Override
	public RegistrySetBuilder bootstrap(RegistrySetBuilder builder) {
		return builder.add(RecipeProvider.asBootstrap((recipeOutput, advancementOutput) -> new RecipeProvider(recipeOutput, advancementOutput) {
			@Override
			protected void buildRecipes() {
				recipeGenerators.forEach(generator -> generator.make(items, output));
			}
		}));
	}

}
