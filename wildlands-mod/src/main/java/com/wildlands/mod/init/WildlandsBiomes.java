package com.wildlands.mod.init;

import com.wildlands.mod.WildlandsMod;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.Biome;

public class WildlandsBiomes {

    // Bioma 1: Bosque Carmesí
    public static final RegistryKey<Biome> CRIMSON_FOREST_HIGHLANDS =
        RegistryKey.of(RegistryKeys.BIOME, Identifier.of(WildlandsMod.MOD_ID, "crimson_forest_highlands"));

    // Bioma 2: Llanura de Cristal
    public static final RegistryKey<Biome> CRYSTAL_PLAINS =
        RegistryKey.of(RegistryKeys.BIOME, Identifier.of(WildlandsMod.MOD_ID, "crystal_plains"));

    // Bioma 3: Pantano Espectral
    public static final RegistryKey<Biome> SPECTRAL_SWAMP =
        RegistryKey.of(RegistryKeys.BIOME, Identifier.of(WildlandsMod.MOD_ID, "spectral_swamp"));

    // Bioma 4: Desierto de Obsidiana
    public static final RegistryKey<Biome> OBSIDIAN_DESERT =
        RegistryKey.of(RegistryKeys.BIOME, Identifier.of(WildlandsMod.MOD_ID, "obsidian_desert"));

    // Bioma 5: Tundra Eterna
    public static final RegistryKey<Biome> ETERNAL_TUNDRA =
        RegistryKey.of(RegistryKeys.BIOME, Identifier.of(WildlandsMod.MOD_ID, "eternal_tundra"));

    public static void register() {
        WildlandsMod.LOGGER.info("Registrando biomas de Wildlands...");
        // Los biomas se definen en archivos JSON de worldgen
    }
}
