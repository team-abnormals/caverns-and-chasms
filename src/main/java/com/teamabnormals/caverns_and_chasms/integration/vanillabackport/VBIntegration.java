package com.teamabnormals.caverns_and_chasms.integration.vanillabackport;

import com.blackgear.vanillabackport.common.level.blocks.ShelfBlock;
import com.blackgear.vanillabackport.common.level.items.NautilusArmorItem;
import com.blackgear.vanillabackport.common.level.items.spear.SpearItem;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlockEntities;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlocks;
import com.blackgear.vanillabackport.common.registries.items.ModItems;
import com.teamabnormals.caverns_and_chasms.core.other.CCConstants;
import com.teamabnormals.caverns_and_chasms.core.other.CCTiers.CCArmorMaterials;
import com.teamabnormals.caverns_and_chasms.core.other.CCTiers.CCItemTiers;
import com.teamabnormals.caverns_and_chasms.core.registry.CCBlocks;
import com.teamabnormals.caverns_and_chasms.core.registry.CCBlocks.CCProperties;
import com.teamabnormals.caverns_and_chasms.core.registry.CCItems;
import com.teamabnormals.caverns_and_chasms.integration.vanillabackport.item.CopperSpearItem;
import com.teamabnormals.caverns_and_chasms.integration.vanillabackport.item.WeatheringNautilusArmorItem;
import com.teamabnormals.caverns_and_chasms.integration.vanillabackport.item.WeatheringSpearItem;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.CreativeModeTab.TabVisibility;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.WeatheringCopper.WeatherState;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

import java.util.Arrays;
import java.util.function.Supplier;

import static net.minecraft.world.item.CreativeModeTabs.*;

public class VBIntegration {
	public static final Supplier<Block> AZALEA_SHELF = () -> new ShelfBlock(CCProperties.AZALEA.chiseledBookshelf());

	public static final Supplier<Item> COPPER_SPEAR = createCopperSpear(WeatherState.UNAFFECTED);
	public static final Supplier<Item> EXPOSED_COPPER_SPEAR = createCopperSpear(WeatherState.EXPOSED);
	public static final Supplier<Item> WEATHERED_COPPER_SPEAR = createCopperSpear(WeatherState.WEATHERED);
	public static final Supplier<Item> OXIDIZED_COPPER_SPEAR = createCopperSpear(WeatherState.OXIDIZED);
	public static final Supplier<Item> WAXED_COPPER_SPEAR = createCopperSpear();
	public static final Supplier<Item> WAXED_EXPOSED_COPPER_SPEAR = createCopperSpear();
	public static final Supplier<Item> WAXED_WEATHERED_COPPER_SPEAR = createCopperSpear();
	public static final Supplier<Item> WAXED_OXIDIZED_COPPER_SPEAR = createCopperSpear();
	public static final Supplier<Item> SILVER_SPEAR = () -> new SpearItem(CCItemTiers.SILVER, 0.95F, 0.95F, 0.65F, 7.0F, 9.0F, 6.5F, 5.1F, 12.0F, 4.6F, new Item.Properties());
	public static final Supplier<Item> NECROMIUM_SPEAR = () -> new SpearItem(Tiers.NETHERITE, 1.15F, 1.2F, 0.4F, 2.5F, 7.0F, 5.5F, 5.1F, 8.75F, 4.6F, new Item.Properties().fireResistant());

	public static final Supplier<Item> COPPER_NAUTILUS_ARMOR = createCopperNautilusArmor(CCArmorMaterials.COPPER);
	public static final Supplier<Item> EXPOSED_COPPER_NAUTILUS_ARMOR = createCopperNautilusArmor(CCArmorMaterials.EXPOSED_COPPER, WeatherState.EXPOSED);
	public static final Supplier<Item> WEATHERED_COPPER_NAUTILUS_ARMOR = createCopperNautilusArmor(CCArmorMaterials.WEATHERED_COPPER, WeatherState.WEATHERED);
	public static final Supplier<Item> OXIDIZED_COPPER_NAUTILUS_ARMOR = createCopperNautilusArmor(CCArmorMaterials.OXIDIZED_COPPER, WeatherState.OXIDIZED);
	public static final Supplier<Item> WAXED_COPPER_NAUTILUS_ARMOR = createCopperNautilusArmor(CCArmorMaterials.COPPER);
	public static final Supplier<Item> WAXED_EXPOSED_COPPER_NAUTILUS_ARMOR = createCopperNautilusArmor(CCArmorMaterials.EXPOSED_COPPER);
	public static final Supplier<Item> WAXED_WEATHERED_COPPER_NAUTILUS_ARMOR = createCopperNautilusArmor(CCArmorMaterials.WEATHERED_COPPER);
	public static final Supplier<Item> WAXED_OXIDIZED_COPPER_NAUTILUS_ARMOR = createCopperNautilusArmor(CCArmorMaterials.OXIDIZED_COPPER);
	public static final Supplier<Item> SILVER_NAUTILUS_ARMOR = () -> new NautilusArmorItem(CCArmorMaterials.SILVER, new Properties().stacksTo(1));
	public static final Supplier<Item> NECROMIUM_NAUTILUS_ARMOR = () -> new NautilusArmorItem(CCArmorMaterials.NECROMIUM, new Properties().stacksTo(1).fireResistant());

