package com.megastructures;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MegaStructures implements ModInitializer {
    public static final String MOD_ID = "megastructures";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Mega Structures wurde initialisiert.");
    }
}

