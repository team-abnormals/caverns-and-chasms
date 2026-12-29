package com.teamabnormals.caverns_and_chasms.core.mixin.entity;

import com.teamabnormals.caverns_and_chasms.common.entity.monster.MovingPlayer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
public abstract class ServerPlayerMixin extends LivingEntity implements MovingPlayer {
	@Unique
	private Vec3 irregularity$lastPosition;

	@Unique
	private boolean irregularity$moving;

	protected ServerPlayerMixin(EntityType<? extends LivingEntity> entityType, Level level) {
		super(entityType, level);
	}

	@Inject(method = "tick", at = @At("HEAD"))
	private void tick(CallbackInfo ci) {
		Vec3 position = this.position();
		this.irregularity$moving = this.irregularity$lastPosition != null && !position.equals(this.irregularity$lastPosition);
		this.irregularity$lastPosition = position;
	}

	@Override
	public boolean isMoving() {
		return this.irregularity$moving;
	}
}