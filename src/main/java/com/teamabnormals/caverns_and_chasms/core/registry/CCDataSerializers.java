package com.teamabnormals.caverns_and_chasms.core.registry;

import com.teamabnormals.caverns_and_chasms.common.entity.animal.rat.RatVariant;
import com.teamabnormals.caverns_and_chasms.common.entity.monster.creeper.DeeperHat;
import com.teamabnormals.caverns_and_chasms.core.CavernsAndChasms;
import net.minecraft.core.Holder;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class CCDataSerializers {
	public static final DeferredRegister<EntityDataSerializer<?>> DATA_SERIALIZERS = DeferredRegister.create(NeoForgeRegistries.ENTITY_DATA_SERIALIZERS, CavernsAndChasms.MOD_ID);

	public static final DeferredHolder<EntityDataSerializer<?>, EntityDataSerializer<Holder<RatVariant>>> RAT_VARIANT = DATA_SERIALIZERS.register("rat_variant", () -> EntityDataSerializer.forValueType(RatVariant.STREAM_CODEC));
	public static final DeferredHolder<EntityDataSerializer<?>, EntityDataSerializer<Holder<DeeperHat>>> DEEPER_HAT = DATA_SERIALIZERS.register("deeper_hat", () -> EntityDataSerializer.forValueType(DeeperHat.STREAM_CODEC));
}
