package com.epicquestz.epicsuite.commands;

import com.epicquestz.epicsuite.storage.StorageFile;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;
import org.incendo.cloud.paper.util.sender.PlayerSource;

public record NotificationCommand(StorageFile storage) {

    @Command("chatnotification|notification|chatping")
    @CommandDescription("Toggles the chat notifier on / off")
    public void onCommand(final PlayerSource source) {
        final Player player = source.source();
        final boolean subscribed = storage.isSubscriber(player.getUniqueId());
        if (subscribed) {
            storage.removeSubscriber(player.getUniqueId());
        } else {
            storage.addSubscriber(player.getUniqueId());
        }
        player.sendMessage(Component.text((subscribed ? "Disabled" : "Enabled") + " chat notifications", NamedTextColor.LIGHT_PURPLE));
    }

}