	public static Supplier<Item> createCopperSpear() {
		return () -> new CopperSpearItem(CCItemTiers.COPPER, new Item.Properties());
	}

	public static Supplier<Item> createCopperSpear(WeatherState state) {
		return () -> new WeatheringSpearItem(state, CCItemTiers.COPPER, new Item.Properties());
	}

	public static Supplier<Item> createCopperNautilusArmor(Holder<ArmorMaterial> material) {
		return () -> new NautilusArmorItem(material, new Item.Properties().stacksTo(1));
	}

	public static Supplier<Item> createCopperNautilusArmor(Holder<ArmorMaterial> material, WeatherState state) {
		return () -> new WeatheringNautilusArmorItem(state, material, new Item.Properties().stacksTo(1));
	}

	@SubscribeEvent
	public static void addBlockEntityTypes(BlockEntityTypeAddBlocksEvent event) {
		if (CCConstants.vanillaBackport()) {
			event.modify(ModBlockEntities.SHELF.get(), CCBlocks.AZALEA_SHELF.get());
		}
	}

	@SubscribeEvent(priority = EventPriority.LOW)
	public static void onBuildCreativeTab(BuildCreativeModeTabContentsEvent event) {
		if (CCConstants.vanillaBackport()) {
			if (event.getTabKey() == FUNCTIONAL_BLOCKS) {
				addItemsBefore(event, ModBlocks.BAMBOO_SHELF.get().asItem(), CCBlocks.AZALEA_SHELF);
			}

			if (event.getTabKey() == COMBAT) {
				addItemsAfter(event, ModItems.COPPER_NAUTILUS_ARMOR.get(), CCItems.COPPER_NAUTILUS_ARMOR);
				addItemsAfter(event, ModItems.COPPER_SPEAR.get(), CCItems.COPPER_SPEAR);
				removeItems(event, ModItems.COPPER_NAUTILUS_ARMOR.get(), ModItems.COPPER_SPEAR.get());

				addItemsAfter(event, ModItems.GOLDEN_SPEAR.get(), CCItems.SILVER_SPEAR);
				addItemsAfter(event, ModItems.NETHERITE_SPEAR.get(), CCItems.NECROMIUM_SPEAR);

				addItemsAfter(event, ModItems.GOLDEN_NAUTILUS_ARMOR.get(), CCItems.SILVER_NAUTILUS_ARMOR);
				addItemsAfter(event, ModItems.NETHERITE_NAUTILUS_ARMOR.get(), CCItems.NECROMIUM_NAUTILUS_ARMOR);
			}
		}
	}

	private static void removeItems(BuildCreativeModeTabContentsEvent event, ItemLike... items) {
		Arrays.stream(items).forEach(item -> event.remove(new ItemStack(item), TabVisibility.PARENT_AND_SEARCH_TABS));
	}

	public static void tryInsertAfter(BuildCreativeModeTabContentsEvent event, ItemStack existingEntry, ItemStack newEntry, TabVisibility visibility) {
		if (tryInsert(event, existingEntry, newEntry, visibility)) {
			event.insertAfter(existingEntry, newEntry, visibility);
		}
	}

	public static void tryInsertBefore(BuildCreativeModeTabContentsEvent event, ItemStack existingEntry, ItemStack newEntry, TabVisibility visibility) {
		if (tryInsert(event, existingEntry, newEntry, visibility)) {
			event.insertBefore(existingEntry, newEntry, visibility);
		}
	}

	public static boolean tryInsert(BuildCreativeModeTabContentsEvent event, ItemStack existingEntry, ItemStack newEntry, TabVisibility visibility) {
		if (visibility == TabVisibility.PARENT_TAB_ONLY || visibility == TabVisibility.PARENT_AND_SEARCH_TABS) {
			if (!event.getParentEntries().contains(existingEntry) || event.getParentEntries().contains(newEntry)) {
				return false;
			}
		}
		if (visibility == TabVisibility.SEARCH_TAB_ONLY || visibility == TabVisibility.PARENT_AND_SEARCH_TABS) {
			return event.getSearchEntries().contains(existingEntry) && !event.getSearchEntries().contains(newEntry);
		}
		return true;
	}

	private static void addItemsBefore(BuildCreativeModeTabContentsEvent event, ItemLike before, ItemLike... items) {
		Arrays.stream(items).forEach(item -> tryInsertBefore(event, new ItemStack(before), new ItemStack(item), TabVisibility.PARENT_AND_SEARCH_TABS));
	}

	public static void addItemsAfter(BuildCreativeModeTabContentsEvent event, ItemLike after, ItemLike... items) {
		ItemStack currentAfter = new ItemStack(after);
		for (ItemLike item : items) {
			ItemStack itemStack = new ItemStack(item);
			tryInsertAfter(event, currentAfter, itemStack, TabVisibility.PARENT_AND_SEARCH_TABS);
			currentAfter = itemStack;
		}
	}
}
