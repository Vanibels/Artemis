package io.vanibels.artemis.Core;

import io.vanibels.artemis.Models.Type;
import io.vanibels.artemis.Register.BiomeTypeRegister;
import org.bukkit.Location;
import org.bukkit.block.Biome;
import org.bukkit.entity.Player;

public class GetType {
    private final Player player;
    private static final BiomeTypeRegister typeRegister = new BiomeTypeRegister();

    public GetType(Player player){
        this.player = player;
    }
    public static Boolean VerifyBiome(String ConfigBiome,Player target){
        return getConfigBiomeType(ConfigBiome) == getPlayerBiomeType(target);
    }
    public static Type getPlayerBiomeType(Player target) {
        Location location = target.getLocation();
        Biome biome = location.getBlock().getBiome();
        if (typeRegister.CaveBiome.contains(biome)){
            return Type.CAVE;
        } else if (typeRegister.DesertBiome.contains(biome)) {
            return Type.DESERT;
        }else if (typeRegister.PlainsBiome.contains(biome)) {
            return Type.PLAINS;
        }else if (typeRegister.ForestBiome.contains(biome)) {
            return Type.FOREST;
        }else if (typeRegister.EndBiome.contains(biome)) {
            return Type.END;
        }else if (typeRegister.NetherBiome.contains(biome)) {
            return Type.NETHER;
        }else if (typeRegister.SnowBiome.contains(biome)) {
            return Type.SNOW;
        }else if (typeRegister.OceanBiome.contains(biome)) {
            return Type.OCEAN;
        }
        return Type.OTHER;
    }
    public Type getPlayerBiomeType() {
        Location location = player.getLocation();
        Biome biome = location.getBlock().getBiome();
        if (typeRegister.CaveBiome.contains(biome)){
            return Type.CAVE;
        } else if (typeRegister.DesertBiome.contains(biome)) {
            return Type.DESERT;
        }else if (typeRegister.PlainsBiome.contains(biome)) {
            return Type.PLAINS;
        }else if (typeRegister.ForestBiome.contains(biome)) {
            return Type.FOREST;
        }else if (typeRegister.EndBiome.contains(biome)) {
            return Type.END;
        }else if (typeRegister.NetherBiome.contains(biome)) {
            return Type.NETHER;
        }else if (typeRegister.SnowBiome.contains(biome)) {
            return Type.SNOW;
        }else if (typeRegister.OceanBiome.contains(biome)) {
            return Type.OCEAN;
        }
        return Type.OTHER;
    }
    public static Type getConfigBiomeType(String ConfigBiome) {
        return switch (ConfigBiome) {
            case "cave" -> Type.CAVE;
            case "nether" -> Type.NETHER;
            case "end" -> Type.END;
            case "desert" -> Type.DESERT;
            case "snow" -> Type.SNOW;
            case "forest" -> Type.FOREST;
            case "ocean" -> Type.OCEAN;
            case "plains" -> Type.PLAINS;
            case null, default -> Type.OTHER;
        };
    }
}
