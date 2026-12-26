package dev.sodium360.forge;

import dev.sodium360.common.Sodium360;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(Sodium360.MOD_ID)
public final class Sodium360Forge {
    private static final Logger LOGGER = LoggerFactory.getLogger(Sodium360.MOD_ID);

    public Sodium360Forge(FMLJavaModLoadingContext context) {
        LOGGER.info(Sodium360.startupMessage("Forge"));
    }
}
