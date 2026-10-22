package com.epicquestz.epicsuite.scoreboard;

import com.epicquestz.epicsuite.EpicSuite;
import com.epicquestz.epicsuite.events.ConfigurationReloadEvent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.event.EventBus;
import net.luckperms.api.event.log.LogPublishEvent;
import net.luckperms.api.event.user.track.UserTrackEvent;
import net.luckperms.api.model.group.Group;
import org.bukkit.Bukkit;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

public class TablistSorter implements Listener {

    private static final String SORTABLE_GROUPS_PATH_ROOT = "groups";

    private final EpicSuite plugin;
    private final LuckPerms luckPermsApi;
    private final Scoreboard scoreboard;
    private final Map<TablistTeam, Team> teams = new HashMap<>();

    public TablistSorter(final EpicSuite plugin, final LuckPerms luckPermsApi) {
        this.plugin = plugin;
        this.luckPermsApi = luckPermsApi;
        this.scoreboard = Bukkit.getScoreboardManager().getMainScoreboard();

        final EventBus eventBus = luckPermsApi.getEventBus();
        eventBus.subscribe(LogPublishEvent.class, event -> event.setCancelled(true));
        eventBus.subscribe(UserTrackEvent.class, this::onRankUpdate);

        init(getSortableTeams());
    }

    private void init(final List<TablistTeam> tablistTeams) {
        for (final TablistTeam tablistTeam : tablistTeams) {
            final Team existing = scoreboard.getTeam(tablistTeam.teamName());
            if (existing != null) {
                existing.unregister();
            }

            final Team team = scoreboard.registerNewTeam(tablistTeam.teamName());
            team.color(tablistTeam.color());
            teams.put(tablistTeam, team);

            plugin.getComponentLogger().info(Component.text("Registering group ")
                .append(Component.text(tablistTeam.group().getName(), tablistTeam.color())));
        }
    }

    public List<TablistTeam> getSortableTeams() {
        final ConfigurationSection section = plugin.getConfig().getConfigurationSection(SORTABLE_GROUPS_PATH_ROOT);
        if (section == null) return List.of();

        final List<TablistTeam> sortableTeams = new ArrayList<>();
        for (final String groupName : section.getKeys(false)) {
            final Group group = luckPermsApi.getGroupManager().getGroup(groupName);
            if (group == null) continue;
            sortableTeams.add(new TablistTeam(group, section.getInt(groupName + ".priority"), color(section.getString(groupName + ".color"))));
        }
        return sortableTeams;
    }

    private static NamedTextColor color(final String name) {
        if (name == null) return NamedTextColor.WHITE;
        return Objects.requireNonNullElse(NamedTextColor.NAMES.value(name.toLowerCase(Locale.ROOT)), NamedTextColor.WHITE);
    }

    private void onRankUpdate(final UserTrackEvent event) {
        final Player player = Bukkit.getPlayer(event.getUser().getUniqueId());
        if (player != null) {
            updatePlayer(player);
        }
    }

    private void addPlayer(final Player player) {
        teams.keySet().stream()
            .filter(team -> player.hasPermission("group." + team.group().getName()))
            .min(Comparator.comparingInt(TablistTeam::priority))
            .ifPresent(team -> teams.get(team).addEntry(player.getName()));
    }

    private void removePlayer(final Player player) {
        for (final Team team : teams.values()) {
            team.removeEntry(player.getName());
        }
    }

    public void updatePlayer(final Player player) {
        removePlayer(player);
        addPlayer(player);
    }

    public void addPlayers() {
        Bukkit.getOnlinePlayers().forEach(this::addPlayer);
    }

    public void removePlayers() {
        Bukkit.getOnlinePlayers().forEach(this::removePlayer);
    }

    @EventHandler
    public void onReload(final ConfigurationReloadEvent event) {
        removePlayers();
        teams.values().forEach(Team::unregister);
        teams.clear();
        init(getSortableTeams());
        addPlayers();
    }

    @EventHandler
    public void onJoin(final PlayerJoinEvent event) {
        addPlayer(event.getPlayer());
    }

    @EventHandler
    public void onQuit(final PlayerQuitEvent event) {
        removePlayer(event.getPlayer());
    }

}
