package com.epicquestz.epicsuite.tablist;

import com.epicquestz.epicsuite.EpicSuite;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.scoreboard.Team;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/**
 * Marks players that have not touched their keyboard in a while as AFK in the tab list.
 */
public final class AfkTracker implements Runnable, Listener {

    private static final String TIMEOUT_PATH = "afk.timeout";
    private static final Component SUFFIX = Component.text(" AFK", NamedTextColor.GRAY);

    private final EpicSuite plugin;
    private final Set<UUID> afk = new HashSet<>();

    public AfkTracker(final EpicSuite plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {
        // Read straight from the live configuration so /epicsuite reload takes effect without rescheduling the task.
        final long timeout = plugin.getConfig().getLong(TIMEOUT_PATH);
        for (final Player player : Bukkit.getOnlinePlayers()) {
            final boolean idle = timeout > 0 && player.getIdleDuration().toMinutes() >= timeout;
            if (idle == afk.contains(player.getUniqueId())) continue;

            // The client ignores the team colour as soon as a list name is set, so it has to be part of the name.
            player.playerListName(idle ? Component.text(player.getName(), teamColor(player)).append(SUFFIX) : null);
            if (idle) {
                afk.add(player.getUniqueId());
            } else {
                afk.remove(player.getUniqueId());
            }
        }
    }

    /** Drops all AFK marks, so a reload does not leave them stuck on the tab list. */
    public void clear() {
        for (final UUID uuid : afk) {
            final Player player = Bukkit.getPlayer(uuid);
            if (player != null) {
                player.playerListName(null);
            }
        }
        afk.clear();
    }

    @EventHandler
    public void onQuit(final PlayerQuitEvent event) {
        afk.remove(event.getPlayer().getUniqueId());
    }

    private static TextColor teamColor(final Player player) {
        final Team team = player.getScoreboard().getEntryTeam(player.getName());
        return team != null && team.hasColor() ? team.color() : NamedTextColor.WHITE;
    }

}
