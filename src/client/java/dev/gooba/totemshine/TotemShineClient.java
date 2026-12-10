package dev.gooba.totemshine;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TotemShineClient implements ClientModInitializer {
    public static final String MOD_ID = "totemshine";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("Totem Shine loaded");
    }
}
