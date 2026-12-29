package com.teamabnormals.caverns_and_chasms.common.block.entity;

import com.teamabnormals.caverns_and_chasms.common.entity.monster.creeper.DeeperHat;
import com.teamabnormals.caverns_and_chasms.core.registry.CCBlockEntityTypes;
import com.teamabnormals.caverns_and_chasms.core.registry.CCRegistries;
import com.teamabnormals.caverns_and_chasms.core.registry.datapack.CCDeeperHats;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.HolderLookup.RegistryLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.SkullBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;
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
		tag.putString("hat", Optional.ofNullable(this.getHat()).flatMap(Holder::unwrapKey).orElse(CCDeeperHats.NONE).location().toString());
	}

	@Override
	public void loadAdditional(CompoundTag tag, Provider registries) {
		super.loadAdditional(tag, registries);
		RegistryLookup<DeeperHat> registry = registries.lookupOrThrow(CCRegistries.DEEPER_HAT);
		Optional.ofNullable(ResourceLocation.tryParse(tag.getString("hat")))
				.map(key -> ResourceKey.create(CCRegistries.DEEPER_HAT, key))
				.flatMap(registry::get)
				.or(() -> registry.get(CCDeeperHats.NONE))
				.ifPresent(this::setHat);
	}

	@Nullable
	public Holder<DeeperHat> getHat() {
		return this.hat != null ? this.hat : this.level != null ? this.level.registryAccess().lookupOrThrow(CCRegistries.DEEPER_HAT).getOrThrow(CCDeeperHats.NONE) : null;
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