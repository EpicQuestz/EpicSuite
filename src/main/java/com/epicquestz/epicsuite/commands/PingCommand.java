package com.epicquestz.epicsuite.commands;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.incendo.cloud.annotations.Argument;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;
import org.incendo.cloud.paper.util.sender.PlayerSource;

public class PingCommand {

    @Command("ping [target]")
    @CommandDescription("Displays your or a players current server ping")
    public void onCommand(final PlayerSource source, @Argument("target") final Player target) {
        final Player player = source.source();
        final String subject = target != null ? target.getName() + "'s" : "Your";
        final int ping = target != null ? target.getPing() : player.getPing();
        player.sendMessage(Component.text(subject + " ping is " + ping + "ms", NamedTextColor.LIGHT_PURPLE));
    }

}
