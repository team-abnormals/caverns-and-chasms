package com.teamabnormals.caverns_and_chasms.core.other;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.ModList;

public class CCConstants {
	public static final String BOATLOAD = "boatload";
	public static final String ENDERGETIC = "endergetic";
	public static final String FARMERS_DELIGHT = "farmersdelight";
	public static final String VANILLA_BACKPORT = "vanillabackport";
	public static final String WOODWORKS = "woodworks";

	public static final ResourceLocation BAMBOO_LADDER = ResourceLocation.fromNamespaceAndPath("woodworks", "bamboo_ladder");
	public static final ResourceLocation BAMBOO_BEEHIVE = ResourceLocation.fromNamespaceAndPath("woodworks", "bamboo_beehive");
	public static final ResourceLocation BAMBOO_BOOKSHELF = ResourceLocation.fromNamespaceAndPath("woodworks", "bamboo_bookshelf");
	public static final ResourceLocation BAMBOO_CLOSET = ResourceLocation.fromNamespaceAndPath("woodworks", "bamboo_closet");
	public static final ResourceLocation TRAPPED_BAMBOO_CLOSET = ResourceLocation.fromNamespaceAndPath("woodworks", "trapped_bamboo_closet");
	public static final ResourceLocation MUD_BALL = ResourceLocation.fromNamespaceAndPath("environmental", "mud_ball");

	public static final ResourceLocation EUMUS_BRICK = ResourceLocation.fromNamespaceAndPath(ENDERGETIC, "eumus_brick");

	public static boolean boatload() {
		return ModList.get().isLoaded(BOATLOAD);
	}

	public static boolean farmersDelight() {
		return ModList.get().isLoaded(FARMERS_DELIGHT);
	}
	public static boolean vanillaBackport() {
		return ModList.get().isLoaded(VANILLA_BACKPORT);
	}
}
