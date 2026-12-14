package com.teamabnormals.caverns_and_chasms.common.block.entity.holdable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public interface HoldableBlockEntity {
	void setHeld();

	BlockPos getBlockPos();

	BlockState getBlockState();

	default BlockPos getScheduledTickPos(Level level) {
		return this.getBlockPos();
	}

	default void setHeld(Level level) {
		this.setHeld();
		if (!level.isClientSide) {
			BlockPos pos = this.getScheduledTickPos(level);
			BlockState state = level.getBlockState(pos);
			if (!level.getBlockTicks().hasScheduledTick(pos, state.getBlock())) {
				level.scheduleTick(pos, state.getBlock(), 1);
			}
		}
	}
}