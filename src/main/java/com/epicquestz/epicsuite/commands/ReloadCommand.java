package com.epicquestz.epicsuite.commands;

import com.epicquestz.epicsuite.EpicSuite;
import com.epicquestz.epicsuite.events.ConfigurationReloadEvent;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;
import org.incendo.cloud.annotations.Permission;

public class ReloadCommand {

    private final EpicSuite plugin;

    public ReloadCommand(final EpicSuite plugin) {
        this.plugin = plugin;
    }

    @Command("epicsuite reloadconfig|reload")
    @Permission(value = {"epicsuite.command", "epicsuite.reload"}, mode = Permission.Mode.ALL_OF)
    @CommandDescription("Reload and applies configuration changes")
    public void onReloadConfig(final CommandSender commandSender) {
        plugin.reloadConfig();
        Bukkit.getPluginManager().callEvent(new ConfigurationReloadEvent(commandSender));
        commandSender.sendMessage("§dReloaded configuration.");
    }

}
