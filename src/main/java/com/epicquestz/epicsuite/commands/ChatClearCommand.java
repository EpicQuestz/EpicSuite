package com.epicquestz.epicsuite.commands;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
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
        Bukkit.broadcast(LegacyComponentSerializer.legacyAmpersand().deserialize("§dThe chat was cleared by §l§n" + commandSender.getName()));
        Bukkit.broadcast(Component.empty());
        Bukkit.broadcast(Component.empty());
    }
}
