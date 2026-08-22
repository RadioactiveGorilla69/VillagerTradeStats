package com.radioactivegorilla;

import com.radioactivegorilla.config.VillagerTradeStatsConfig;
import com.radioactivegorilla.config.YaclConfigIntegration;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class VillagerTradeStats implements ModInitializer {
	public static final String MOD_ID = "villagertradestats";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("VillagerTradeStats initialized.");
		if (FabricLoader.getInstance().isModLoaded("yet_another_config_lib_v3")) {
			YaclConfigIntegration.load();
		}
	}
}
