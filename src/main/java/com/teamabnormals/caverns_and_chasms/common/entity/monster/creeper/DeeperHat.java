package com.teamabnormals.caverns_and_chasms.common.entity.monster.creeper;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.teamabnormals.caverns_and_chasms.core.registry.CCRegistries;
import com.teamabnormals.caverns_and_chasms.core.registry.datapack.CCDeeperHats;
import net.minecraft.core.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.RegistryFileCodec;
import net.minecraft.resources.RegistryFixedCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.util.random.Weight;
import net.minecraft.util.random.WeightedEntry;
import net.minecraft.util.random.WeightedRandomList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public record DeeperHat(DeeperHatAssetGroup assets, Holder<Block> block, Optional<Holder<SoundEvent>> placeSound, boolean spreadsBlockOnExplosion, DeeperHatSpawnConditions conditions) implements WeightedEntry, Predicate<ItemStack> {
	public static final Codec<DeeperHat> DIRECT_CODEC = RecordCodecBuilder.create(instance -> {
		return instance.group(
				DeeperHatAssetGroup.CODEC.fieldOf("assets").forGetter(entry -> entry.assets),
				RegistryFixedCodec.create(Registries.BLOCK).fieldOf("block").forGetter(entry -> entry.block),
				RegistryFixedCodec.create(Registries.SOUND_EVENT).optionalFieldOf("sound").forGetter(entry -> entry.placeSound),
				Codec.BOOL.fieldOf("spreads_block_on_explosion").forGetter(entry -> entry.spreadsBlockOnExplosion),
				DeeperHatSpawnConditions.CODEC.fieldOf("conditions").forGetter(entry -> entry.conditions)
		).apply(instance, DeeperHat::new);
	});

	public static final Codec<Holder<DeeperHat>> CODEC = RegistryFileCodec.create(CCRegistries.DEEPER_HAT, DIRECT_CODEC);
	public static final StreamCodec<RegistryFriendlyByteBuf, Holder<DeeperHat>> STREAM_CODEC = ByteBufCodecs.holderRegistry(CCRegistries.DEEPER_HAT);

	public static Holder<DeeperHat> getHatForItem(RegistryAccess registryAccess, ItemStack item) {
		Registry<DeeperHat> registry = registryAccess.registryOrThrow(CCRegistries.DEEPER_HAT);
		for (Holder<DeeperHat> holder : registry.holders().toList()) {
			if (holder.value().test(item)) {
				return holder;
			}
		}
		return null;
	}

	public static boolean canApplyTo(Holder<DeeperHat> newHat, Holder<DeeperHat> oldHat) {
		return newHat != null && !newHat.is(CCDeeperHats.NONE) && newHat != oldHat && oldHat.value().block().value().defaultBlockState().canBeReplaced();
	}

	@Override
	public boolean test(ItemStack stack) {
		return (Ingredient.of(this.block.value()).test(stack));
	}

	public static Holder<DeeperHat> getWeightedHat(Registry<DeeperHat> registry, List<Holder<DeeperHat>> hats, RandomSource random) {
		WeightedRandomList<DeeperHat> weightedHats = WeightedRandomList.create(hats.stream().map(Holder::value).toList());
		return registry.wrapAsHolder(weightedHats.getRandom(random).orElseThrow());
	}

	@Override
	public Weight getWeight() {
		return Weight.of(this.conditions.weight);
	}

	public record DeeperHatAssetGroup(ResourceLocation deeperTexture, ResourceLocation evendeeperTexture) {
		public static final Codec<DeeperHatAssetGroup> CODEC = RecordCodecBuilder.create(instance -> instance.group(
						ResourceLocation.CODEC.fieldOf("deeper").forGetter(entry -> entry.deeperTexture),
						ResourceLocation.CODEC.fieldOf("evendeeper").forGetter(entry -> entry.evendeeperTexture))
				.apply(instance, DeeperHatAssetGroup::new));
	}

	public record DeeperHatSpawnConditions(Optional<ResourceLocation> pool, Optional<HolderSet<Biome>> biomes, float chance, int yLevel, boolean structure, boolean important, int weight) {
		public static final Codec<DeeperHatSpawnConditions> CODEC = RecordCodecBuilder.create(instance -> instance.group(
				ResourceLocation.CODEC.optionalFieldOf("pool").forGetter(DeeperHatSpawnConditions::pool),
				RegistryCodecs.homogeneousList(Registries.BIOME).optionalFieldOf("biomes").forGetter(DeeperHatSpawnConditions::biomes),
				Codec.FLOAT.optionalFieldOf("chance", 1.0F).forGetter(DeeperHatSpawnConditions::chance),
				Codec.INT.optionalFieldOf("y_level", Integer.MAX_VALUE).forGetter(DeeperHatSpawnConditions::yLevel),
				Codec.BOOL.optionalFieldOf("structure", false).forGetter(DeeperHatSpawnConditions::structure),
				Codec.BOOL.optionalFieldOf("important", false).forGetter(DeeperHatSpawnConditions::important),
				Codec.intRange(1, Integer.MAX_VALUE).optionalFieldOf("weight", 1).forGetter(DeeperHatSpawnConditions::weight)
		).apply(instance, DeeperHatSpawnConditions::new));
	}
}