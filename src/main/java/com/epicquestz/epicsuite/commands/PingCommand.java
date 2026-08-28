package com.epicquestz.epicsuite.commands;

import org.bukkit.entity.Player;
import org.incendo.cloud.annotations.Argument;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;

public class PingCommand {

    @Command("ping [target]")
    @CommandDescription("Displays your or a players current server ping")
    public void onCommand(final Player player, @Argument("target") final Player target) {
        final String message = target != null ? "§d" + target.getName() + "'s ping is " + target.getPing() + "ms" : "§dYour ping is " + player.getPing() + "ms";
        player.sendMessage(message);
    }

}
