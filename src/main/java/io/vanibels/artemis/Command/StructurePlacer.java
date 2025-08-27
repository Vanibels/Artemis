package io.vanibels.artemis.Command;

import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardFormat;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardFormats;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardReader;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.session.ClipboardHolder;
import io.vanibels.artemis.Artemis;
import io.vanibels.artemis.Core.GetType;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class StructurePlacer implements CommandExecutor, TabCompleter {

    private final Artemis core;
    public StructurePlacer(Artemis artemis) {
        this.core = artemis;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command cmd, @NotNull String label, @NotNull String @NotNull [] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Seul un joueur peut utiliser cette commande.");
            return false;
        }

        if (args.length < 1) {
            sender.sendMessage("Usage: /" + label + " <structureID>");
            return false;
        }
        String structureID = args[0];
        File schematicsFolder = new File(core.getDataFolder(), "structures");

        FileConfiguration config = core.getConfig();

        String structureType = config.getString(structureID + ".type");
        String fileName = config.getString(structureID + ".file");

        if (structureType == null || fileName == null) {
            sender.sendMessage("La structure '" + structureID + "' n'existe pas ou est mal configurée.");
            return true;
        }
        Location playerLocation = player.getLocation();
        // The VerifyBiome method should be fixed to accept a Location, not a Player
        if (!GetType.VerifyBiome(structureType, player)) {
            sender.sendMessage("La structure '" + structureID + "' nécessite le type de biome '" + structureType + "'.");
            return true;
        }

        File schematicFile = new File(schematicsFolder, fileName);
        if (!schematicFile.exists()) {
            sender.sendMessage("Le fichier de structure '" + fileName + "' n'a pas été trouvé.");
            return true;
        }

        Clipboard clipboard;
        ClipboardFormat format = ClipboardFormats.findByFile(schematicFile);

        if (format == null) {
            sender.sendMessage("Erreur: Format de fichier .schem non pris en charge.");
            return true;
        }

        // Correct try-with-resources and exception handling
        try (ClipboardReader reader = format.getReader(new FileInputStream(schematicFile))) {
            clipboard = reader.read();
        } catch (IOException e) {
            // Handle specific IOException for file operations
            e.printStackTrace();
            sender.sendMessage("Erreur: Impossible de lire le fichier de la structure.");
            return true;
        }

        BlockVector3 pasteLocation = BlockVector3.at(playerLocation.getBlockX(), playerLocation.getBlockY(), playerLocation.getBlockZ());

        // Use try-with-resources for EditSession to ensure it's closed properly
        try (EditSession editSession = WorldEdit.getInstance().newEditSession(BukkitAdapter.adapt(player.getWorld()))) {

            ClipboardHolder clipboardHolder = new ClipboardHolder(clipboard);
            Operation operation = new ClipboardHolder(clipboard)
                    .createPaste(editSession)
                    .ignoreAirBlocks(false)
                    .copyEntities(true)
                    .to(pasteLocation)
                    .build();
            Operations.complete(operation);
            sender.sendMessage("La structure '" + structureID + "' a été placée avec succès !");

        } catch (WorldEditException e) {
            e.printStackTrace();
            sender.sendMessage("Erreur WorldEdit lors du placement de la structure.");
            return true;
        }

        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command cmd, @NotNull String label, @NotNull String @NotNull [] args) {
        if (args.length == 1) {
            FileConfiguration config = core.getConfig();
            Set<String> structureKeys = config.getKeys(false);
            List<String> completions = new ArrayList<>();
            for (String key : structureKeys) {
                if (key.startsWith(args[0])) {
                    completions.add(key);
                }
            }
            return completions;
        }
        return List.of();
    }
}