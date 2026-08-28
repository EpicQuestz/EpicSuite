package com.epicquestz.epicsuite.commands;

import com.epicquestz.epicsuite.EpicSuite;
import com.epicquestz.epicsuite.chat.ChatNotification;
import org.bukkit.entity.Player;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;

public class NotificationCommand {

    private final EpicSuite plugin;

    public NotificationCommand(final EpicSuite plugin) {
        this.plugin = plugin;
    }

    @Command("chatnotification|notification|chatping")
    @CommandDescription("Toggles the chat notifier on / off")
    public void onCommand(final Player player) {
        final ChatNotification chatNotifier = plugin.getChatNotifier();
        if (chatNotifier.isSubscriber(player.getUniqueId())) {
            chatNotifier.removeSubscriber(player.getUniqueId());
            player.sendMessage("§dDisabled chat notifications");
        } else {
            chatNotifier.addSubscriber(player.getUniqueId());
            player.sendMessage("§dEnabled chat notifications");
        }
    }

}
