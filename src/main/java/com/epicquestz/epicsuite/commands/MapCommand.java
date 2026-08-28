package com.epicquestz.epicsuite.commands;

import com.epicquestz.epicsuite.EpicSuite;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.CommandSender;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;
import org.incendo.cloud.paper.util.sender.Source;

import static net.kyori.adventure.text.minimessage.MiniMessage.miniMessage;

public record MapCommand(EpicSuite plugin) {

    private static final String MAP_URL_PATH = "mapurl";

    @Command("map|livemap|dynmap")
    @CommandDescription("Sends you the url to the live map")
    public void onCommand(final Source source) {
        final CommandSender sender = source.source();
        sender.sendMessage(Component.empty());
        sender.sendMessage(miniMessage().deserialize("<yellow><bold>Explore our world on the live map:"));
        final String url = plugin.getConfig().getString(MAP_URL_PATH, "");
        sender.sendMessage(Component.text(" ✹ ", NamedTextColor.DARK_GRAY)
            .append(Component.text(url, NamedTextColor.AQUA).clickEvent(url.isBlank() ? null : ClickEvent.openUrl(url))));
        sender.sendMessage(Component.empty());
    }

}
