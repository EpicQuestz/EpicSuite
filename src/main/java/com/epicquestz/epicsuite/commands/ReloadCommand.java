package com.epicquestz.epicsuite.commands;

import com.epicquestz.epicsuite.EpicSuite;
import com.epicquestz.epicsuite.Permissions;
import com.epicquestz.epicsuite.events.ConfigurationReloadEvent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;
import org.incendo.cloud.annotations.Permission;
import org.incendo.cloud.paper.util.sender.Source;

public record ReloadCommand(EpicSuite plugin) {

    @Command("epicsuite reloadconfig|reload")
    @Permission(value = {Permissions.COMMAND, Permissions.RELOAD}, mode = Permission.Mode.ALL_OF)
    @CommandDescription("Reload and applies configuration changes")
    public void onReloadConfig(final Source source) {
        plugin.reloadConfig();
        Bukkit.getPluginManager().callEvent(new ConfigurationReloadEvent());
        source.source().sendMessage(Component.text("Reloaded configuration.", NamedTextColor.LIGHT_PURPLE));
    }

}
