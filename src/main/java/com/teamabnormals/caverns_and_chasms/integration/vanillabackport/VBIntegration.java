package com.teamabnormals.caverns_and_chasms.integration.vanillabackport;

import com.blackgear.vanillabackport.common.level.blocks.ShelfBlock;
import com.blackgear.vanillabackport.common.level.blocks.properties.SharedBlockProperties;
import com.blackgear.vanillabackport.common.level.items.spear.SpearItem;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlockEntities;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlocks;
import com.teamabnormals.caverns_and_chasms.core.other.CCTiers.CCArmorMaterials;
import com.teamabnormals.caverns_and_chasms.core.other.CCTiers.CCItemTiers;
import com.teamabnormals.caverns_and_chasms.core.registry.CCBlocks;
import com.teamabnormals.caverns_and_chasms.core.registry.CCBlocks.CCProperties;
import com.teamabnormals.caverns_and_chasms.integration.vanillabackport.item.*;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.WeatheringCopper.WeatherState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;

import java.util.function.Supplier;

public class VBIntegration {
	public static final BlockBehaviour.Properties RESIN_BRICK = SharedBlockProperties.RESIN_BRICKS;
	public static final Supplier<Block> AZALEA_SHELF = () -> new ShelfBlock(CCProperties.AZALEA.shelf());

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

	public static final Supplier<Item> COPPER_NAUTILUS_ARMOR = createCopperNautilusArmor(CCArmorMaterials.COPPER, WeatherState.UNAFFECTED);
	public static final Supplier<Item> EXPOSED_COPPER_NAUTILUS_ARMOR = createCopperNautilusArmor(CCArmorMaterials.EXPOSED_COPPER, WeatherState.EXPOSED);
	public static final Supplier<Item> WEATHERED_COPPER_NAUTILUS_ARMOR = createCopperNautilusArmor(CCArmorMaterials.WEATHERED_COPPER, WeatherState.WEATHERED);
	public static final Supplier<Item> OXIDIZED_COPPER_NAUTILUS_ARMOR = createCopperNautilusArmor(CCArmorMaterials.OXIDIZED_COPPER, WeatherState.OXIDIZED);
	public static final Supplier<Item> WAXED_COPPER_NAUTILUS_ARMOR = createCopperNautilusArmor(CCArmorMaterials.COPPER);
	public static final Supplier<Item> WAXED_EXPOSED_COPPER_NAUTILUS_ARMOR = createCopperNautilusArmor(CCArmorMaterials.EXPOSED_COPPER);
	public static final Supplier<Item> WAXED_WEATHERED_COPPER_NAUTILUS_ARMOR = createCopperNautilusArmor(CCArmorMaterials.WEATHERED_COPPER);
	public static final Supplier<Item> WAXED_OXIDIZED_COPPER_NAUTILUS_ARMOR = createCopperNautilusArmor(CCArmorMaterials.OXIDIZED_COPPER);
	public static final Supplier<Item> SILVER_NAUTILUS_ARMOR = () -> new SilverNautilusArmorItem(CCArmorMaterials.SILVER, new Properties().stacksTo(1));
	public static final Supplier<Item> NECROMIUM_NAUTILUS_ARMOR = () -> new NecromiumNautilusArmorItem(CCArmorMaterials.NECROMIUM, new Properties().stacksTo(1).fireResistant());

	public static Supplier<Item> createCopperSpear() {
		return () -> new CopperSpearItem(CCItemTiers.COPPER, new Item.Properties());
	}

	public static Supplier<Item> createCopperSpear(WeatherState state) {
		return () -> new WeatheringSpearItem(state, CCItemTiers.COPPER, new Item.Properties());
	}

	public static Supplier<Item> createCopperNautilusArmor(Holder<ArmorMaterial> material) {
		return () -> new CopperNautilusArmorItem(material, new Item.Properties().stacksTo(1));
	}

	public static Supplier<Item> createCopperNautilusArmor(Holder<ArmorMaterial> material, WeatherState state) {
		return () -> new WeatheringNautilusArmorItem(state, material, new Item.Properties().stacksTo(1));
	}

	@SubscribeEvent
	public static void addBlockEntityTypes(BlockEntityTypeAddBlocksEvent event) {
		event.modify(ModBlockEntities.SHELF.get(), CCBlocks.AZALEA_SHELF.get());
	}
}
