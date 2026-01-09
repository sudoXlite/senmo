package uz.sunmo;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * SUNMO Mod
 * Minecraft Java 1.20.1
 * Fabric Loader
 *
 * Entry point of the mod.
 */
public final class SunmoMod implements ModInitializer {

    public static final String MOD_ID = "sunmo";
    public static final String MOD_NAME = "SUNMO";

    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);

    @Override
    public void onInitialize() {

        // === MOD START LOG ===
        LOGGER.info("=================================");
        LOGGER.info(" {} is awakening...", MOD_NAME);
        LOGGER.info(" Version: 1.0.0");
        LOGGER.info(" Fabric Environment detected");
        LOGGER.info("=================================");

        /*
         * Keyingi bosqichlarda shu yerda:
         *  - Entity register
         *  - Events
         *  - AI systems
         *  - World trackers
         * chaqiriladi
         */

        LOGGER.info("{} initialized successfully.", MOD_NAME);
    }
}