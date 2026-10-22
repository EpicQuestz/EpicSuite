package com.epicquestz.epicsuite.chat;

import io.papermc.paper.event.player.AsyncChatDecorateEvent;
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

import java.util.regex.Pattern;

/**
 * Highlights the name of every online player that gets mentioned in chat. Decorating is the step Paper wants the
 * message changed in: it runs before the chat event, so plugins that format or forward chat pick the highlight up.
 */
public class ChatHighlight implements Listener {

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onDecorate(final AsyncChatDecorateEvent event) {
        Component message = event.result();
        final String plain = PlainTextComponentSerializer.plainText().serialize(message);
        for (final Player player : Bukkit.getOnlinePlayers()) {
            if (isMentioned(plain, player.getName())) {
                message = message.replaceText(highlight(player.getName()));
            }
        }
        event.result(message);
    }

    static boolean isMentioned(final String message, final String name) {
        return mentionPattern(name).matcher(message).find();
    }

    static TextReplacementConfig highlight(final String name) {
        return TextReplacementConfig.builder()
            .match(mentionPattern(name))
            // Keeps the spelling the player typed, so the message stays the one they signed.
            .replacement((match, builder) -> builder.content(match.group()).color(NamedTextColor.GOLD).decorate(TextDecoration.ITALIC))
            .build();
    }

    // Matches the name case-insensitively, but not when it is glued to url or path characters (i.e. part of a link).
    private static Pattern mentionPattern(final String name) {
        return Pattern.compile(
            "(?<![\\w./@-])" + Pattern.quote(name) + "(?![\\w./@-])", Pattern.CASE_INSENSITIVE);
    }

}
