package dev.sodium360.fabric;

import dev.sodium360.common.Sodium360;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Sodium360Fabric implements ClientModInitializer {
    private static final Logger LOGGER = LoggerFactory.getLogger(Sodium360.MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info(Sodium360.startupMessage("Fabric"));
    }
}
