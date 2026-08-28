package com.epicquestz.epicsuite.commands;

import com.epicquestz.epicsuite.EpicSuite;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.incendo.cloud.annotations.Argument;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;
import org.incendo.cloud.annotations.suggestion.Suggestions;
import org.incendo.cloud.context.CommandContext;
import org.incendo.cloud.paper.util.sender.Source;

import java.util.List;
import java.util.Locale;

import static net.kyori.adventure.text.minimessage.MiniMessage.miniMessage;

public record PerksCommand(EpicSuite plugin) {

    private static final String CONFIGURATION_ROOT = "perks";
    private static final Component BULLET = Component.text(" ✹ ", NamedTextColor.DARK_GRAY);

    @Command("perks|perk")
    @CommandDescription("Sends you a list of all ranks with perks")
    public void onCommand(final Source source) {
        final ConfigurationSection perks = perksSection();
        if (perks == null) return;

        final CommandSender sender = source.source();
        sender.sendMessage(Component.empty());
        sender.sendMessage(miniMessage().deserialize("<yellow><bold>List of all ranks with perks:"));
        for (final String rank : perks.getKeys(false)) {
            sender.sendMessage(BULLET
                .append(Component.text(rank, NamedTextColor.AQUA))
                .append(Component.text(" (", NamedTextColor.AQUA))
                .append(Component.text(perks.getString(rank + ".pricing", ""), NamedTextColor.YELLOW))
                .append(Component.text(")", NamedTextColor.AQUA))
                .hoverEvent(HoverEvent.showText(Component.text("Show " + rank.toLowerCase(Locale.ROOT) + " perks")))
                .clickEvent(ClickEvent.runCommand("/perks " + rank)));
        }
        sender.sendMessage(Component.empty());
    }

    @Command("perks|perk <rank>")
    @CommandDescription("Sends you a list of perks for a specific rank")
    public void onPerk(final Source source, @Argument(value = "rank", suggestions = "perkable-ranks") final String rank) {
        final ConfigurationSection perks = perksSection();
        if (perks == null) return;

        final CommandSender sender = source.source();
        final String key = perks.getKeys(false).stream().filter(rank::equalsIgnoreCase).findFirst().orElse(null);
        if (key == null) {
            sender.sendMessage(Component.text("There is no rank called " + rank + ".", NamedTextColor.RED));
            return;
        }

        sender.sendMessage(Component.empty());
        sender.sendMessage(miniMessage().deserialize("<yellow><bold>Perks for <rank>:", Placeholder.unparsed("rank", key)));
        perks.getStringList(key + ".perks").forEach(perk ->
            sender.sendMessage(BULLET.append(Component.text(perk, NamedTextColor.AQUA))));
        sender.sendMessage(Component.empty());
    }

    @Suggestions("perkable-ranks")
    public List<String> perkableRanks(final CommandContext<Source> context, final String input) {
        final ConfigurationSection perks = perksSection();
        return perks == null ? List.of() : List.copyOf(perks.getKeys(false));
    }

    private ConfigurationSection perksSection() {
        return plugin.getConfig().getConfigurationSection(CONFIGURATION_ROOT);
    }

}
