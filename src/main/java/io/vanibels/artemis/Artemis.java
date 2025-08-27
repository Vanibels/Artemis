package io.vanibels.artemis;

import io.vanibels.artemis.Command.Reloaded;
import io.vanibels.artemis.Command.StructurePlacer;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Objects;
import java.util.logging.Logger;
import java.util.Set;
import org.bukkit.configuration.file.FileConfiguration;
import java.io.File;
import java.util.Arrays;
import java.util.List;

public final class Artemis extends JavaPlugin {
    public final Logger LOGGER = this.getLogger();
    private final List<String> VALID_TYPES = Arrays.asList(
            "nether", "desert", "end", "snow", "forest","ocean","plains","cave"
    );

    @Override
    public void onEnable() {
        LOGGER.info("Démarrage du système Artemis");
        LOGGER.info("Développé par Vanibels");
        this.saveDefaultConfig();
        FileConfiguration config = this.getConfig();
        Set<String> structureKeys = config.getKeys(false);
        File structuresDir = new File(this.getDataFolder(), "structures");
        if (!structuresDir.exists()) {
            structuresDir.mkdirs();
        }
        for (String key : structureKeys) {
            String fileName = config.getString(key + ".file");
            String structureType = config.getString(key + ".type");
            if (fileName == null || fileName.isEmpty()) {
                LOGGER.warning("La clé '" + key + "' n'a pas de nom de fichier spécifié dans le config.yml. Ignoré.");
                continue;
            }
            if (!VALID_TYPES.contains(structureType)) {
                LOGGER.warning("Le type '" + structureType + "' pour la clé '" + key + "' n'est pas valide. Types autorisés : " + VALID_TYPES.toString() + ". Ignoré.");
                continue;
            }
            String resourcePath = "structures" + File.separator + fileName;
            this.saveResource(resourcePath, false);
            LOGGER.info("Fichier '" + fileName + "' pour la structure '" + key + "' a été sauvegardé avec succès.");
        }
        LOGGER.info("Initialisation des commandes");
        Objects.requireNonNull(getCommand("fplace")).setExecutor(new StructurePlacer(this));
        Objects.requireNonNull(getCommand("freload")).setExecutor(new Reloaded(this));
        Objects.requireNonNull(getCommand("fplace")).setTabCompleter(new StructurePlacer(this));
    }

    @Override
    public void onDisable() {
        // Logique d'arrêt du plugin
    }
}