package com.epicquestz.epicsuite.commands;

import com.epicquestz.epicsuite.Permissions;
import com.epicquestz.epicsuite.storage.StorageFile;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.kyori.adventure.text.minimessage.tag.standard.StandardTags;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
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

    /** Colours only. Everybody on the server sees these messages, so no click, hover or insertion tags. */
    private static final MiniMessage MINI_MESSAGE = MiniMessage.builder()
        .tags(TagResolver.resolver(
            StandardTags.color(), StandardTags.decorations(), StandardTags.gradient(), StandardTags.rainbow()))
        .build();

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
        player.sendMessage(Component.text("Set join message to: ", NamedTextColor.LIGHT_PURPLE).append(render(message)));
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
        player.sendMessage(Component.text("Set leave message to: ", NamedTextColor.LIGHT_PURPLE).append(render(message)));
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
        event.joinMessage(message(storage.getPlayerJoinMessage(player),
            player.getName() + " has joined the server.", NamedTextColor.GRAY));
    }

    @EventHandler
    public void onQuit(final PlayerQuitEvent event) {
        final Player player = event.getPlayer();
        event.quitMessage(message(storage.getPlayerLeaveMessage(player),
            player.getName() + " has left the server.", NamedTextColor.DARK_GRAY));
    }

    private static Component message(final String custom, final String fallback, final NamedTextColor color) {
        return (custom != null ? render(custom) : Component.text(fallback)).colorIfAbsent(color);
    }

    static Component render(final String message) {
        return MINI_MESSAGE.deserialize(message);
    }

    /**
     * Checks a message the way it will end up in chat, so tags can neither pad it past the length limit
     * nor hide the name in the middle of a tag. Returns the error to show the player, or null when it is fine.
     */
    static Component validate(final String name, final String message) {
        final String plain = PlainTextComponentSerializer.plainText().serialize(render(message));
        if (plain.length() > MAX_LENGTH) {
            return Component.text("Join and leave messages may not be longer than " + MAX_LENGTH + " characters!", NamedTextColor.LIGHT_PURPLE);
        }
        if (!plain.toLowerCase(Locale.ROOT).contains(name.toLowerCase(Locale.ROOT))) {
            return Component.text("Join and leave messages must contain your name!", NamedTextColor.LIGHT_PURPLE);
        }
        return null;
    }

}
