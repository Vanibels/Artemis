package io.vanibels.artemis.Register;

import io.vanibels.artemis.Models.Register;
import org.bukkit.block.Biome;
import java.util.ArrayList;

public class BiomeTypeRegister implements Register {
    public ArrayList<Biome> NetherBiome = new ArrayList<>();
    public ArrayList<Biome> DesertBiome = new ArrayList<>();
    public ArrayList<Biome> EndBiome = new ArrayList<>();
    public ArrayList<Biome> SnowBiome = new ArrayList<>();
    public ArrayList<Biome> ForestBiome = new ArrayList<>();
    public ArrayList<Biome> OceanBiome = new ArrayList<>();
    public ArrayList<Biome> PlainsBiome = new ArrayList<>();
    public ArrayList<Biome> CaveBiome = new ArrayList<>();
    public ArrayList<Biome> OtherBiome = new ArrayList<>();

    public BiomeTypeRegister(){
        register();
    }

    @Override
    public void register() {
        // Nether Biomes
        NetherBiome.add(Biome.NETHER_WASTES);
        NetherBiome.add(Biome.SOUL_SAND_VALLEY);
        NetherBiome.add(Biome.CRIMSON_FOREST);
        NetherBiome.add(Biome.WARPED_FOREST);
        NetherBiome.add(Biome.BASALT_DELTAS);

        // Desert / Hot Biomes (includes Badlands and Savanna)
        DesertBiome.add(Biome.DESERT);
        DesertBiome.add(Biome.BADLANDS);
        DesertBiome.add(Biome.WOODED_BADLANDS);
        DesertBiome.add(Biome.ERODED_BADLANDS);
        DesertBiome.add(Biome.SAVANNA);
        DesertBiome.add(Biome.SAVANNA_PLATEAU);
        DesertBiome.add(Biome.WINDSWEPT_SAVANNA);

        // End Biomes
        EndBiome.add(Biome.THE_END);
        EndBiome.add(Biome.THE_VOID);
        EndBiome.add(Biome.SMALL_END_ISLANDS);
        EndBiome.add(Biome.END_MIDLANDS);
        EndBiome.add(Biome.END_HIGHLANDS);
        EndBiome.add(Biome.END_BARRENS);
        EndBiome.add(Biome.PALE_GARDEN); // Considered an End biome in some contexts

        // Snow / Cold Biomes
        SnowBiome.add(Biome.FROZEN_OCEAN);
        SnowBiome.add(Biome.FROZEN_RIVER);
        SnowBiome.add(Biome.SNOWY_PLAINS);
        SnowBiome.add(Biome.SNOWY_BEACH);
        SnowBiome.add(Biome.SNOWY_TAIGA);
        SnowBiome.add(Biome.ICE_SPIKES);
        SnowBiome.add(Biome.SNOWY_SLOPES);
        SnowBiome.add(Biome.GROVE);
        SnowBiome.add(Biome.FROZEN_PEAKS);
        SnowBiome.add(Biome.JAGGED_PEAKS);
        SnowBiome.add(Biome.STONY_PEAKS);
        SnowBiome.add(Biome.DEEP_FROZEN_OCEAN);

        // Forest Biomes
        ForestBiome.add(Biome.FOREST);
        ForestBiome.add(Biome.BIRCH_FOREST);
        ForestBiome.add(Biome.DARK_FOREST);
        ForestBiome.add(Biome.FLOWER_FOREST);
        ForestBiome.add(Biome.OLD_GROWTH_BIRCH_FOREST);
        ForestBiome.add(Biome.WINDSWEPT_FOREST);
        ForestBiome.add(Biome.CHERRY_GROVE);
        ForestBiome.add(Biome.TAIGA);
        ForestBiome.add(Biome.SNOWY_TAIGA); // Added in snow above, but can be added here too for multiple categories
        ForestBiome.add(Biome.OLD_GROWTH_PINE_TAIGA);
        ForestBiome.add(Biome.OLD_GROWTH_SPRUCE_TAIGA);
        ForestBiome.add(Biome.JUNGLE);
        ForestBiome.add(Biome.BAMBOO_JUNGLE);
        ForestBiome.add(Biome.SPARSE_JUNGLE);
        ForestBiome.add(Biome.MANGROVE_SWAMP);

        // Ocean / Water Biomes
        OceanBiome.add(Biome.OCEAN);
        OceanBiome.add(Biome.RIVER);
        OceanBiome.add(Biome.DEEP_OCEAN);
        OceanBiome.add(Biome.LUKEWARM_OCEAN);
        OceanBiome.add(Biome.WARM_OCEAN);
        OceanBiome.add(Biome.COLD_OCEAN);
        OceanBiome.add(Biome.DEEP_COLD_OCEAN);
        OceanBiome.add(Biome.DEEP_LUKEWARM_OCEAN);
        OceanBiome.add(Biome.SWAMP);

        // Plains Biomes
        PlainsBiome.add(Biome.PLAINS);
        PlainsBiome.add(Biome.SUNFLOWER_PLAINS);
        PlainsBiome.add(Biome.SNOWY_PLAINS); // Already in snow, but can be in both
        PlainsBiome.add(Biome.MEADOW);
        PlainsBiome.add(Biome.BEACH);
        PlainsBiome.add(Biome.SNOWY_BEACH); // Also in snow

        // Cave Biomes
        CaveBiome.add(Biome.DRIPSTONE_CAVES);
        CaveBiome.add(Biome.LUSH_CAVES);
        CaveBiome.add(Biome.DEEP_DARK);

        // Other Biomes (Categorize these as you see fit)
        OtherBiome.add(Biome.WINDSWEPT_HILLS);
        OtherBiome.add(Biome.STONY_SHORE);
        OtherBiome.add(Biome.MUSHROOM_FIELDS);
        OtherBiome.add(Biome.WINDSWEPT_GRAVELLY_HILLS);
    }
}