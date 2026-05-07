package com.wildlands.mod.init;

import com.wildlands.mod.WildlandsMod;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.advancement.Advancement;

public class WildlandsAdvancements {

    public static void register() {
        WildlandsMod.LOGGER.info("Registrando logros de Wildlands...");
        // Los advancements se definen en JSON bajo data/wildlands/advancements/
    }
}
