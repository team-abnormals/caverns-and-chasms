package com.teamabnormals.caverns_and_chasms.core.registry.datapack;

import com.teamabnormals.caverns_and_chasms.common.entity.monster.creeper.DeeperHat;
import com.teamabnormals.caverns_and_chasms.common.entity.monster.creeper.DeeperHat.DeeperHatAssetGroup;
import com.teamabnormals.caverns_and_chasms.common.entity.monster.creeper.DeeperHat.DeeperHatSpawnConditions;
import com.teamabnormals.caverns_and_chasms.core.CavernsAndChasms;
import com.teamabnormals.caverns_and_chasms.core.other.tags.CCBiomeTags;
import com.teamabnormals.caverns_and_chasms.core.registry.CCBlocks;
import com.teamabnormals.caverns_and_chasms.core.registry.CCRegistries;
import com.teamabnormals.caverns_and_chasms.core.registry.CCSoundEvents;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Optional;

public class CCDeeperHats {
	public static final ResourceKey<DeeperHat> NONE = create("none");
	public static final ResourceKey<DeeperHat> MOSCHATEL = create("moschatel");
	public static final ResourceKey<DeeperHat> STANDARD = create("standard");
	public static final ResourceKey<DeeperHat> LURID = create("lurid");
	public static final ResourceKey<DeeperHat> WISPY = create("wispy");
	public static final ResourceKey<DeeperHat> WEIRD = create("weird");
	public static final ResourceKey<DeeperHat> GRAINY = create("grainy");
	public static final ResourceKey<DeeperHat> ZESTY = create("zesty");
	public static final ResourceKey<DeeperHat> SNOW = create("snow");
	public static final ResourceKey<DeeperHat> ICE_CRYSTAL = create("ice_crystal");
	public static final ResourceKey<DeeperHat> ICICLE = create("icicle");

	public static void bootstrap(BootstrapContext<DeeperHat> context) {
		register(context, NONE, Blocks.AIR.builtInRegistryHolder(), Optional.empty(), false, createConditions(1.0F, Integer.MAX_VALUE, false, false));
		register(context, MOSCHATEL, CCBlocks.MOSCHATEL, CCSoundEvents.MOSCHATEL_PLACE, true, createConditions(0.1F, Integer.MAX_VALUE, false, true));
		register(context, STANDARD, CCBlocks.CAVE_GROWTHS, CCSoundEvents.CAVE_GROWTHS_PLACE, true, createConditions(0.7F, Integer.MAX_VALUE, false, true));
		register(context, WEIRD, CCBlocks.WEIRD_CAVE_GROWTHS, CCSoundEvents.CAVE_GROWTHS_PLACE, true, createConditions(1.0F, Integer.MAX_VALUE, true, false));
		register(context, LURID, CCBlocks.LURID_CAVE_GROWTHS, CCSoundEvents.CAVE_GROWTHS_PLACE, true, createConditions(context, CCBiomeTags.HAS_LURID_CAVE_GROWTHS, 1.0F, Integer.MAX_VALUE, false, false));
		register(context, WISPY, CCBlocks.WISPY_CAVE_GROWTHS, CCSoundEvents.CAVE_GROWTHS_PLACE, true, createConditions(context, CCBiomeTags.HAS_WISPY_CAVE_GROWTHS, 1.0F, Integer.MAX_VALUE, false, false));
		register(context, GRAINY, CCBlocks.GRAINY_CAVE_GROWTHS, CCSoundEvents.CAVE_GROWTHS_PLACE, true, createConditions(context, CCBiomeTags.HAS_GRAINY_CAVE_GROWTHS, 1.0F, 0, false, false));
		register(context, ZESTY, CCBlocks.ZESTY_CAVE_GROWTHS, CCSoundEvents.CAVE_GROWTHS_PLACE, true, createConditions(context, CCBiomeTags.HAS_ZESTY_CAVE_GROWTHS, 1.0F, Integer.MAX_VALUE, false, false));

		// ResourceLocation iceCavesPool = CavernsAndChasms.location("ice_caves");
		// register(context, SNOW, Blocks.SNOW, true, createConditions(context, CCBiomeTags.HAS_ICE_DEEPER_HATS, iceCavesPool, 1.0F, Integer.MAX_VALUE, false, false, 5));
		// register(context, ICE_CRYSTAL, Blocks.ICE, false, createConditions(context, CCBiomeTags.HAS_ICE_DEEPER_HATS, iceCavesPool, 1.0F, Integer.MAX_VALUE, false, false, 3));
		// register(context, ICICLE, Blocks.PACKED_ICE, false, createConditions(context, CCBiomeTags.HAS_ICE_DEEPER_HATS, iceCavesPool, 1.0F, Integer.MAX_VALUE, false, false, 2));
	}

	public static void register(BootstrapContext<DeeperHat> context, ResourceKey<DeeperHat> key, Holder<Block> block, Optional<Holder<SoundEvent>> sound, boolean spreadBlockOnExplosion, DeeperHatSpawnConditions conditions) {
		context.register(key, new DeeperHat(createAssetGroup(key), block, sound, spreadBlockOnExplosion, conditions));
	}

	public static void register(BootstrapContext<DeeperHat> context, ResourceKey<DeeperHat> key, Holder<Block> block, Holder<SoundEvent> sound, boolean spreadBlockOnExplosion, DeeperHatSpawnConditions conditions) {
		register(context, key, block, Optional.of(sound), spreadBlockOnExplosion, conditions);
	}

	public static DeeperHatSpawnConditions createConditions(float chance, int yLevel, boolean useStructureCheck, boolean important) {
		return new DeeperHatSpawnConditions(Optional.empty(), Optional.empty(), chance, yLevel, useStructureCheck, important, 1);
	}

	public static DeeperHatSpawnConditions createConditions(BootstrapContext<DeeperHat> context, TagKey<Biome> biomes, float chance, int yLevel, boolean useStructureCheck, boolean important) {
		return new DeeperHatSpawnConditions(Optional.empty(), Optional.of(context.lookup(Registries.BIOME).getOrThrow(biomes)), chance, yLevel, useStructureCheck, important, 1);
	}

	public static DeeperHatSpawnConditions createConditions(BootstrapContext<DeeperHat> context, TagKey<Biome> biomes, ResourceLocation pool, float chance, int yLevel, boolean useStructureCheck, boolean important, int weight) {
		return new DeeperHatSpawnConditions(Optional.of(pool), Optional.of(context.lookup(Registries.BIOME).getOrThrow(biomes)), chance, yLevel, useStructureCheck, important, weight);
	}

	public static DeeperHatAssetGroup createAssetGroup(ResourceKey<DeeperHat> key) {
		ResourceLocation deeperTexture = key.location().withPrefix("entity/deeper/hat/");
		ResourceLocation evendeeperTexture = key.location().withPrefix("entity/evendeeper/hat/");
		return new DeeperHatAssetGroup(deeperTexture, evendeeperTexture);
	}

	public static ResourceKey<DeeperHat> create(String name) {
		return ResourceKey.create(CCRegistries.DEEPER_HAT, CavernsAndChasms.location(name));
	}
}
