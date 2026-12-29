package com.teamabnormals.caverns_and_chasms.common.entity.monster.creeper;

import com.google.common.collect.Lists;
import com.teamabnormals.caverns_and_chasms.common.entity.monster.creeper.DeeperHat.DeeperHatSpawnConditions;
import com.teamabnormals.caverns_and_chasms.core.registry.CCDataSerializers;
import com.teamabnormals.caverns_and_chasms.core.registry.CCItems;
import com.teamabnormals.caverns_and_chasms.core.registry.CCRegistries;
import com.teamabnormals.caverns_and_chasms.core.registry.CCSoundEvents;
import com.teamabnormals.caverns_and_chasms.core.registry.datapack.CCDeeperHats;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.neoforge.common.IShearable;
import net.neoforged.neoforge.common.ItemAbilities;

import javax.annotation.Nullable;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Deeper extends CCCreeper implements Shearable, IShearable, VariantHolder<Holder<DeeperHat>> {
	private static final EntityDataAccessor<Holder<DeeperHat>> HAT = SynchedEntityData.defineId(Deeper.class, CCDataSerializers.DEEPER_HAT.get());

	public Deeper(EntityType<? extends Deeper> type, Level level) {
		super(type, level);
		this.explosionRadius = 4;
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		Registry<DeeperHat> registry = this.registryAccess().registryOrThrow(CCRegistries.DEEPER_HAT);
		builder.define(HAT, registry.getHolder(CCDeeperHats.NONE).or(registry::getAny).orElseThrow());
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 25.0D).add(Attributes.MOVEMENT_SPEED, 0.24D);
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource damageSourceIn) {
		return CCSoundEvents.DEEPER_HURT.get();
	}

	@Override
	protected SoundEvent getDeathSound() {
		return CCSoundEvents.DEEPER_DEATH.get();
	}

	@Override
	protected SoundEvent getPrimedSound() {
		return CCSoundEvents.DEEPER_PRIMED.get();
	}

	@Override
	protected Holder<SoundEvent> getExplosionSound() {
		return CCSoundEvents.DEEPER_EXPLODE;
	}

	@Override
	public void addAdditionalSaveData(CompoundTag tag) {
		super.addAdditionalSaveData(tag);
		this.getVariant().unwrapKey().ifPresent(variant -> tag.putString("hat", variant.location().toString()));
	}

	@Override
	public void readAdditionalSaveData(CompoundTag tag) {
		super.readAdditionalSaveData(tag);
		Optional.ofNullable(ResourceLocation.tryParse(tag.getString("hat")))
				.map(loc -> ResourceKey.create(CCRegistries.DEEPER_HAT, loc))
				.flatMap(key -> this.registryAccess().registryOrThrow(CCRegistries.DEEPER_HAT).getHolder(key))
				.ifPresent(this::setVariant);
	}

	public Holder<DeeperHat> getHat() {
		return this.getVariant();
	}

	public Block getHatBlock() {
		return this.getHat().value().block().value();
	}

	public void setHat(ResourceKey<DeeperHat> hat) {
		this.setVariant(this.registryAccess().lookupOrThrow(CCRegistries.DEEPER_HAT).getOrThrow(hat));
	}

	@Override
	protected InteractionResult mobInteract(Player player, InteractionHand hand) {
		ItemStack itemstack = player.getItemInHand(hand);
		Holder<DeeperHat> hat = DeeperHat.getHatForItem(this.level().registryAccess(), itemstack);

		if (DeeperHat.canApplyTo(hat, this.getHat())) {
			hat.value().placeSound().ifPresent(sound -> this.level().playSound(null, this, sound.value(), SoundSource.PLAYERS, 1.0F, 1.0F));
			if (!this.level().isClientSide)
				this.setVariant(hat);
			if (!player.getAbilities().instabuild)
				itemstack.shrink(1);
			return InteractionResult.sidedSuccess(this.level().isClientSide);
		}

		return super.mobInteract(player, hand);
	}

	@Override
	public void shear(SoundSource soundSource) {
		// TODO: Replace SoundEvent
		this.level().playSound(null, this, SoundEvents.SNOW_GOLEM_SHEAR, soundSource, 1.0F, 1.0F);
		if (!this.level().isClientSide()) {
			this.spawnAtLocation(new ItemStack(this.getHatBlock()), 1.7F);
			this.setHat(CCDeeperHats.NONE);
		}
	}

	@Override
	public List<ItemStack> onSheared(@Nullable Player player, ItemStack item, Level level, BlockPos pos) {
		level.playSound(null, this, SoundEvents.SNOW_GOLEM_SHEAR, player == null ? SoundSource.BLOCKS : SoundSource.PLAYERS, 1.0F, 1.0F);
		this.gameEvent(GameEvent.SHEAR, player);
		if (!level.isClientSide()) {
			ItemStack itemstack = new ItemStack(this.getHatBlock());
			this.setHat(CCDeeperHats.NONE);
			return Collections.singletonList(itemstack);
		}
		return Collections.emptyList();
	}

	@Override
	public boolean readyForShearing() {
		return this.isAlive() && this.getHat().is(CCDeeperHats.NONE);
	}

	@Override
	public boolean isShearable(@Nullable Player player, ItemStack stack, Level level, BlockPos pos) {
		return this.readyForShearing();
	}

	@Override
	public boolean hurt(DamageSource source, float amount) {
		if (!this.level().isClientSide() && source.getEntity() instanceof LivingEntity entity) {
			ItemStack stack = entity.getMainHandItem();
			if (stack.canPerformAction(ItemAbilities.PICKAXE_DIG)) {
				amount *= 2.5F;
			}
		}
		return super.hurt(source, amount);
	}

	@Override
	protected void dropCustomDeathLoot(ServerLevel level, DamageSource source, boolean recentlyHit) {
		super.dropCustomDeathLoot(level, source, recentlyHit);
		if (!this.getHat().is(CCDeeperHats.NONE) && random.nextBoolean()) {
			this.spawnAtLocation(this.getHatBlock());
		}
	}

	@Override
	public void setVariant(Holder<DeeperHat> hat) {
		this.entityData.set(HAT, hat);
	}

	@Override
	public Holder<DeeperHat> getVariant() {
		return this.entityData.get(HAT);
	}

	@Override
	public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, @Nullable SpawnGroupData groupData) {
		BlockPos blockpos = this.blockPosition();
		Holder<Biome> biome = level.getBiome(blockpos);
		boolean hasStructure = level.getLevel().structureManager().hasAnyStructureAt(blockpos);

		List<Holder<DeeperHat>> importantHats = Lists.newArrayList();
		List<Holder<DeeperHat>> possibleHats = Lists.newArrayList();
		List<Holder<DeeperHat>> poolHats = Lists.newArrayList();

		boolean defaultPoolChance = level.getRandom().nextFloat() < 0.05F + level.getMoonBrightness() * 0.05F;

		Registry<DeeperHat> registry = level.registryAccess().registryOrThrow(CCRegistries.DEEPER_HAT);
		for (Holder<DeeperHat> holder : registry.holders().toList().stream().sorted(Comparator.comparingDouble(holder -> holder.value().conditions().chance())).toList()) {
			if (holder.is(CCDeeperHats.NONE))
				continue;

			DeeperHatSpawnConditions conditions = holder.value().conditions();
			if (conditions.pool().isEmpty() && !defaultPoolChance)
				continue;

			boolean useBiomeCheck = conditions.biomes().isPresent();
			boolean biomeCheck = useBiomeCheck && conditions.biomes().get().contains(biome);
			boolean chanceCheck = level.getRandom().nextFloat() < conditions.chance();
			boolean useYCheck = conditions.yLevel() != Integer.MAX_VALUE;
			boolean yCheck = blockpos.getY() < conditions.yLevel();

			if (conditions.pool().isPresent()) {
				if (useBiomeCheck && biomeCheck && (!useYCheck || yCheck) && chanceCheck && (!conditions.structure() || hasStructure))
					poolHats.add(holder);
			} else {
				if (conditions.important() && (!useYCheck || yCheck) && chanceCheck && (!useBiomeCheck || biomeCheck) && (!conditions.structure() || hasStructure)) {
					importantHats.add(holder);
				} else if (((!useBiomeCheck || biomeCheck) || (useYCheck && yCheck)) && chanceCheck && (!conditions.structure() || hasStructure)) {
					possibleHats.add(holder);
				}
			}
		}

		if (!poolHats.isEmpty()) {
			ResourceLocation pool = poolHats.getFirst().value().conditions().pool().orElseThrow();
			List<Holder<DeeperHat>> matchingPool = poolHats.stream().filter(holder -> holder.value().conditions().pool().orElseThrow().equals(pool)).toList();
			this.setVariant(DeeperHat.getWeightedHat(registry, matchingPool, level.getRandom()));
		} else if (!importantHats.isEmpty()) {
			this.setVariant(importantHats.getFirst());
		} else if (!possibleHats.isEmpty()) {
			this.setVariant(DeeperHat.getWeightedHat(registry, possibleHats, level.getRandom()));
		}

		return super.finalizeSpawn(level, difficulty, spawnType, groupData);
	}

	@Override
	protected ItemStack getSkull() {
		return new ItemStack(CCItems.DEEPER_HEAD.get());
	}

	@Override
	public boolean canDropMobsSkull() {
		return this.isPowered() && (this.droppedSkulls < 1 || this.getRandom().nextBoolean());
	}
}