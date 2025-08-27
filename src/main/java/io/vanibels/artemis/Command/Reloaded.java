package io.vanibels.artemis.Command;

import io.vanibels.artemis.Artemis;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class Reloaded implements CommandExecutor {
    private Artemis artemis;
    public Reloaded(Artemis artemis) {
        this.artemis = artemis;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String @NotNull [] strings) {
        artemis.reloadConfig();
        artemis.LOGGER.info("Configuration reload");
        commandSender.sendMessage("Good Reloaded");
        return false;
    }
}
