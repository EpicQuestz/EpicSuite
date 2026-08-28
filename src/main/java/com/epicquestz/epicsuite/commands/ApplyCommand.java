package com.epicquestz.epicsuite.commands;

import com.epicquestz.epicsuite.EpicSuite;
import org.bukkit.command.CommandSender;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;

public class ApplyCommand {

    private static final String APPLY_URL_PATH = "applyurl";

    private final EpicSuite plugin;

    public ApplyCommand(final EpicSuite plugin) {
        this.plugin = plugin;
    }

    @Command("apply|promote|promotion")
    @CommandDescription("Gives one the URL to the builder promotion application")
    public void onCommand(final CommandSender commandSender) {
        commandSender.sendMessage("");
        commandSender.sendMessage("§e§lLearn how to apply for Builder:");
        commandSender.sendMessage("§8 ✹ §b" + plugin.getConfig().getString(APPLY_URL_PATH));
        commandSender.sendMessage("");
    }

}
