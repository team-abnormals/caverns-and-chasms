package com.teamabnormals.caverns_and_chasms.core.data.server.tags;

import com.teamabnormals.caverns_and_chasms.core.CavernsAndChasms;
import com.teamabnormals.caverns_and_chasms.core.other.CCConstants;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biomes;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

import static com.teamabnormals.caverns_and_chasms.core.other.tags.CCBiomeTags.*;


public class CCBiomeTagsProvider extends BiomeTagsProvider {

	public CCBiomeTagsProvider(PackOutput output, CompletableFuture<Provider> provider, ExistingFileHelper helper) {
		super(output, provider, CavernsAndChasms.MOD_ID, helper);
	}

	@Override
	@SuppressWarnings("unchecked")
	public void addTags(Provider provider) {
		this.tag(HAS_SPINEL_ORE).add(Biomes.LUSH_CAVES);
		this.tag(HAS_SILVER_ORE).addTag(Tags.Biomes.IS_COLD_OVERWORLD).add(Biomes.OLD_GROWTH_SPRUCE_TAIGA, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.WINDSWEPT_FOREST);
		this.tag(HAS_GOLD_ORE).addTag(BiomeTags.IS_OVERWORLD).remove(HAS_SILVER_ORE);
		this.tag(HAS_EXTRA_SILVER_ORE).add(Biomes.ICE_SPIKES);
		this.tag(HAS_SOUL_SILVER_ORE).add(Biomes.SOUL_SAND_VALLEY);
		this.tag(HAS_ROCKY_DIRT).addTag(BiomeTags.IS_OVERWORLD);
		this.tag(HAS_FRAGILE_STONE).addTag(BiomeTags.IS_OVERWORLD);
		this.tag(HAS_RHYOLITE).addTag(BiomeTags.IS_OVERWORLD);
		this.tag(HAS_SCHIST).addTag(BiomeTags.IS_OVERWORLD);
		this.tag(HAS_LURID_CAVE_GROWTHS).addTag(Tags.Biomes.IS_COLD).remove(Tags.Biomes.IS_SNOWY, BiomeTags.IS_OCEAN);
		this.tag(HAS_WISPY_CAVE_GROWTHS).addTag(Tags.Biomes.IS_SNOWY).addTag(BiomeTags.IS_OCEAN);
		this.tag(HAS_ZESTY_CAVE_GROWTHS).addTag(Tags.Biomes.IS_HOT).remove(Tags.Biomes.IS_DESERT).remove(BiomeTags.IS_OCEAN);
		this.tag(HAS_GRAINY_CAVE_GROWTHS).addTag(Tags.Biomes.IS_DESERT).remove(BiomeTags.IS_OCEAN);

		this.tag(HAS_FORGE).addTag(BiomeTags.IS_OVERWORLD);
		this.tag(HAS_VAULT).addTag(BiomeTags.IS_OVERWORLD);
		this.tag(HAS_TIN_MONOLITH).addTag(BiomeTags.IS_OVERWORLD);
		this.tag(HAS_MINESHAFT_LUSH).add(Biomes.LUSH_CAVES);
		this.tag(HAS_MINESHAFT_ICE).addOptional(CCConstants.ICE_CAVES);
		this.tag(BiomeTags.HAS_MINESHAFT).remove(HAS_MINESHAFT_LUSH, HAS_MINESHAFT_ICE);

		this.tag(HAS_DEEPER).addTag(BiomeTags.IS_OVERWORLD).remove(Tags.Biomes.NO_DEFAULT_MONSTERS);
		this.tag(HAS_PEEPER).addTag(BiomeTags.IS_OVERWORLD).remove(Tags.Biomes.NO_DEFAULT_MONSTERS);
		this.tag(HAS_MIME).addTag(BiomeTags.IS_OVERWORLD).remove(Tags.Biomes.NO_DEFAULT_MONSTERS);
		this.tag(HAS_GRAZER).addTag(BiomeTags.IS_OVERWORLD).remove(Tags.Biomes.NO_DEFAULT_MONSTERS);
		this.tag(HAS_RAT).addTag(BiomeTags.IS_OVERWORLD).remove(Biomes.DEEP_DARK);
		this.tag(HAS_CAVEFISH).addTag(BiomeTags.IS_OVERWORLD).remove(Biomes.DEEP_DARK);
		this.tag(HAS_GLARE).add(Biomes.LUSH_CAVES);
		this.tag(HAS_LOST_GOAT).addTag(Tags.Biomes.IS_MOUNTAIN_PEAK).addTag(BiomeTags.IS_HILL).add(Biomes.SNOWY_SLOPES, Biomes.MEADOW, Biomes.GROVE);

		this.tag(HAS_ICE_DEEPER_HATS).addOptional(CCConstants.ICE_CAVES);
	}
}