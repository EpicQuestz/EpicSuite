package com.epicquestz.epicsuite.commands;

import com.epicquestz.epicsuite.EpicSuite;
import com.epicquestz.epicsuite.events.ConfigurationReloadEvent;
import com.epicquestz.epicsuite.resourcepack.ResourcePack;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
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
import org.incendo.cloud.paper.util.sender.PlayerSource;
import org.incendo.cloud.paper.util.sender.Source;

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
    public void onCommand(final PlayerSource source, @Argument("pack") final ResourcePack resourcePack) {
        final Player player = source.source();
        resourcePack.sendTo(player);
        player.sendMessage(Component.text(
            "Prompting resource pack download... If you don't see one make sure to enable server resource packs in your server list.",
            NamedTextColor.LIGHT_PURPLE));
    }

    @Parser(suggestions = "resourcepack")
    public ResourcePack resourcePackParser(final CommandContext<Source> context, final CommandInput input) {
        final String key = input.readString();
        return resourcePacks.stream()
            .filter(pack -> pack.getKey().equals(key))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("This resource pack does not exist."));
    }

    @Suggestions("resourcepack")
    public List<String> resourcePackSuggestions(final CommandContext<Source> context, final String input) {
        return resourcePacks.stream().map(ResourcePack::getKey).toList();
    }

    @EventHandler
    public void onReload(final ConfigurationReloadEvent event) {
        resourcePacks.clear();
        loadResourcePacks();
    }

    private void loadResourcePacks() {
        final ConfigurationSection section = plugin.getConfig().getConfigurationSection(CONFIGURATION_ROOT);
        if (section == null) return;
        for (final String key : section.getKeys(false)) {
            final String url = section.getString(key + ".url");
            final String hash = section.getString(key + ".hash");
            if (url != null && hash != null) {
                resourcePacks.add(new ResourcePack(key, url, hash));
            }
        }
    }

}
