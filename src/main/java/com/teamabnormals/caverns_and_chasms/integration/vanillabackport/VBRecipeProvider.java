package com.teamabnormals.caverns_and_chasms.integration.vanillabackport;

import com.blackgear.vanillabackport.common.registries.items.ModItems;
import com.teamabnormals.caverns_and_chasms.core.CavernsAndChasms;
import com.teamabnormals.caverns_and_chasms.core.data.server.CCRecipeProvider;
import com.teamabnormals.caverns_and_chasms.core.other.CCConstants;
import com.teamabnormals.caverns_and_chasms.core.other.tags.CCItemTags;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.concurrent.CompletableFuture;

import static com.teamabnormals.caverns_and_chasms.core.registry.CCItems.NECROMIUM_NAUTILUS_ARMOR;
import static com.teamabnormals.caverns_and_chasms.core.registry.CCItems.NECROMIUM_SPEAR;

public abstract class VBRecipeProvider extends CCRecipeProvider {

	public VBRecipeProvider(PackOutput output, CompletableFuture<Provider> registries) {
		super(output, registries);
	}

	public static void addRecipes(RecipeOutput output, Provider provider) {
		if (!CCConstants.vanillaBackport())
			return;

		SmithingTransformRecipeBuilder.smithing(Ingredient.of(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE), Ingredient.of(ModItems.DIAMOND_SPEAR.get()), Ingredient.of(CCItemTags.INGOTS_NECROMIUM), RecipeCategory.COMBAT, NECROMIUM_SPEAR.get()).unlocks("has_necromium_ingot", has(CCItemTags.INGOTS_NECROMIUM)).save(output.withConditions(VANILLA_BACKPORT_LOADED), CavernsAndChasms.location("necromium_spear_smithing"));
		SmithingTransformRecipeBuilder.smithing(Ingredient.of(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE), Ingredient.of(ModItems.DIAMOND_NAUTILUS_ARMOR.get()), Ingredient.of(CCItemTags.INGOTS_NECROMIUM), RecipeCategory.COMBAT, NECROMIUM_NAUTILUS_ARMOR.get()).unlocks("has_necromium_ingot", has(CCItemTags.INGOTS_NECROMIUM)).save(output.withConditions(VANILLA_BACKPORT_LOADED), CavernsAndChasms.location("necromium_nautilus_armor_smithing"));
	}
}
