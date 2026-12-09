package com.teamabnormals.caverns_and_chasms.integration.farmersdelight;

import com.teamabnormals.blueprint.core.api.conditions.BlueprintAndCondition;
import com.teamabnormals.boatload.core.api.BoatloadBoatType;
import com.teamabnormals.caverns_and_chasms.core.CavernsAndChasms;
import com.teamabnormals.caverns_and_chasms.core.data.server.CCRecipeProvider;
import com.teamabnormals.caverns_and_chasms.core.other.CCConstants;
import com.teamabnormals.caverns_and_chasms.core.other.tags.CCItemTags;
import com.teamabnormals.caverns_and_chasms.integration.boatload.CCBoatTypes;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.state.properties.WoodType;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.data.builder.CuttingBoardRecipeBuilder;
import vectorwing.farmersdelight.data.recipe.CuttingRecipes;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import static com.teamabnormals.caverns_and_chasms.core.registry.CCBlocks.*;
import static com.teamabnormals.caverns_and_chasms.core.registry.CCItems.*;

public abstract class FDRecipeProvider extends CCRecipeProvider {

	public FDRecipeProvider(PackOutput output, CompletableFuture<Provider> registries) {
		super(output, registries);
	}

	public static void addRecipes(RecipeOutput output, Provider provider) {
		if (!CCConstants.farmersDelight())
			return;

		SmithingTransformRecipeBuilder.smithing(Ingredient.of(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE), Ingredient.of(ModItems.DIAMOND_KNIFE.get()), Ingredient.of(CCItemTags.INGOTS_NECROMIUM), RecipeCategory.COMBAT, NECROMIUM_KNIFE.get()).unlocks("has_necromium_ingot", has(CCItemTags.INGOTS_NECROMIUM)).save(output.withConditions(FARMERS_DELIGHT_LOADED), CavernsAndChasms.location("necromium_knife_smithing"));

		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(TMT_MINECART), CuttingRecipes.HOES, Items.MINECART).addResult(TMT).addSound(SoundEvents.METAL_BREAK).salvaging().save(output.withConditions(FARMERS_DELIGHT_LOADED));
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(LAPIS_LAZULI_BRICKS.get()), CuttingRecipes.PICKAXES, Items.LAPIS_LAZULI, 4).salvaging().save(output.withConditions(FARMERS_DELIGHT_LOADED));
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(SPINEL_BRICKS.get()), CuttingRecipes.PICKAXES, SPINEL.get(), 4).salvaging().save(output.withConditions(FARMERS_DELIGHT_LOADED));

		cuttingRecipe(output, FALSE_HOPE, Items.YELLOW_DYE, 2);
		cuttingRecipe(output, MOSCHATEL, Items.GREEN_DYE, 2);

		cabinetRecipe(output, AZALEA_CABINET, AZALEA_SLAB, AZALEA_TRAPDOOR);
		salvagePlankFromFurniture(output, CCProperties.AZALEA_WOOD_TYPE, AZALEA_PLANKS, List.of(AZALEA_DOOR, AZALEA_TRAPDOOR, AZALEA_SIGNS.getFirst(), AZALEA_HANGING_SIGNS.getFirst(), AZALEA_FENCE, AZALEA_FENCE_GATE, AZALEA_PRESSURE_PLATE, AZALEA_BUTTON, AZALEA_BOAT, AZALEA_CABINET));
		salvageBlockFromVehicle(output, CCBoatTypes.AZALEA);
		stripLogForBark(output, AZALEA_LOG, STRIPPED_AZALEA_LOG);
		stripLogForBark(output, AZALEA_WOOD, STRIPPED_AZALEA_WOOD);
	}

	public static void cuttingRecipe(RecipeOutput output, ItemLike input, ItemLike cut, int count) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(input), CuttingRecipes.KNIVES, cut, count).save(output.withConditions(FARMERS_DELIGHT_LOADED));
	}

	public static void cabinetRecipe(RecipeOutput output, ItemLike block, ItemLike slab, ItemLike trapdoor) {
		ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, block).pattern("___").pattern("D D").pattern("___").define('_', slab).define('D', trapdoor).unlockedBy(getHasName(trapdoor), has(trapdoor)).group("fd_cabinet").save(output.withConditions(FARMERS_DELIGHT_LOADED));
	}

	public static void salvagePlankFromFurniture(RecipeOutput output, WoodType woodType, ItemLike plank, List<? extends ItemLike> furniture) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(furniture.stream().map(ItemStack::new)), CuttingRecipes.AXES, plank, 1, 0.75F).salvaging().save(output.withConditions(FARMERS_DELIGHT_LOADED), ResourceLocation.parse(woodType.name()).withPrefix("salvaging/").withSuffix("_furniture"));
	}

	public static void salvageBlockFromVehicle(RecipeOutput output, BoatloadBoatType boatType) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(boatType.chestBoat().get()), CuttingRecipes.HOES, boatType.boat().get()).addResult(Items.CHEST).salvaging().save(output.withConditions(FARMERS_DELIGHT_LOADED));
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(boatType.furnaceBoat().get()), CuttingRecipes.HOES, boatType.boat().get()).addResult(Items.FURNACE).salvaging().save(output.withConditions(new BlueprintAndCondition(BOATLOADED, FARMERS_DELIGHT_LOADED)));
	}

	public static void stripLogForBark(RecipeOutput output, ItemLike log, ItemLike strippedLog) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(log), CuttingRecipes.AXES_STRIP, strippedLog).addResult(ModItems.TREE_BARK.get()).addSound(SoundEvents.AXE_STRIP).save(output.withConditions(FARMERS_DELIGHT_LOADED));
	}
}
