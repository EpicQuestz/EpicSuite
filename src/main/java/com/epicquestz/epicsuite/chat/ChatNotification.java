package com.epicquestz.epicsuite.chat;

import com.epicquestz.epicsuite.storage.StorageFile;
import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.sound.Sound;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

/**
 * Plays a sound for subscribed players whenever their name is mentioned in chat.
 */
public record ChatNotification(StorageFile storage) implements Listener {

    private static final Sound PING = Sound.sound(org.bukkit.Sound.ENTITY_PLAYER_LEVELUP, Sound.Source.PLAYER, 1f, 1f);

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onChat(final AsyncChatEvent event) {
        final String message = PlainTextComponentSerializer.plainText().serialize(event.message());
        for (final Player player : Bukkit.getOnlinePlayers()) {
            if (player.equals(event.getPlayer())) continue;
            // Uses the same matching as the highlight, so a player is never pinged without seeing their name light up.
            if (storage.isSubscriber(player.getUniqueId()) && ChatHighlight.isMentioned(message, player.getName())) {
                player.playSound(PING);
            }
        }
    }

    @EventHandler
    public void onJoin(final PlayerJoinEvent event) {
        if (!event.getPlayer().hasPlayedBefore()) {
            storage.addSubscriber(event.getPlayer().getUniqueId());
        }
    }

}
