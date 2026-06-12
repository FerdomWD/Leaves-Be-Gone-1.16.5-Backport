package fuzs.leavesbegone;

import fuzs.leavesbegone.config.ServerConfig;
import net.fabricmc.api.ModInitializer;
import net.minecraft.util.Identifier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LeavesBeGone implements ModInitializer {
    public static final String MOD_ID = "leavesbegone";
    public static final String MOD_NAME = "Leaves Be Gone";
    public static final Logger LOGGER = LogManager.getLogger(MOD_NAME);

    public static ServerConfig CONFIG;

    @Override
    public void onInitialize() {
        CONFIG = ServerConfig.load();
        LOGGER.info("Leaves Be Gone 1.16.5 Backport Initialized");
    }

    public static Identifier id(String path) {
        return new Identifier(MOD_ID, path);
    }
}
