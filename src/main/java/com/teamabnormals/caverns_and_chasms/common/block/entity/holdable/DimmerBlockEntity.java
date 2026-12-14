package com.teamabnormals.caverns_and_chasms.common.block.entity.holdable;

import com.teamabnormals.caverns_and_chasms.common.block.holdable.AbstractDimmerBlock;
import com.teamabnormals.caverns_and_chasms.core.registry.CCBlockEntityTypes;
import com.teamabnormals.caverns_and_chasms.core.registry.CCSoundEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class DimmerBlockEntity extends AbstractHoldableBlockEntity {

	public DimmerBlockEntity(BlockPos pos, BlockState state) {
		super(CCBlockEntityTypes.DIMMER.get(), pos, state);
	}

	@Override
	public void setHeld() {
		this.holdTime = 5;
	}

	public boolean isHeld() {
		return this.holdTime > 0;
	}

	public void decrementHoldTime() {
		if (this.holdTime > 0) {
			--this.holdTime;
		}
	}

	public static void tick(Level level, BlockPos pos, BlockState state, DimmerBlockEntity blockEntity) {
		if (state.getValue(AbstractDimmerBlock.POWER) > 0 && level.getGameTime() % 2 == Math.floorMod(pos.hashCode(), 2) && level.getNearestPlayer(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, 16, entity -> true) != null) {
			level.playLocalSound(pos, CCSoundEvents.DIMMER_BUZZ.get(), SoundSource.BLOCKS, 0.2F, 0.2F, false);
		}
	}
}