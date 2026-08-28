package com.epicquestz.epicsuite.commands;

import com.epicquestz.epicsuite.Permissions;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;
import org.incendo.cloud.annotations.Permission;
import org.incendo.cloud.paper.util.sender.Source;

public class ChatClearCommand {

    @Command("clearchat")
    @Permission(Permissions.CLEAR_CHAT)
    @CommandDescription("Clears the server chat")
    public void onCommand(final Source source) {
        for (int i = 0; i < 100; i++) {
            Bukkit.broadcast(Component.empty());
        }
        Bukkit.broadcast(Component.text("The chat was cleared by ", NamedTextColor.LIGHT_PURPLE)
            .append(source.source().name().decorate(TextDecoration.BOLD, TextDecoration.UNDERLINED)));
        Bukkit.broadcast(Component.empty());
        Bukkit.broadcast(Component.empty());
    }

}
