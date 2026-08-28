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

public record VoteCommand(EpicSuite plugin) {

    private static final String VOTE_LINKS_PATH = "votelinks";

    @Command("vote")
    @CommandDescription("Sends you the urls for the voting sites")
    public void onCommand(final Source source) {
        final CommandSender sender = source.source();
        sender.sendMessage(Component.empty());
        sender.sendMessage(miniMessage().deserialize("<yellow><bold>Vote for EpicQuestz at:"));
        plugin.getConfig().getStringList(VOTE_LINKS_PATH).forEach(link -> sender.sendMessage(
            Component.text(" ✹ ", NamedTextColor.DARK_GRAY)
                .append(Component.text(link, NamedTextColor.AQUA).clickEvent(link.isBlank() ? null : ClickEvent.openUrl(link)))));
        sender.sendMessage(Component.empty());
    }

}
