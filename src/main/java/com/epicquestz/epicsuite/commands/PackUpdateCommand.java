package com.epicquestz.epicsuite.commands;

import com.epicquestz.epicsuite.EpicSuite;
import com.epicquestz.epicsuite.Permissions;
import com.epicquestz.epicsuite.resourcepack.PackTracker;
import com.epicquestz.epicsuite.resourcepack.PackValidator;
import com.epicquestz.epicsuite.resourcepack.ResourcePack;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.incendo.cloud.annotations.Argument;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;
import org.incendo.cloud.annotations.Permission;
import org.incendo.cloud.paper.util.sender.ConsoleSource;

import java.io.IOException;
import java.util.logging.Level;

public record PackUpdateCommand(EpicSuite plugin) {

    private static final String PACK_UPDATE_PATH = "packupdate";
    private static final String RESOURCE_PACK_PATH = "resourcepacks";

    @Command("epicsuite packupdate|updatepack <pack> <hash>")
    @Permission(value = {Permissions.COMMAND, Permissions.PACK_UPDATE}, mode = Permission.Mode.ALL_OF)
    @CommandDescription("Update and applies resource pack changes")
    public void onPackUpdate(final ConsoleSource source, @Argument("pack") final ResourcePack resourcePack, @Argument("hash") final String hash) {
        final ConsoleCommandSender sender = source.source();

        final ConfigurationSection packUpdate = plugin.getConfig().getConfigurationSection(PACK_UPDATE_PATH);
        if (packUpdate == null || !packUpdate.getBoolean("enabled")) {
            sender.sendMessage(error("Pack updates are disabled. Please enable them in the config or manually update your resource pack configuration."));
            return;
        }

        final String baseUrl = packUpdate.getString("baseurl");
        if (baseUrl == null) {
            sender.sendMessage(error("No base url is set. Please set one in the config or manually update your resource pack configuration."));
            return;
        }

        try {
            if (!PackValidator.isValid(baseUrl, hash)) {
                sender.sendMessage(error("The hash you provided is invalid. Please provide a hash corresponding to the pack."));
                return;
            }
        } catch (final IOException | InterruptedException exception) {
            if (exception instanceof InterruptedException) Thread.currentThread().interrupt();
            sender.sendMessage(error("Failed to verify the resource pack."));
            plugin.getLogger().log(Level.WARNING, "Failed to verify resource pack " + hash, exception);
            return;
        }

        resourcePack.setUrl(baseUrl + "/" + hash + ".zip");
        resourcePack.setHash(hash);

        final String path = RESOURCE_PACK_PATH + "." + resourcePack.getKey();
        plugin.getConfig().set(path + ".url", resourcePack.getUrl());
        plugin.getConfig().set(path + ".hash", resourcePack.getHash());
        plugin.saveConfig();
        sender.sendMessage(Component.text("Successfully updated resource pack configuration.", NamedTextColor.GREEN));

        // Push the new pack to everyone currently using the old one.
        for (final Player player : Bukkit.getOnlinePlayers()) {
            if (resourcePack.getKey().equals(PackTracker.getActivePack(player.getUniqueId()))) {
                resourcePack.sendTo(player);
            }
        }
    }

    private static Component error(final String message) {
        return Component.text(message, NamedTextColor.RED);
    }

}
