package com.epicquestz.epicsuite.commands;

import com.epicquestz.epicsuite.EpicSuite;
import com.epicquestz.epicsuite.events.ConfigurationReloadEvent;
import com.epicquestz.epicsuite.resourcepack.PackTracker;
import com.epicquestz.epicsuite.resourcepack.ResourcePack;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.Configuration;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.incendo.cloud.annotations.Argument;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;
import org.incendo.cloud.annotations.parser.Parser;
import org.incendo.cloud.annotations.suggestion.Suggestions;
import org.incendo.cloud.context.CommandContext;
import org.incendo.cloud.context.CommandInput;

import java.util.ArrayList;
import java.util.List;

public class ResourcePackCommand implements Listener {

    private static final String CONFIGURATION_ROOT = "resourcepacks";

    private final EpicSuite plugin;
    private final List<ResourcePack> resourcePacks = new ArrayList<>();

    public ResourcePackCommand(final EpicSuite plugin) {
        this.plugin = plugin;
        loadResourcePacks();
    }

    @Command("resourcepack|rp|texturepack <pack>")
    @CommandDescription("Opens the resource pack download popup")
    public void onCommand(final Player player, @Argument("pack") final ResourcePack resourcePack) {
        player.setResourcePack(resourcePack.getUrl(), resourcePack.getHash());
        PackTracker.setLatestPack(player.getUniqueId(), resourcePack.getHash());
        player.sendMessage("§dPrompting resource pack download... If you don't see one make sure to enable server resource packs in your server list.");
    }

    @Parser(suggestions = "resourcepack")
    public ResourcePack resourcePackParser(final CommandContext<CommandSender> context, final CommandInput input) {
        final String key = input.readString();
        for (final ResourcePack pack : resourcePacks) {
            if (pack.getKey().equals(key)) {
                return pack;
            }
        }
        throw new IllegalArgumentException("This resource pack does not exist.");
    }

    @Suggestions("resourcepack")
    public List<String> resourcePackSuggestions(final CommandContext<CommandSender> context, final String input) {
        return resourcePacks.stream().map(ResourcePack::getKey).toList();
    }

    public List<ResourcePack> getResourcePacks() {
        return resourcePacks;
    }

    @EventHandler
    public void onReload(final ConfigurationReloadEvent event) {
        resourcePacks.clear();
        loadResourcePacks();
    }

    private void loadResourcePacks() {
        final Configuration configuration = plugin.getConfig();
        if (configuration.isConfigurationSection(CONFIGURATION_ROOT)) {
            final ConfigurationSection configurationSection = configuration.getConfigurationSection(CONFIGURATION_ROOT);
            if (configurationSection != null) {
                for (final String key : configurationSection.getKeys(false)) {
                    final String url = configuration.getString(CONFIGURATION_ROOT + "." + key + ".url");
                    final String hash = configuration.getString(CONFIGURATION_ROOT + "." + key + ".hash");
                    if (url != null && hash != null) {
                        resourcePacks.add(new ResourcePack(key, url, hash));
                    }
                }
            }
        }
    }
}
