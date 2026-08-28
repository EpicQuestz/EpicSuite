package com.epicquestz.epicsuite.commands;

import com.epicquestz.epicsuite.EpicSuite;
import org.bukkit.command.CommandSender;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;

public class DonateCommand {

    private static final String DONATION_URL_PATH = "donationurl";

    private final EpicSuite plugin;

    public DonateCommand(final EpicSuite plugin) {
        this.plugin = plugin;
    }

    @Command("donate|donation")
    @CommandDescription("Sends you the url to the donation page")
    public void onCommand(final CommandSender commandSender) {
        commandSender.sendMessage("");
        commandSender.sendMessage("§e§lSupport us on:");
        commandSender.sendMessage("§8 ✹ §b" + plugin.getConfig().getString(DONATION_URL_PATH));
        commandSender.sendMessage("");
    }

}
