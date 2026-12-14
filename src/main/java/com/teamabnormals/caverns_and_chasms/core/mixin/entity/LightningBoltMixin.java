package com.teamabnormals.caverns_and_chasms.core.mixin.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.WeatheringCopper;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.DataMapHooks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LightningBolt.class)
public abstract class LightningBoltMixin {

	@Shadow
	private static void randomWalkCleaningCopper(Level level, BlockPos pos, BlockPos.MutableBlockPos mutablePos, int steps) {
		throw new AssertionError();
	}

	@Inject(method = "clearCopperOnLightningStrike", at = @At("HEAD"), cancellable = true)
	private static void clearCopperOnLightningStrike(Level level, BlockPos pos, CallbackInfo ci) {
		BlockState state = level.getBlockState(pos);
		boolean waxable = DataMapHooks.INVERSE_WAXABLES_DATAMAP.containsKey(state.getBlock());
		boolean weathering = state.getBlock() instanceof WeatheringCopper;
		if (weathering || waxable) {
			if (weathering) {
				level.setBlockAndUpdate(pos, WeatheringCopper.getFirst(state));
			}

			BlockPos.MutableBlockPos mutablePos = pos.mutable();
			int walks = level.random.nextInt(3) + 3;
			for (int i = 0; i < walks; i++) {
				int steps = level.random.nextInt(8) + 1;
				randomWalkCleaningCopper(level, pos, mutablePos, steps);
			}
		}
		ci.cancel();
	}
}
