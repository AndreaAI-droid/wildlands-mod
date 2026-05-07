package com.wildlands.mod.init;

import com.wildlands.mod.WildlandsMod;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.structure.Structure;

public class WildlandsStructures {

    // Estructura 1: Ruinas del Antiguo Reino
    public static final RegistryKey<Structure> ANCIENT_KINGDOM_RUINS =
        RegistryKey.of(RegistryKeys.STRUCTURE, Identifier.of(WildlandsMod.MOD_ID, "ancient_kingdom_ruins"));

    // Estructura 2: Torre del Hechicero Oscuro
    public static final RegistryKey<Structure> DARK_SORCERER_TOWER =
        RegistryKey.of(RegistryKeys.STRUCTURE, Identifier.of(WildlandsMod.MOD_ID, "dark_sorcerer_tower"));

    // Estructura 3: Templo Cristalino
    public static final RegistryKey<Structure> CRYSTAL_TEMPLE =
        RegistryKey.of(RegistryKeys.STRUCTURE, Identifier.of(WildlandsMod.MOD_ID, "crystal_temple"));

    // Estructura 4: Aldea Espectral
    public static final RegistryKey<Structure> SPECTRAL_VILLAGE =
        RegistryKey.of(RegistryKeys.STRUCTURE, Identifier.of(WildlandsMod.MOD_ID, "spectral_village"));

    public static void register() {
        WildlandsMod.LOGGER.info("Registrando estructuras de Wildlands...");
    }
}
