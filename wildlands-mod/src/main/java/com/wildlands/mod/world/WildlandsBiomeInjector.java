package com.wildlands.mod.world;

import com.wildlands.mod.WildlandsMod;
import com.wildlands.mod.init.WildlandsBiomes;
import net.fabricmc.fabric.api.biome.v1.NetherBiomes;
import net.fabricmc.fabric.api.biome.v1.OverworldBiomes;
import net.fabricmc.fabric.api.biome.v1.OverworldClimate;
import net.minecraft.registry.RegistryKey;
import net.minecraft.world.biome.Biome;

public class WildlandsBiomeInjector {

    /**
     * Inyecta los biomas de Wildlands en la generación del mundo usando Fabric API.
     * Esto hace que los biomas aparezcan naturalmente en mundos nuevos.
     */
    public static void injectBiomes() {
        WildlandsMod.LOGGER.info("Inyectando biomas de Wildlands en el mundo...");

        // Bosque Carmesí - aparece en clima cálido/templado
        OverworldBiomes.addContinentalBiome(
            WildlandsBiomes.CRIMSON_FOREST_HIGHLANDS,
            OverworldClimate.WARM,
            2.0
        );

        // Llanuras de Cristal - clima frío
        OverworldBiomes.addContinentalBiome(
            WildlandsBiomes.CRYSTAL_PLAINS,
            OverworldClimate.COOL,
            1.5
        );

        // Pantano Espectral - clima templado/húmedo
        OverworldBiomes.addContinentalBiome(
            WildlandsBiomes.SPECTRAL_SWAMP,
            OverworldClimate.TEMPERATE,
            1.0
        );

        // Desierto de Obsidiana - clima árido
        OverworldBiomes.addContinentalBiome(
            WildlandsBiomes.OBSIDIAN_DESERT,
            OverworldClimate.DRY,
            2.0
        );

        // Tundra Eterna - clima muy frío
        OverworldBiomes.addContinentalBiome(
            WildlandsBiomes.ETERNAL_TUNDRA,
            OverworldClimate.SNOWY,
            2.0
        );
    }
}
