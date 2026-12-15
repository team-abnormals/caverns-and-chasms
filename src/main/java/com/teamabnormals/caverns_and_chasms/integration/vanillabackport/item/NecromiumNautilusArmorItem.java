package com.teamabnormals.caverns_and_chasms.integration.vanillabackport.item;

import com.blackgear.vanillabackport.common.level.items.NautilusArmorItem;
import com.teamabnormals.caverns_and_chasms.core.registry.CCAttributes;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;

public class NecromiumNautilusArmorItem extends NautilusArmorItem {

	public NecromiumNautilusArmorItem(Holder<ArmorMaterial> armorMaterial, Properties builder) {
		super(armorMaterial, builder);
	}

	@Override
	public ItemAttributeModifiers getDefaultAttributeModifiers(ItemStack stack) {
		ItemAttributeModifiers modifiers = super.getDefaultAttributeModifiers(stack);
		EquipmentSlotGroup slot = EquipmentSlotGroup.bySlot(type.getSlot());
		ResourceLocation name = ResourceLocation.withDefaultNamespace("armor." + type.getName());
		modifiers = modifiers.withModifierAdded(CCAttributes.SLOWNESS_RETRIBUTION, new AttributeModifier(name, 4.0F, Operation.ADD_VALUE), slot);
		return modifiers;
	}
}