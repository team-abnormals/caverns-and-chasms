package com.teamabnormals.caverns_and_chasms.common.block.holdable;

import com.teamabnormals.caverns_and_chasms.common.block.entity.holdable.HoldButtonBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;

import javax.annotation.Nullable;

public class HoldButtonBlock extends AbstractHoldableButtonBlock implements EntityBlock, HoldableBlock {

	public HoldButtonBlock(BlockSetType type, Properties properties) {
		super(type, 20, properties);
	}

	@Nullable
	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new HoldButtonBlockEntity(pos, state);
	}

	@Override
	public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
		if (state.getValue(POWERED) && level.getBlockEntity(pos) instanceof HoldButtonBlockEntity blockEntity) {
			HoldButtonBlockEntity.tick(level, pos, state, blockEntity);
			if (level.getBlockState(pos).getValue(POWERED)) {
				level.scheduleTick(pos, this, 1);
			}
		}
	}

	@Override
	public int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
		return state.getValue(POWERED) ? this.getSignalBasedOnTime(level, pos) : 0;
	}

	@Override
	public int getDirectSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
		return state.getValue(POWERED) && getConnectedDirection(state) == direction ? this.getSignalBasedOnTime(level, pos) : 0;
	}

	public int getSignalBasedOnTime(BlockGetter level, BlockPos pos) {
		if (level.getBlockEntity(pos) instanceof HoldButtonBlockEntity blockEntity) {
			return blockEntity.getSignal();
		}
		return 0;
	}
}