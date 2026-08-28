package com.epicquestz.epicsuite.commands;

import com.epicquestz.epicsuite.EpicSuite;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.incendo.cloud.annotations.Argument;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;
import org.incendo.cloud.annotations.suggestion.Suggestions;
import org.incendo.cloud.context.CommandContext;

import java.util.List;

public class PerksCommand {

    private static final String CONFIGURATION_ROOT = "perks";

    private final EpicSuite plugin;

    public PerksCommand(final EpicSuite plugin) {
        this.plugin = plugin;
    }

    @Command("perks|perk")
    @CommandDescription("Sends you a list of perks for a specific rank")
    public void onCommand(final CommandSender commandSender) {
        final ConfigurationSection perksSection = perksSection();
        if (perksSection == null) return;
        commandSender.sendMessage("");
        commandSender.sendMessage("§e§lList of all ranks with perks:");
        perksSection.getKeys(false).forEach(rank -> {
            Component component = Component.text().hoverEvent(HoverEvent.showText(Component.text("Show " + rank.toLowerCase() + " perks"))).clickEvent(ClickEvent.runCommand("/perks " + rank))
                .append(Component.text(" ✹ ").color(NamedTextColor.DARK_GRAY))
                .append(Component.text(rank).color(NamedTextColor.AQUA))
                .append(Component.space())
                .append(Component.text("(").color(NamedTextColor.AQUA))
                .append(Component.text(perksSection.getString(rank + ".pricing"))).color(NamedTextColor.YELLOW)
                .append(Component.text(")").color(NamedTextColor.AQUA))
                .build();
            commandSender.sendMessage(component);
        });
        commandSender.sendMessage("");
    }

    @Command("perks|perk <rank>")
    @CommandDescription("Sends you a list of perks for a specific rank")
    public void onPerk(final CommandSender commandSender, @Argument(value = "rank", suggestions = "perkable-ranks") final String rank) {
        final ConfigurationSection perksSection = perksSection();
        if (perksSection == null) return;
        final String capitalized = capitalize(rank.toLowerCase());
        if (!perksSection.isConfigurationSection(capitalized)) {
            commandSender.sendMessage("§cThere is no rank called " + capitalized + ".");
            return;
        }
        commandSender.sendMessage("");
        commandSender.sendMessage("§e§lPerks for " + capitalized + ":");
        perksSection.getStringList(capitalized + ".perks").forEach(perk -> commandSender.sendMessage("§8 ✹ §b" + perk));
        commandSender.sendMessage("");
    }

    @Suggestions("perkable-ranks")
    public List<String> perkableRanks(final CommandContext<CommandSender> context, final String input) {
        final ConfigurationSection perksSection = perksSection();
        return perksSection == null ? List.of() : List.copyOf(perksSection.getKeys(false));
    }

    private ConfigurationSection perksSection() {
        return plugin.getConfig().getConfigurationSection(CONFIGURATION_ROOT);
    }

    private String capitalize(String string) {
        if (string == null || string.isEmpty()) return string;
        return string.substring(0, 1).toUpperCase() + string.substring(1);
    }

}
