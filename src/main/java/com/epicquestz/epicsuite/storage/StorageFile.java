package com.epicquestz.epicsuite.storage;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.logging.Level;

public class StorageFile {

    private static final String SUBSCRIBER_PATH = "notifications.subscribers";
    private static final String JOINMESSAGE_PATH = "donator.joinmessage";
    private static final String LEAVEMESSAGE_PATH = "donator.leavemessage";

    private final Plugin plugin;
    private final File file;
    private final FileConfiguration configuration;
    private final Set<UUID> subscribers = new HashSet<>();

    public StorageFile(final Plugin plugin) {
        this.plugin = plugin;
        this.file = new File(plugin.getDataFolder(), "storage.yml");
        this.configuration = YamlConfiguration.loadConfiguration(file); // Yields an empty configuration when the file is missing.
        configuration.getStringList(SUBSCRIBER_PATH).forEach(uuid -> subscribers.add(UUID.fromString(uuid)));
    }

    public boolean isSubscriber(final UUID uuid) {
        return subscribers.contains(uuid);
    }

    public void addSubscriber(final UUID uuid) {
        subscribers.add(uuid);
        saveSubscribers();
    }

    public void removeSubscriber(final UUID uuid) {
        subscribers.remove(uuid);
        saveSubscribers();
    }

    public String getPlayerJoinMessage(final Player player) {
        return configuration.getString(JOINMESSAGE_PATH + "." + player.getUniqueId());
    }

    public String getPlayerLeaveMessage(final Player player) {
        return configuration.getString(LEAVEMESSAGE_PATH + "." + player.getUniqueId());
    }

    public void setPlayerJoinMessage(final Player player, final String message) {
        set(JOINMESSAGE_PATH + "." + player.getUniqueId(), message);
    }

    public void setPlayerLeaveMessage(final Player player, final String message) {
        set(LEAVEMESSAGE_PATH + "." + player.getUniqueId(), message);
    }

    public void deletePlayerJoinMessage(final Player player) {
        set(JOINMESSAGE_PATH + "." + player.getUniqueId(), null);
    }

    public void deletePlayerLeaveMessage(final Player player) {
        set(LEAVEMESSAGE_PATH + "." + player.getUniqueId(), null);
    }

    private void saveSubscribers() {
        set(SUBSCRIBER_PATH, subscribers.stream().map(UUID::toString).toList());
    }

    private void set(final String path, final Object value) {
        configuration.set(path, value);
        try {
            configuration.save(file); // Creates the data folder and the file itself when missing.
        } catch (final IOException exception) {
            plugin.getLogger().log(Level.SEVERE, "Failed to save " + file, exception);
        }
    }

}
