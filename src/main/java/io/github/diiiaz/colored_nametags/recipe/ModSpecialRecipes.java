package io.github.diiiaz.colored_nametags.recipe;

import io.github.diiiaz.colored_nametags.Mod;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.SpecialCraftingRecipe;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModSpecialRecipes {
	
	public static final RecipeSerializer<NameTagDyeRecipe> NAME_TAG_DYE = Registry.register(
			Registries.RECIPE_SERIALIZER,
			Identifier.of(Mod.ID, "special_recipe_nametagdye"),
			new SpecialCraftingRecipe.SpecialRecipeSerializer<>(NameTagDyeRecipe::new)
	                                                                                       );
	
	public static void register() { }
	
}
