package com.ascension;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Ascension implements ModInitializer {
    public static final String MOD_ID = "ascension";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Ascension initialised on Minecraft 26.3");
    }
}
