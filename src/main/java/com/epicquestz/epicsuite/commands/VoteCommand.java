package com.epicquestz.epicsuite.commands;

import com.epicquestz.epicsuite.EpicSuite;
import org.bukkit.command.CommandSender;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;

public class VoteCommand {

    private static final String VOTE_LINKS_PATH = "votelinks";

    private final EpicSuite plugin;

    public VoteCommand(final EpicSuite plugin) {
        this.plugin = plugin;
    }

    @Command("vote")
    @CommandDescription("Sends you the urls for the voting sites")
    public void onCommand(final CommandSender commandSender) {
        commandSender.sendMessage("");
        commandSender.sendMessage("§e§lVote for EpicQuestz at:");
        plugin.getConfig().getStringList(VOTE_LINKS_PATH).forEach(voteLink -> commandSender.sendMessage("§8 ✹ §b" + voteLink));
        commandSender.sendMessage("");
    }

}
