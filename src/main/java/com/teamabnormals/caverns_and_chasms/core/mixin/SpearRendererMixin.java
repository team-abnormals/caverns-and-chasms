package com.teamabnormals.caverns_and_chasms.core.mixin;

import com.blackgear.vanillabackport.client.level.renderer.item.SpearRenderer;
import com.teamabnormals.caverns_and_chasms.core.registry.CCItems;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Pseudo
@Mixin(SpearRenderer.class)
public class SpearRendererMixin {
	@Shadow
	@Final
	@Mutable
	public static Set<ItemLike> SPEARS;

	@Shadow
	@Final
	@Mutable
	private static Map<ItemLike, ModelResourceLocation> SPEAR_MODELS;

	@Inject(method = "<clinit>", at = @At("TAIL"))
	private static void addCCSpears(CallbackInfo ci) {
		Set<ItemLike> spears = Set.of(CCItems.COPPER_SPEAR.get(), CCItems.EXPOSED_COPPER_SPEAR.get(), CCItems.WEATHERED_COPPER_SPEAR.get(), CCItems.OXIDIZED_COPPER_SPEAR.get(), CCItems.WAXED_COPPER_SPEAR.get(), CCItems.WAXED_EXPOSED_COPPER_SPEAR.get(), CCItems.WAXED_WEATHERED_COPPER_SPEAR.get(), CCItems.WAXED_OXIDIZED_COPPER_SPEAR.get(), CCItems.SILVER_SPEAR.get(), CCItems.NECROMIUM_SPEAR.get());

		SPEARS = new HashSet<>(SPEARS);
		SPEARS.addAll(spears);
		SPEAR_MODELS = new HashMap<>(SPEAR_MODELS);

		for (ItemLike spear : spears) {
			Item item = spear.asItem();
			SPEAR_MODELS.put(item, new ModelResourceLocation(BuiltInRegistries.ITEM.getKey(item).withSuffix("_in_hand"), "inventory"));
		}
	}
}