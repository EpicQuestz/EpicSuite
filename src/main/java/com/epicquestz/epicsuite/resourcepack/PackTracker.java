package com.epicquestz.epicsuite.resourcepack;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Remembers which resource pack each player has loaded, so pack updates are only pushed to the players using it.
 */
public class PackTracker implements Listener {

    private static final Map<UUID, String> ACTIVE_PACKS = new ConcurrentHashMap<>();

    public static void setActivePack(final UUID uuid, final String key) {
        ACTIVE_PACKS.put(uuid, key);
    }

    public static String getActivePack(final UUID uuid) {
        return ACTIVE_PACKS.get(uuid);
    }

    @EventHandler
    public void onQuit(final PlayerQuitEvent event) {
        ACTIVE_PACKS.remove(event.getPlayer().getUniqueId());
    }

}
