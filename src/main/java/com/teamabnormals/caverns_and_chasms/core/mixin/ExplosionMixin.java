package com.teamabnormals.caverns_and_chasms.core.mixin;

import com.teamabnormals.caverns_and_chasms.common.block.CaveGrowthsBlock;
import com.teamabnormals.caverns_and_chasms.common.entity.monster.creeper.Deeper;
import com.teamabnormals.caverns_and_chasms.core.registry.datapack.CCDeeperHats;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import javax.annotation.Nullable;

@Mixin(Explosion.class)
public abstract class ExplosionMixin {
	@Final
	@Shadow
	private RandomSource random;

	@Final
	@Shadow
	private Level level;

	@Final
	@Shadow
	private double x;

	@Final
	@Shadow
	private double y;

	@Final
	@Shadow
	private double z;

	@Final
	@Shadow
	private ObjectArrayList<BlockPos> toBlow;

	@Shadow
	@Nullable
	public abstract Entity getDirectSourceEntity();

	@Inject(method = "finalizeExplosion", at = @At("TAIL"))
	public void finalizeExplosion(boolean p_46076_, CallbackInfo ci) {
		if (this.getDirectSourceEntity() instanceof Deeper deeper && !deeper.getHat().is(CCDeeperHats.NONE) && deeper.getHat().value().spreadsBlockOnExplosion()) {
			Block block = deeper.getHatBlock();
			BlockState blockstate = block.defaultBlockState();
			for (BlockPos blockpos : this.toBlow) {
				if (this.random.nextInt(10) == 0 && this.level.getBlockState(blockpos).isAir()) {
					blockstate = block instanceof CaveGrowthsBlock ? blockstate.setValue(CaveGrowthsBlock.FACING, Direction.getNearest(this.x - blockpos.getX() - 0.5D, this.y - blockpos.getY() - 0.5D, this.z - blockpos.getZ() - 0.5D)) : blockstate;
					if (blockstate.canSurvive(this.level, blockpos))
						this.level.setBlockAndUpdate(blockpos, blockstate);
				}
			}
		}
	}
}