package com.teamabnormals.caverns_and_chasms.core.mixin;

import com.teamabnormals.caverns_and_chasms.core.registry.CCItems;
import net.minecraft.world.level.ItemLike;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.HashSet;
import java.util.Set;

@Mixin(targets = CCMixinPlugin.SPEAR_RENDERER)
public class SpearRendererMixin {
	@Shadow
	@Final
	@Mutable
	private static Set<ItemLike> SPEARS;

	@Inject(method = "<clinit>", at = @At("TAIL"))
	private static void addCCSpears(CallbackInfo ci) {
		SPEARS = new HashSet<>(SPEARS);
		SPEARS.addAll(Set.of(
				CCItems.COPPER_SPEAR.get(),
				CCItems.EXPOSED_COPPER_SPEAR.get(),
				CCItems.WEATHERED_COPPER_SPEAR.get(),
				CCItems.OXIDIZED_COPPER_SPEAR.get(),
				CCItems.WAXED_COPPER_SPEAR.get(),
				CCItems.WAXED_EXPOSED_COPPER_SPEAR.get(),
				CCItems.WAXED_WEATHERED_COPPER_SPEAR.get(),
				CCItems.WAXED_OXIDIZED_COPPER_SPEAR.get(),
				CCItems.SILVER_SPEAR.get(),
				CCItems.NECROMIUM_SPEAR.get()
		));
	}
}