package com.teamabnormals.caverns_and_chasms.common.block.holdable;

import com.teamabnormals.caverns_and_chasms.common.block.entity.holdable.HoldPlateBlockEntity;
import com.teamabnormals.caverns_and_chasms.core.other.tags.CCBlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;

import javax.annotation.Nullable;

public class HoldPlateBlock extends PressurePlateBlock implements EntityBlock {

	public HoldPlateBlock(BlockSetType type, Properties properties) {
		super(type, properties);
	}

	@Nullable
	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new HoldPlateBlockEntity(pos, state);
	}

	@Override
	public void checkPressed(@Nullable Entity entity, Level level, BlockPos pos, BlockState state, int signalStrength) {
		super.checkPressed(entity, level, pos, state, signalStrength);
		if (!level.isClientSide && !state.getValue(POWERED) && level.getBlockState(pos).getValue(POWERED)) {
			level.scheduleTick(pos, this, 1);
		}
	}

	@Override
	protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
		super.tick(state, level, pos, random);
		BlockState currentState = level.getBlockState(pos);
		if (currentState.getValue(POWERED) && level.getBlockEntity(pos) instanceof HoldPlateBlockEntity blockEntity) {
			HoldPlateBlockEntity.tick(level, pos, currentState, blockEntity);
			level.scheduleTick(pos, this, 1);
		} else if (level.getBlockEntity(pos) instanceof HoldPlateBlockEntity blockEntity && blockEntity.resetSignal()) {
			this.updateNeighbours(level, pos);
		}
	}

	public static int getOutputSpeed(BlockState state) {
		if (state.is(CCBlockTags.HOLDS_FASTER_ON)) {
			return 10;
		} else if (state.is(CCBlockTags.HOLDS_SLOWER_ON)) {
			return 40;
		} else {
			return 20;
		}
	}

	@Override
	protected int getPressedTime() {
		return 0;
	}

	@Override
	public int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
		return state.getValue(POWERED) ? this.getSignalBasedOnTime(level, pos) : 0;
	}

	@Override
	public int getDirectSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
		return direction == Direction.UP && state.getValue(POWERED) ? this.getSignalBasedOnTime(level, pos) : 0;
	}

	public int getSignalBasedOnTime(BlockGetter level, BlockPos pos) {
		if (level.getBlockEntity(pos) instanceof HoldPlateBlockEntity blockEntity) {
			return blockEntity.getSignal();
		}
		return 0;
	}
}