package com.teamabnormals.caverns_and_chasms.integration.farmersdelight;

import com.teamabnormals.blueprint.core.util.item.CreativeModeTabContentsPopulator;
import com.teamabnormals.caverns_and_chasms.core.other.CCConstants;
import com.teamabnormals.caverns_and_chasms.core.other.CCTiers.CCItemTiers;
import com.teamabnormals.caverns_and_chasms.core.registry.CCBlocks;
import com.teamabnormals.caverns_and_chasms.core.registry.CCBlocks.CCProperties;
import com.teamabnormals.caverns_and_chasms.core.registry.CCItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.WeatheringCopper.WeatherState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import vectorwing.farmersdelight.common.block.CabinetBlock;
import vectorwing.farmersdelight.common.item.KnifeItem;
import vectorwing.farmersdelight.common.registry.ModBlockEntityTypes;
import vectorwing.farmersdelight.common.registry.ModItems;

import java.util.function.Supplier;

import static net.minecraft.world.item.crafting.Ingredient.of;

public class FDIntegration {
	public static final Supplier<Block> AZALEA_CABINET = () -> new CabinetBlock(CCProperties.AZALEA.chest());

	public static final Supplier<Item> COPPER_KNIFE = createCopperKnife(WeatherState.UNAFFECTED);
	public static final Supplier<Item> EXPOSED_COPPER_KNIFE = createCopperKnife(WeatherState.EXPOSED);
	public static final Supplier<Item> WEATHERED_COPPER_KNIFE = createCopperKnife(WeatherState.WEATHERED);
	public static final Supplier<Item> OXIDIZED_COPPER_KNIFE = createCopperKnife(WeatherState.OXIDIZED);
	public static final Supplier<Item> WAXED_COPPER_KNIFE = createCopperKnife();
	public static final Supplier<Item> WAXED_EXPOSED_COPPER_KNIFE = createCopperKnife();
	public static final Supplier<Item> WAXED_WEATHERED_COPPER_KNIFE = createCopperKnife();
	public static final Supplier<Item> WAXED_OXIDIZED_COPPER_KNIFE = createCopperKnife();

	public static final Supplier<Item> SILVER_KNIFE = createKnife(CCItemTiers.SILVER);
	public static final Supplier<Item> NECROMIUM_KNIFE = () -> new KnifeItem(CCItemTiers.NECROMIUM, ModItems.knifeItem(CCItemTiers.NECROMIUM).fireResistant());

	public static Supplier<Item> createKnife(Tier tier) {
		return () -> new KnifeItem(tier, ModItems.knifeItem(tier));
	}

	public static Supplier<Item> createCopperKnife() {
		return createKnife(CCItemTiers.COPPER);
	}

	public static Supplier<Item> createCopperKnife(WeatherState state) {
		return () -> new WeatheringKnifeItem(state, CCItemTiers.COPPER, ModItems.knifeItem(CCItemTiers.COPPER));
	}

	@SubscribeEvent
	public static void addBlockEntityTypes(BlockEntityTypeAddBlocksEvent event) {
		if (CCConstants.farmersDelight()) {
			event.modify(ModBlockEntityTypes.CABINET.get(), CCBlocks.AZALEA_CABINET.get());
		}
	}

	public static void setupTabEditors() {
		CreativeModeTabContentsPopulator.mod(CCConstants.FARMERS_DELIGHT)
				.tab(ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.fromNamespaceAndPath(CCConstants.FARMERS_DELIGHT, CCConstants.FARMERS_DELIGHT)))
				.addItemsAfter(of(ModItems.FLINT_KNIFE.get()), CCItems.COPPER_KNIFE)
				.addItemsAfter(of(ModItems.GOLDEN_KNIFE.get()), CCItems.SILVER_KNIFE)
				.addItemsAfter(of(ModItems.NETHERITE_KNIFE.get()), CCItems.NECROMIUM_KNIFE)
				.addItemsBefore(of(ModItems.BAMBOO_CABINET.get()), CCBlocks.AZALEA_CABINET);
	}
}
