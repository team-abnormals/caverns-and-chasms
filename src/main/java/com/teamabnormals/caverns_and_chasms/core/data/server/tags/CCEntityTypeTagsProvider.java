package com.teamabnormals.caverns_and_chasms.core.data.server.tags;

import com.teamabnormals.blueprint.core.other.tags.BlueprintEntityTypeTags;
import com.teamabnormals.caverns_and_chasms.core.CavernsAndChasms;
import com.teamabnormals.caverns_and_chasms.core.other.CCConstants;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

import static com.teamabnormals.caverns_and_chasms.core.other.tags.CCEntityTypeTags.*;
import static com.teamabnormals.caverns_and_chasms.core.registry.CCEntityTypes.*;

public class CCEntityTypeTagsProvider extends EntityTypeTagsProvider {

	public CCEntityTypeTagsProvider(PackOutput output, CompletableFuture<Provider> provider, ExistingFileHelper helper) {
		super(output, provider, CavernsAndChasms.MOD_ID, helper);
	}

	@Override
	public void addTags(Provider provider) {
		this.tag(EntityTypeTags.FALL_DAMAGE_IMMUNE).add(COPPER_GOLEM.get(), GLARE.get(), RAT.get());
		this.tag(EntityTypeTags.ARROWS).add(LARGE_ARROW.get(), BLUNT_ARROW.get(), RICOCHET_ARROW.get());
		this.tag(EntityTypeTags.IMPACT_PROJECTILES).add(KUNAI.get());
		this.tag(EntityTypeTags.DISMOUNTS_UNDERWATER).add(SADDLED_GRAZER.get());
		this.tag(Tags.EntityTypes.MINECARTS).add(TMT_MINECART.get());
		this.tag(BlueprintEntityTypeTags.FISHES).add(CAVEFISH.get());

		this.tag(CREEPERS).add(EntityType.CREEPER, DEEPER.get(), EVENDEEPER.get());
		this.tag(SENSITIVE_TO_EFFICIENCY).add(DEEPER.get(), EVENDEEPER.get());
		this.tag(SPAWNS_FROM_CAVE_GROWTHS).add(EntityType.BAT, EntityType.SILVERFISH);
		this.tag(NOT_DEFLECTED_BY_TIN).add(EntityType.WITHER_SKULL);
		this.tag(SILVER_HURTS_EXTRA_TYPES).add(EntityType.WITHER);
		this.tag(RATS_CANNOT_ATTACK).addTag(CREEPERS).add(EntityType.GHAST, EntityType.ARMOR_STAND);
		this.tag(RATS_CANNOT_ATTACH_EXTRA_TYPES).add(EntityType.BAT, EntityType.PARROT, EntityType.VEX, EntityType.ARMOR_STAND);
		this.tag(MUDDY_PROJECTILES).addOptional(CCConstants.MUD_BALL);
		this.tag(UNAFFECTED_BY_VAMPIRISM).add(EntityType.ARMOR_STAND);
	}
}