package com.epicquestz.epicsuite.tablist;

import net.ess3.api.events.AfkStatusChangeEvent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.scoreboard.Team;

/**
 * Marks the players that EssentialsX considers AFK in the tab list. EssentialsX owns the state itself,
 * including the timeout, the /afk command and the rules that end it, all of which live in its configuration.
 */
public final class AfkTracker implements Listener {

    private static final Component SUFFIX = Component.text(" AFK", NamedTextColor.GRAY);

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onAfkStatusChange(final AfkStatusChangeEvent event) {
        final Player player = event.getAffected().getBase();
        // The client ignores the team colour as soon as a list name is set, so it has to be part of the name.
        player.playerListName(event.getValue()
            ? Component.text(player.getName(), teamColor(player)).append(SUFFIX)
            : null);
    }

    private static TextColor teamColor(final Player player) {
        final Team team = player.getScoreboard().getEntryTeam(player.getName());
        return team != null && team.hasColor() ? team.color() : NamedTextColor.WHITE;
    }

}
