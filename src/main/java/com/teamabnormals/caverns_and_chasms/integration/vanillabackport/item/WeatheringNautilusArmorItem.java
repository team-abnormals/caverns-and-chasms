package com.teamabnormals.caverns_and_chasms.integration.vanillabackport.item;

import com.blackgear.vanillabackport.common.level.items.NautilusArmorItem;
import com.teamabnormals.caverns_and_chasms.common.item.copper.WeatheringCopperItem;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.level.block.WeatheringCopper.WeatherState;

public class WeatheringNautilusArmorItem extends NautilusArmorItem implements WeatheringCopperItem {
	private final WeatherState weatherState;

	public WeatheringNautilusArmorItem(WeatherState weatherState, Holder<ArmorMaterial> material, Properties properties) {
		super(material, properties);
		this.weatherState = weatherState;
	}

	@Override
	public WeatherState getAge() {
		return this.weatherState;
	}
}