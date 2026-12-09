package com.teamabnormals.caverns_and_chasms.core.other;

import com.teamabnormals.boatload.core.Boatload;
import com.teamabnormals.boatload.core.registry.BoatloadItems;
import com.teamabnormals.caverns_and_chasms.core.CavernsAndChasms;
import com.teamabnormals.caverns_and_chasms.core.registry.CCBlocks;
import com.teamabnormals.caverns_and_chasms.core.registry.CCItems;
import net.minecraft.network.chat.Style;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.fml.common.asm.enumextension.EnumProxy;

import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class CCEnums {
	public static final EnumProxy<MobCategory> UNDERGROUND_AMBIENT = new EnumProxy<>(MobCategory.class, CavernsAndChasms.MOD_ID + ":underground_ambient", 16, true, false, 128);
	public static final EnumProxy<MobCategory> UNDERGROUND_WATER_AMBIENT = new EnumProxy<>(MobCategory.class, CavernsAndChasms.MOD_ID + ":underground_water_ambient", 20, true, false, 128);
	public static final EnumProxy<MobCategory> LOST_GOAT = new EnumProxy<>(MobCategory.class, CavernsAndChasms.MOD_ID + ":lost_goat", 1, false, false, 128);

	public static final EnumProxy<Rarity> FANCY = new EnumProxy<>(Rarity.class, -1, CavernsAndChasms.MOD_ID + ":fancy", (UnaryOperator<Style>) style -> style.withColor(0x2BFF75));
	
	public static final EnumProxy<Boat.Type> AZALEA_BOAT_TYPE = new EnumProxy<>(Boat.Type.class,
			(Supplier<Block>) () -> CCBlocks.AZALEA_PLANKS.get(),
			CavernsAndChasms.MOD_ID + ":azalea",
			(Supplier<Item>) () -> CCItems.AZALEA_BOAT.get(),
			(Supplier<Item>) () -> CCItems.AZALEA_CHEST_BOAT.get(),
			(Supplier<Item>) () -> Items.STICK, false);
}