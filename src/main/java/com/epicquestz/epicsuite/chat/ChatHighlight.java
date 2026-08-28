package com.epicquestz.epicsuite.chat;

import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextReplacementConfig;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Highlights the name of every online player that gets mentioned in chat.
 */
public class ChatHighlight implements Listener {

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onChat(final AsyncChatEvent event) {
        Component message = event.message();
        final String plain = PlainTextComponentSerializer.plainText().serialize(message).toLowerCase(Locale.ROOT);
        for (final Player player : Bukkit.getOnlinePlayers()) {
            if (plain.contains(player.getName().toLowerCase(Locale.ROOT))) {
                message = message.replaceText(highlight(player.getName()));
            }
        }
        event.message(message);
    }

    static TextReplacementConfig highlight(final String name) {
        // Matches the name case-insensitively, but not when it is glued to url or path characters (i.e. part of a link).
        final Pattern pattern = Pattern.compile(
            "(?<![\\w./@-])" + Pattern.quote(name) + "(?![\\w./@-])", Pattern.CASE_INSENSITIVE);
        return TextReplacementConfig.builder()
            .match(pattern)
            .replacement(Component.text(name, NamedTextColor.GOLD, TextDecoration.ITALIC))
            .build();
    }

}
