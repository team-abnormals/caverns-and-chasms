package com.teamabnormals.caverns_and_chasms.core.registry;

import com.teamabnormals.caverns_and_chasms.common.entity.animal.rat.RatVariant;
import com.teamabnormals.caverns_and_chasms.common.entity.monster.creeper.DeeperHat;
import com.teamabnormals.caverns_and_chasms.core.CavernsAndChasms;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.registries.DataPackRegistryEvent;

public final class CCRegistries {
	public static final ResourceKey<Registry<DeeperHat>> DEEPER_HAT = key("deeper_hat");
	public static final ResourceKey<Registry<RatVariant>> RAT_VARIANT = key("rat_variant");

	public static void registerRegistries(DataPackRegistryEvent.NewRegistry event) {
		event.dataPackRegistry(RAT_VARIANT, RatVariant.DIRECT_CODEC, RatVariant.DIRECT_CODEC);
		event.dataPackRegistry(DEEPER_HAT, DeeperHat.DIRECT_CODEC, DeeperHat.DIRECT_CODEC);
	}

	private static <T> ResourceKey<Registry<T>> key(String name) {
		return ResourceKey.createRegistryKey(CavernsAndChasms.location(name));
	}
}