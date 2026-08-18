package com.megastructures.client;

import net.fabricmc.api.ClientModInitializer;

public final class MegaStructuresClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // Client-spezifische Initialisierung bleibt bewusst von Worldgen-Code getrennt.
    }
}

