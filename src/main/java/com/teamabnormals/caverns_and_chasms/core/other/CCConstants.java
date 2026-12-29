package com.teamabnormals.caverns_and_chasms.core.other;

import com.teamabnormals.blueprint.core.util.CompatUtil;
import net.minecraft.resources.ResourceLocation;

public class CCConstants {
	public static final String ENDERGETIC = "endergetic";

	public static final ResourceLocation MUD_BALL = ResourceLocation.fromNamespaceAndPath("environmental", "mud_ball");

	public static final ResourceLocation RESIN_BRICK = ResourceLocation.withDefaultNamespace("resin_brick");
	public static final ResourceLocation EUMUS_BRICK = ResourceLocation.fromNamespaceAndPath(ENDERGETIC, "eumus_brick");

	public static final ResourceLocation ICE_CAVES = ResourceLocation.withDefaultNamespace("ice_caves");

	public static final ResourceLocation STONE_SPEAR = ResourceLocation.withDefaultNamespace("stone_spear");
	public static final ResourceLocation GOLDEN_SPEAR = ResourceLocation.withDefaultNamespace("golden_spear");
	public static final ResourceLocation NETHERITE_SPEAR = ResourceLocation.withDefaultNamespace("netherite_spear");
	public static final ResourceLocation IRON_NAUTILUS_ARMOR = ResourceLocation.withDefaultNamespace("iron_nautilus_armor");
	public static final ResourceLocation GOLDEN_NAUTILUS_ARMOR = ResourceLocation.withDefaultNamespace("golden_nautilus_armor");
	public static final ResourceLocation NETHERITE_NAUTILUS_ARMOR = ResourceLocation.withDefaultNamespace("netherite_nautilus_armor");

	public static final ResourceLocation FLINT_KNIFE = ResourceLocation.fromNamespaceAndPath(CompatUtil.FARMERS_DELIGHT, "flint_knife");
	public static final ResourceLocation GOLDEN_KNIFE = ResourceLocation.fromNamespaceAndPath(CompatUtil.FARMERS_DELIGHT, "golden_knife");
	public static final ResourceLocation NETHERITE_KNIFE = ResourceLocation.fromNamespaceAndPath(CompatUtil.FARMERS_DELIGHT, "netherite_knife");
}
