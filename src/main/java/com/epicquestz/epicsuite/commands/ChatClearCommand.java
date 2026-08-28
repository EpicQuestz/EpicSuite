package com.epicquestz.epicsuite.commands;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;
import org.incendo.cloud.annotations.Permission;

public class ChatClearCommand {

    @Command("clearchat")
    @Permission("epicsuite.clearchat")
    @CommandDescription("Clears the server chat")
    public void onCommand(final CommandSender commandSender) {
        for (int i = 0; i < 100; i++) {
            Bukkit.broadcast(Component.empty());
        }
        Bukkit.broadcast(Component.text("The chat was cleared by ", NamedTextColor.LIGHT_PURPLE)
            .append(commandSender.name().decorate(TextDecoration.BOLD, TextDecoration.UNDERLINED)));
        Bukkit.broadcast(Component.empty());
        Bukkit.broadcast(Component.empty());
    }
}
