package dev.sodium360.neoforge;

import dev.sodium360.common.Sodium360;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(value = Sodium360.MOD_ID, dist = Dist.CLIENT)
public final class Sodium360NeoForge {
    private static final Logger LOGGER = LoggerFactory.getLogger(Sodium360.MOD_ID);

    public Sodium360NeoForge() {
        LOGGER.info(Sodium360.startupMessage("NeoForge"));
    }
}
