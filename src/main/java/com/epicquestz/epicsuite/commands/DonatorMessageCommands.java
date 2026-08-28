package com.epicquestz.epicsuite.commands;

import com.epicquestz.epicsuite.storage.StorageFile;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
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

import java.util.Objects;

public class DonatorMessageCommands implements Listener {

    private static final String PERMISSION = "epicsuite.donatormessage";

    private final StorageFile storage;

    public DonatorMessageCommands(final StorageFile storage) {
        this.storage = storage;
    }

    @Command("setjoinmessage <message>")
    @Permission(PERMISSION)
    @CommandDescription("Set your custom join message for when you join the server")
    public void onSetJoinMessage(final Player player, @Argument("message") @Greedy final String message) {
        if (message.contains(player.getName())) {
            storage.setPlayerJoinMessage(player, message);
            player.sendMessage("§dSet join message to: " + message);
        } else {
            player.sendMessage("§dJoin or leave messages must contain your name!");
        }
    }

    @Command("deljoinmessage")
    @Permission(PERMISSION)
    @CommandDescription("Delete your custom join message")
    public void onDelJoinMessage(final Player player) {
        storage.deletePlayerJoinMessage(player);
        player.sendMessage("§dRemoved join message.");
    }

    @Command("setleavemessage <message>")
    @Permission(PERMISSION)
    @CommandDescription("Set your custom leave message for when you join the server")
    public void onSetLeaveMessage(final Player player, @Argument("message") @Greedy final String message) {
        if (message.contains(player.getName())) {
            storage.setPlayerLeaveMessage(player, message);
            player.sendMessage("§dSet leave message to: " + message);
        } else {
            player.sendMessage("§dJoin or leave messages must contain your name!");
        }
    }

    @Command("delleavemessage")
    @Permission(PERMISSION)
    @CommandDescription("Delete your custom leave message")
    public void onDelLeaveMessage(final Player player) {
        storage.deletePlayerLeaveMessage(player);
        player.sendMessage("§dRemoved leave message.");
    }

    @EventHandler
    public void onJoin(final PlayerJoinEvent event) {
        event.joinMessage(null);
        final Player player = event.getPlayer();
        final String message = storage.getPlayerJoinMessage(player);
        Bukkit.broadcast(Component.text(Objects.requireNonNullElseGet(message, () -> player.getName() + " has joined the server.")).color(NamedTextColor.GRAY));
    }

    @EventHandler
    public void onQuit(final PlayerQuitEvent event) {
        event.quitMessage(null);
        final Player player = event.getPlayer();
        final String message = storage.getPlayerLeaveMessage(player);
        Bukkit.broadcast(Component.text(Objects.requireNonNullElseGet(message, () -> player.getName() + " has left the server.")).color(NamedTextColor.DARK_GRAY));
    }

}
