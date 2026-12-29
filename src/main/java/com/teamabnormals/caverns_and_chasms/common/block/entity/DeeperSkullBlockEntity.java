package com.teamabnormals.caverns_and_chasms.common.block.entity;

import com.teamabnormals.caverns_and_chasms.common.entity.monster.creeper.DeeperHat;
import com.teamabnormals.caverns_and_chasms.core.registry.CCBlockEntityTypes;
import com.teamabnormals.caverns_and_chasms.core.registry.CCRegistries;
import com.teamabnormals.caverns_and_chasms.core.registry.datapack.CCDeeperHats;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.SkullBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.Optional;

public class DeeperSkullBlockEntity extends SkullBlockEntity {
	private Holder<DeeperHat> hat;

	public DeeperSkullBlockEntity(BlockPos pos, BlockState state) {
		super(pos, state);
	}

	@Override
	public BlockEntityType<?> getType() {
		return CCBlockEntityTypes.DEEPER_HEAD.get();
	}

	@Override
	protected void saveAdditional(CompoundTag tag, Provider registries) {
		super.saveAdditional(tag, registries);
		this.getHat().unwrapKey().ifPresent(key -> tag.putString("hat", key.location().toString()));
	}

	@Override
	public void loadAdditional(CompoundTag tag, Provider registries) {
		super.loadAdditional(tag, registries);
		Optional.ofNullable(ResourceLocation.tryParse(tag.getString("hat")))
				.map(key -> ResourceKey.create(CCRegistries.DEEPER_HAT, key))
				.flatMap(key -> registries.lookupOrThrow(CCRegistries.DEEPER_HAT).get(key))
				.or(() -> registries.lookupOrThrow(CCRegistries.DEEPER_HAT).get(CCDeeperHats.NONE))
				.ifPresent(this::setHat);
	}

	@NonNull
	public Holder<DeeperHat> getHat() {
		return this.hat != null ? this.hat :this.level.registryAccess().lookupOrThrow(CCRegistries.DEEPER_HAT).getOrThrow(CCDeeperHats.NONE);
	}

	public void setHat(Holder<DeeperHat> hat) {
		this.hat = hat;
		this.markUpdated();
	}

	private void markUpdated() {
		this.setChanged();
		if (this.level != null) {
			this.level.sendBlockUpdated(this.getBlockPos(), this.getBlockState(), this.getBlockState(), 3);
		}
	}
}