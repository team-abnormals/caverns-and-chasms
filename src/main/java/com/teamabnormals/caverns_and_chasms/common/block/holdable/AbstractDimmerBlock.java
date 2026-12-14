package com.teamabnormals.caverns_and_chasms.common.block.holdable;

import com.teamabnormals.caverns_and_chasms.common.block.entity.holdable.DimmerBlockEntity;
import com.teamabnormals.caverns_and_chasms.core.registry.CCBlockEntityTypes;
import com.teamabnormals.caverns_and_chasms.core.registry.CCSoundEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;

import javax.annotation.Nullable;

public abstract class AbstractDimmerBlock extends BaseEntityBlock implements SimpleWaterloggedBlock, HoldableBlock {
	public static final IntegerProperty POWER = BlockStateProperties.POWER;
	public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;

	public AbstractDimmerBlock(Properties properties) {
		super(properties);
	}

	@Nullable
	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new DimmerBlockEntity(pos, state);
	}

	@Nullable
	@Override
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> entityType) {
		return level.isClientSide() && state.getValue(POWER) > 0 ? createTickerHelper(entityType, CCBlockEntityTypes.DIMMER.get(), DimmerBlockEntity::tick) : null;
	}

	@Override
	public void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
		super.onPlace(state, level, pos, oldState, movedByPiston);
		if (!level.isClientSide && !oldState.is(state.getBlock())) {
			this.schedulePowerChange(level, pos, state);
		}
	}

	@Override
	public void neighborChanged(BlockState state, Level level, BlockPos pos, Block neighborBlock, BlockPos neighborPos, boolean movedByPiston) {
		super.neighborChanged(state, level, pos, neighborBlock, neighborPos, movedByPiston);
		if (!level.isClientSide) {
			this.schedulePowerChange(level, pos, state);
		}
	}

	@Override
	public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
		if (!(level.getBlockEntity(pos) instanceof DimmerBlockEntity dimmer)) {
			return;
		}

		int targetPower = this.getTargetPower(level, pos);
		int power = state.getValue(POWER);

		if (targetPower != power) {
			power += targetPower > power ? 1 : -1;
			level.setBlock(pos, state.setValue(POWER, power), 3);
			level.playSound(null, pos, CCSoundEvents.DIMMER_BUZZ.get(), SoundSource.BLOCKS, 0.75F + power / 15.0F * 0.5F, 0.8F);
		}

		dimmer.decrementHoldTime();
		this.schedulePowerChange(level, pos, level.getBlockState(pos));
	}

	private void schedulePowerChange(Level level, BlockPos pos, BlockState state) {
		if (level.getBlockTicks().hasScheduledTick(pos, this)) {
			return;
		}

		int power = state.getValue(POWER);
		int targetPower = this.getTargetPower(level, pos);
		if ((level.getBlockEntity(pos) instanceof DimmerBlockEntity dimmer && dimmer.isHeld()) || targetPower != power) {
			level.scheduleTick(pos, this, targetPower < power ? 2 : 1);
		}
	}

	private int getTargetPower(Level level, BlockPos pos) {
		return level.getBlockEntity(pos) instanceof DimmerBlockEntity dimmer && dimmer.isHeld() ? 15 : level.getBestNeighborSignal(pos);
	}

	@Override
	public RenderShape getRenderShape(BlockState state) {
		return RenderShape.MODEL;
	}

	@Override
	public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
		BlockEntity blockEntity = level.getBlockEntity(pos);
		if (blockEntity instanceof DimmerBlockEntity dimmerBlockEntity) {
			this.setHeld(level, dimmerBlockEntity);
			return InteractionResult.sidedSuccess(level.isClientSide);
		}
		return InteractionResult.PASS;
	}

	@Override
	public boolean shouldResetRightClickDelay() {
		return false;
	}

	@Override
	public boolean hasAnalogOutputSignal(BlockState state) {
		return true;
	}

	@Override
	public int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos) {
		return state.getValue(POWER);
	}
}