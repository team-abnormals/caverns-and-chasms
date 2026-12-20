package com.teamabnormals.caverns_and_chasms.core;

import com.teamabnormals.blueprint.core.annotations.ConfigKey;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.common.ModConfigSpec.BooleanValue;
import net.neoforged.neoforge.common.ModConfigSpec.DoubleValue;
import net.neoforged.neoforge.common.ModConfigSpec.IntValue;
import org.apache.commons.lang3.tuple.Pair;

public class CCConfig {

	public static class Common {
		public final BooleanValue creeperExplosionNerf;
		public final DoubleValue creeperExplosionNerfFactor;

		public final IntValue deeperMaxSpawnHeight;
		public final IntValue evendeeperMaxSpawnHeight;
		public final IntValue grazerMaxSpawnHeight;
		public final IntValue peeperMaxSpawnHeight;

		public final DoubleValue ratPackSpawnChance;
		public final IntValue ratMaxSpawnHeight;
		public final IntValue minimumRatPackSize;
		public final IntValue maximumRatPackSize;

		public final BooleanValue fragileStoneDropsOres;
		public boolean fragileStoneDropsOresEnabled;

		public final BooleanValue chainmailArmorIncreasesDamage;
		public final BooleanValue goldenArmorIncreasesSpeed;

		public final BooleanValue placeableItems;

		public final BooleanValue betterRailPlacement;
		public final IntValue betterRailPlacementRange;

		public final BooleanValue preventReplacingTrims;
		public final BooleanValue zirconiaUniversalRepairing;

		@ConfigKey("trial_chambers_repalette")
		public final BooleanValue trialChambersRepalette;
		@ConfigKey("trial_tokens")
		public final BooleanValue trialTokens;

		public Common(ModConfigSpec.Builder builder) {
			builder.push("mobs");
			builder.push("creeper");
			creeperExplosionNerf = builder.comment("Creeper explosions have a weaker power").define("Creeper explosion nerf", true);
			creeperExplosionNerfFactor = builder.comment("How much weaker Creeper explosions are").defineInRange("Creeper explosion nerf factor", 0.5D, 0, Double.MAX_VALUE);
			builder.pop();
			builder.push("deeper");
			deeperMaxSpawnHeight = builder.defineInRange("Deeper max spawn height", 60, -64, 320);
			builder.pop();
			builder.push("evendeeper");
			evendeeperMaxSpawnHeight = builder.defineInRange("Evendeeper max spawn height", -4, -64, 320);
			builder.pop();
			builder.push("grazer");
			grazerMaxSpawnHeight = builder.defineInRange("Grazer max spawn height", -4, -64, 320);
			builder.pop();
			builder.push("peeper");
			peeperMaxSpawnHeight = builder.defineInRange("Peeper max spawn height", -4, -64, 320);
			builder.pop();
			builder.push("rat");
			ratMaxSpawnHeight = builder.defineInRange("Rat max spawn height", 320, -64, 320);
			ratPackSpawnChance = builder.comment("The chance a pack of Rats has to spawn with a regular Rat spawn").defineInRange("Rat pack spawn chance", 0.2D, 0, Double.MAX_VALUE);
			minimumRatPackSize = builder.defineInRange("Minimum rat pack size", 6, 0, Integer.MAX_VALUE);
			maximumRatPackSize = builder.defineInRange("Maximum rat pack size", 10, 0, Integer.MAX_VALUE);
			builder.pop();
			builder.pop();

			builder.push("blocks");
			builder.push("fragile_stone");
			fragileStoneDropsOres = builder.comment("If ores next to or within Fragile Stone and Deepslate fall when the neighbor blocks crumble").define("Fragile stone collapses ores", true);
			builder.pop();
			builder.pop();

			builder.push("items");
			placeableItems = builder.comment("If items like Ingots, Bricks, Coal, and Charcoal can be placed", "Individual items can be disabled through the #caverns_and_chasms:placeable_items item tag").define("Placeable items", true);
			builder.push("zirconia");
			zirconiaUniversalRepairing = builder.comment("If Zirconia can be used as a universal repair material").define("Zirconia universal repairing", true);
			builder.pop();
			builder.pop();

			builder.push("tweaks");
			chainmailArmorIncreasesDamage = builder.comment("Chainmail armor increases the user's attack damage").define("Chainmail armor increases damage", true);
			goldenArmorIncreasesSpeed = builder.comment("Golden armor increases the user's movement speed").define("Golden armor increases speed", true);
			builder.push("rails");
			betterRailPlacement = builder.comment("Rails can be placed in the direction you're looking at by clicking on another rail, similar to scaffolding").define("Better rail placement", true);
			betterRailPlacementRange = builder.comment("The range in blocks that better rail placement can reach").defineInRange("Placement range", 7, 0, Integer.MAX_VALUE);
			builder.pop();
			builder.push("trims");
			preventReplacingTrims = builder
					.comment("Prevents replacing/applying a Trim Template & Material over a previously trimmed item")
					.comment("This is to prevent the player from wasting materials that could be returned at a Dismantling Table")
					.define("Prevent replacing trims", false);
			builder.pop();
			builder.push("trial_chambers");
			this.trialChambersRepalette = builder.comment("If Copper Blocks are replaced with Schist Pillars in Trial Chambers", "This prevents Trial Chambers from giving access to insane amounts of Copper Ingots and gives them a more gloomy vibe").define("Trial Chambers repalette", true);
			this.trialTokens = builder.comment("If Trial Tokens should be given instead of miscellaneous loot from Trial Spawners").define("Trial Tokens", true);
			builder.pop();
			builder.pop();
		}

