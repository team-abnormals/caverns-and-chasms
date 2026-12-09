package com.teamabnormals.caverns_and_chasms.integration.vanillabackport.item;

import com.teamabnormals.caverns_and_chasms.common.item.copper.WeatheringCopperItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.block.WeatheringCopper.WeatherState;

public class WeatheringSpearItem extends CopperSpearItem implements WeatheringCopperItem {
	private final WeatherState weatherState;

	public WeatheringSpearItem(WeatherState weatherState, Tier tier, Properties properties) {
		super(tier, properties);
		this.weatherState = weatherState;
	}

	@Override
	public WeatherState getAge() {
		return this.weatherState;
	}
}