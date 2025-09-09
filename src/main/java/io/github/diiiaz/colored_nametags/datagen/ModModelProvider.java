package io.github.diiiaz.colored_nametags.datagen;

import io.github.diiiaz.colored_nametags.Mod;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.*;
import net.minecraft.client.render.item.model.ItemModel;
import net.minecraft.client.render.item.tint.DyeTintSource;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;

public class ModModelProvider extends FabricModelProvider {
	
	public ModModelProvider(FabricDataOutput output) {
		super(output);
	}
	
	@Override
	public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
	}
	
	@Override
	public void generateItemModels(ItemModelGenerator itemModelGenerator) {
		registerNameTag(itemModelGenerator);
	}
	
	public final void registerNameTag(ItemModelGenerator itemModelGenerator) {
		Item item = Items.NAME_TAG;
		Identifier itemModelId = ModelIds.getItemModelId(item);
		Identifier id = Identifier.of(Mod.ID, "item/name_tag");
		Identifier overlay = Identifier.of(Mod.ID, "item/name_tag_overlay");
		
		ItemModel.Unbaked model = ItemModels.tinted(itemModelId, new DyeTintSource(ColorHelper.fullAlpha(15124364)));
		Models.GENERATED_TWO_LAYERS.upload(itemModelId,
		                                   TextureMap.layered(id, overlay),
		                                   itemModelGenerator.modelCollector
		                                  );
		itemModelGenerator.output.accept(item, model);
	}
	
}