		public void load() {
			this.fragileStoneDropsOresEnabled = this.fragileStoneDropsOres.get();
		}
	}

	public static class Client {
		public final DoubleValue cowlArmorDeformation;
		public final DoubleValue cowlHelmetDeformation;

		public final BooleanValue compassesDisplayPosition;
		public final BooleanValue depthGaugesDisplayPosition;
		public final BooleanValue barometersDisplayWeather;

		public final BooleanValue clocksDisplayTime;
		public final BooleanValue clocksDisplayDay;
		public final BooleanValue clocksUse24hrTime;

		public Client(ModConfigSpec.Builder builder) {
			builder.push("items");
			builder.push("cowl");
			cowlArmorDeformation = builder.comment("The scale for how much a chestplate under a cowl is shrunk by to avoid clipping with the armor").defineInRange("Cowl armor deformation", 0.99D, 0.0D, 2.0D);
			cowlHelmetDeformation = builder.comment("The scale for how much the cowl is grown by to avoid clipping with the outer skin layers").defineInRange("Cowl helmet deformation", 1.05D, 0.0D, 2.0D);
			builder.pop();
			builder.push("compass");
			compassesDisplayPosition = builder.comment("Compasses display X and Z coordinates in the item description").define("Compasses display position", true);
			builder.pop();
			builder.push("clock");
			clocksDisplayTime = builder.comment("Clocks display the time of day in the item description").define("Clocks display time", true);
			clocksDisplayDay = builder.comment("Clocks display the what day it is in the item description").define("Clocks display day", true);
			clocksUse24hrTime = builder.comment("Clocks use 24-hour time if displaying the time").define("Clocks use 24-hour time", false);
			builder.pop();
			builder.push("depth_gauge");
			depthGaugesDisplayPosition = builder.comment("Depth Gauges display Y coordinates in the item description").define("Depth Gauges display position", true);
			builder.pop();
			builder.push("barometer");
			barometersDisplayWeather = builder.comment("Barometers display the weather in the item description").define("Barometers display weather", true);
			builder.pop();
			builder.pop();
		}
	}

	public static final ModConfigSpec COMMON_SPEC;
	public static final Common COMMON;

	public static final ModConfigSpec CLIENT_SPEC;
	public static final Client CLIENT;

	static {
		Pair<Common, ModConfigSpec> commonSpecPair = new ModConfigSpec.Builder().configure(Common::new);
		COMMON_SPEC = commonSpecPair.getRight();
		COMMON = commonSpecPair.getLeft();

		Pair<Client, ModConfigSpec> clientSpecPair = new ModConfigSpec.Builder().configure(Client::new);
		CLIENT_SPEC = clientSpecPair.getRight();
		CLIENT = clientSpecPair.getLeft();
	}
}