package com.epicquestz.epicsuite.commands;

import com.epicquestz.epicsuite.EpicSuite;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.CommandSender;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;
import org.incendo.cloud.paper.util.sender.Source;

import static net.kyori.adventure.text.minimessage.MiniMessage.miniMessage;

public record ApplyCommand(EpicSuite plugin) {

    private static final String APPLY_URL_PATH = "applyurl";

    @Command("apply|promote|promotion")
    @CommandDescription("Gives one the URL to the builder promotion application")
    public void onCommand(final Source source) {
        final CommandSender sender = source.source();
        sender.sendMessage(Component.empty());
        sender.sendMessage(miniMessage().deserialize("<yellow><bold>Learn how to apply for Builder:"));
        sender.sendMessage(Component.text(" ✹ ", NamedTextColor.DARK_GRAY)
            .append(Component.text(plugin.getConfig().getString(APPLY_URL_PATH, ""), NamedTextColor.AQUA)));
        sender.sendMessage(Component.empty());
    }

}
