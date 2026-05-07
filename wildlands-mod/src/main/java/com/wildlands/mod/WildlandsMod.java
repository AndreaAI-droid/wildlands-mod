package com.wildlands.mod;

import com.wildlands.mod.init.WildlandsAdvancements;
import com.wildlands.mod.init.WildlandsBiomes;
import com.wildlands.mod.init.WildlandsStructures;
import com.wildlands.mod.world.WildlandsBiomeInjector;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WildlandsMod implements ModInitializer {

    public static final String MOD_ID = "wildlands";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Wildlands Mod cargando...");

        WildlandsBiomes.register();
        WildlandsStructures.register();
        WildlandsAdvancements.register();
        WildlandsBiomeInjector.injectBiomes();

        LOGGER.info("Wildlands Mod cargado! 5 biomas, 4 estructuras, 10 logros.");
    }
}
