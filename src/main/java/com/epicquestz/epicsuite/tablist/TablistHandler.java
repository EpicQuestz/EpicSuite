package com.epicquestz.epicsuite.tablist;

import com.epicquestz.epicsuite.EpicSuite;
import com.epicquestz.epicsuite.events.ConfigurationReloadEvent;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import static net.kyori.adventure.text.minimessage.MiniMessage.miniMessage;

public record TablistHandler(EpicSuite plugin) implements Listener {

    private static final String HEADER_PATH = "tablist.header";
    private static final String FOOTER_PATH = "tablist.footer";

    @EventHandler
    public void onJoin(final PlayerJoinEvent event) {
        apply(event.getPlayer());
    }

    @EventHandler
    public void onReload(final ConfigurationReloadEvent event) {
        Bukkit.getOnlinePlayers().forEach(this::apply);
    }

    private void apply(final Player player) {
        final TagResolver name = Placeholder.unparsed("player", player.getName());
        player.sendPlayerListHeaderAndFooter(
            miniMessage().deserialize(plugin.getConfig().getString(HEADER_PATH, ""), name),
            miniMessage().deserialize(plugin.getConfig().getString(FOOTER_PATH, ""), name));
    }

}
