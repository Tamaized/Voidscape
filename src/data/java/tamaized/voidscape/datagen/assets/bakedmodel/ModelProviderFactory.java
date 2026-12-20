package tamaized.voidscape.datagen.assets.bakedmodel;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.data.PackOutput;
import tamaized.beanification.Autowired;
import tamaized.beanification.Component;
import tamaized.datagenutil.assets.bakedmodel.block.BlockModelProviderFactory;
import tamaized.datagenutil.assets.bakedmodel.item.ItemModelProviderFactory;

@Component
public class ModelProviderFactory {

	@Autowired
	private BlockModelProviderFactory blockModelProviderFactory;

	@Autowired
	private ItemModelProviderFactory itemModelProviderFactory;

	public ModelProvider make(PackOutput output) {
		return new ModelProvider(output) {
			@Override
			protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
				blockModelProviderFactory.make(blockModels);
				itemModelProviderFactory.make(itemModels);
			}
		};
	}

}
