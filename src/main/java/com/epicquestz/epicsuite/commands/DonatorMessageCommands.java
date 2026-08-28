package com.epicquestz.epicsuite.commands;

import com.epicquestz.epicsuite.Permissions;
import com.epicquestz.epicsuite.storage.StorageFile;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.incendo.cloud.annotation.specifier.Greedy;
import org.incendo.cloud.annotations.Argument;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;
import org.incendo.cloud.annotations.Permission;
import org.incendo.cloud.paper.util.sender.PlayerSource;

import java.util.Locale;

@Permission(Permissions.DONATOR_MESSAGE)
public record DonatorMessageCommands(StorageFile storage) implements Listener {

    private static final int MAX_LENGTH = 100;

    @Command("setjoinmessage <message>")
    @CommandDescription("Set your custom join message for when you join the server")
    public void onSetJoinMessage(final PlayerSource source, @Argument("message") @Greedy final String message) {
        final Player player = source.source();
        final Component error = validate(player.getName(), message);
        if (error != null) {
            player.sendMessage(error);
            return;
        }
        storage.setPlayerJoinMessage(player, message);
        player.sendMessage(Component.text("Set join message to: " + message, NamedTextColor.LIGHT_PURPLE));
    }

    @Command("deljoinmessage")
    @CommandDescription("Delete your custom join message")
    public void onDelJoinMessage(final PlayerSource source) {
        storage.deletePlayerJoinMessage(source.source());
        source.source().sendMessage(Component.text("Removed join message.", NamedTextColor.LIGHT_PURPLE));
    }

    @Command("setleavemessage <message>")
    @CommandDescription("Set your custom leave message for when you leave the server")
    public void onSetLeaveMessage(final PlayerSource source, @Argument("message") @Greedy final String message) {
        final Player player = source.source();
        final Component error = validate(player.getName(), message);
        if (error != null) {
            player.sendMessage(error);
            return;
        }
        storage.setPlayerLeaveMessage(player, message);
        player.sendMessage(Component.text("Set leave message to: " + message, NamedTextColor.LIGHT_PURPLE));
    }

    @Command("delleavemessage")
    @CommandDescription("Delete your custom leave message")
    public void onDelLeaveMessage(final PlayerSource source) {
        storage.deletePlayerLeaveMessage(source.source());
        source.source().sendMessage(Component.text("Removed leave message.", NamedTextColor.LIGHT_PURPLE));
    }

    @EventHandler
    public void onJoin(final PlayerJoinEvent event) {
        final Player player = event.getPlayer();
        final String message = storage.getPlayerJoinMessage(player);
        event.joinMessage(Component.text(message != null ? message : player.getName() + " has joined the server.", NamedTextColor.GRAY));
    }

    @EventHandler
    public void onQuit(final PlayerQuitEvent event) {
        final Player player = event.getPlayer();
        final String message = storage.getPlayerLeaveMessage(player);
        event.quitMessage(Component.text(message != null ? message : player.getName() + " has left the server.", NamedTextColor.DARK_GRAY));
    }

    /** Returns the error to show the player, or null when the message may be used. */
    static Component validate(final String name, final String message) {
        if (message.length() > MAX_LENGTH) {
            return Component.text("Join and leave messages may not be longer than " + MAX_LENGTH + " characters!", NamedTextColor.LIGHT_PURPLE);
        }
        if (!message.toLowerCase(Locale.ROOT).contains(name.toLowerCase(Locale.ROOT))) {
            return Component.text("Join and leave messages must contain your name!", NamedTextColor.LIGHT_PURPLE);
        }
        return null;
    }

}
