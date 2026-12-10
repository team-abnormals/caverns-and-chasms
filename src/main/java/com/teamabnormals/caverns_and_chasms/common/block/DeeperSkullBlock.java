package com.teamabnormals.caverns_and_chasms.common.block;

import com.teamabnormals.caverns_and_chasms.common.block.entity.DeeperSkullBlockEntity;
import com.teamabnormals.caverns_and_chasms.common.entity.monster.creeper.DeeperHat;
import com.teamabnormals.caverns_and_chasms.core.registry.CCRegistries;
import com.teamabnormals.caverns_and_chasms.core.registry.CCSoundEvents;
import com.teamabnormals.caverns_and_chasms.core.registry.datapack.CCDeeperHats;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SkullBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.common.ItemAbilities;

import java.util.List;

public class DeeperSkullBlock extends SkullBlock {

	public DeeperSkullBlock(Type type, Properties properties) {
		super(type, properties);
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new DeeperSkullBlockEntity(pos, state);
	}

	@Override
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
		return null;
	}

	@Override
	public ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult result) {
		return tryToAddHat(stack, level, pos, player, hand);
	}

	@Override
	public List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
		return addHatToDrops(super.getDrops(state, builder), state, builder);
	}

	public static ItemInteractionResult tryToAddHat(ItemStack itemstack, Level level, BlockPos pos, Player player, InteractionHand hand) {
		if (player.getAbilities().mayBuild && level.getBlockEntity(pos) instanceof DeeperSkullBlockEntity blockentity) {
			if (itemstack.canPerformAction(ItemAbilities.SHEARS_CARVE)) {
				Holder<DeeperHat> hat = blockentity.getHat();
				if (!hat.is(CCDeeperHats.NONE)) {
					if (!level.isClientSide) {
						level.playSound(null, pos, SoundEvents.SNOW_GOLEM_SHEAR, SoundSource.BLOCKS, 1.0F, 1.0F);
						blockentity.setHat(level.registryAccess().lookupOrThrow(CCRegistries.DEEPER_HAT).getOrThrow(CCDeeperHats.NONE));
						popResource(level, pos, new ItemStack(hat.value().block().value()));
						itemstack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
						level.gameEvent(player, GameEvent.SHEAR, pos);
						player.awardStat(Stats.ITEM_USED.get(Items.SHEARS));
					}
					return ItemInteractionResult.sidedSuccess(level.isClientSide);
				}
			} else {
				Holder<DeeperHat> hat = DeeperHat.getHatForItem(level.registryAccess(), itemstack);
				if (hat != null && DeeperHat.canApplyTo(hat, blockentity.getHat())) {
					if (!level.isClientSide) {
						level.playSound(null, pos, CCSoundEvents.CAVE_GROWTHS_PLACE.get(), SoundSource.BLOCKS, 1.0F, 1.0F);
						blockentity.setHat(hat);
					}
					if (!player.getAbilities().instabuild)
						itemstack.shrink(1);
					return ItemInteractionResult.sidedSuccess(level.isClientSide);
				}
			}
		}

		return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
	}

	public static List<ItemStack> addHatToDrops(List<ItemStack> drops, BlockState state, LootParams.Builder builder) {
		BlockEntity blockEntity = builder.getOptionalParameter(LootContextParams.BLOCK_ENTITY);
		if (blockEntity instanceof DeeperSkullBlockEntity deeperSkull) {
			Item item = deeperSkull.getHat().value().block().value().asItem();
			if (!deeperSkull.getHat().is(CCDeeperHats.NONE))
				drops.add(new ItemStack(item));
		}
		return drops;
	}
}