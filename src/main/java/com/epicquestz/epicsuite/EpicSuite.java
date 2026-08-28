package com.epicquestz.epicsuite;

import com.epicquestz.epicsuite.autobroadcast.BroadcastTask;
import com.epicquestz.epicsuite.chat.ChatHighlight;
import com.epicquestz.epicsuite.chat.ChatNotification;
import com.epicquestz.epicsuite.commands.ApplyCommand;
import com.epicquestz.epicsuite.commands.ChatClearCommand;
import com.epicquestz.epicsuite.commands.DonateCommand;
import com.epicquestz.epicsuite.commands.DonatorMessageCommands;
import com.epicquestz.epicsuite.commands.EmojiCommands;
import com.epicquestz.epicsuite.commands.MapCommand;
import com.epicquestz.epicsuite.commands.NotificationCommand;
import com.epicquestz.epicsuite.commands.PackUpdateCommand;
import com.epicquestz.epicsuite.commands.PerksCommand;
import com.epicquestz.epicsuite.commands.PingCommand;
import com.epicquestz.epicsuite.commands.ReloadCommand;
import com.epicquestz.epicsuite.commands.ResourcePackCommand;
import com.epicquestz.epicsuite.commands.VoteCommand;
import com.epicquestz.epicsuite.resourcepack.PackTracker;
import com.epicquestz.epicsuite.scoreboard.TablistSorter;
import com.epicquestz.epicsuite.storage.StorageFile;
import com.epicquestz.epicsuite.tablist.AfkTracker;
import com.epicquestz.epicsuite.tablist.TablistHandler;
import com.epicquestz.epicsuite.vote.VoteListener;
import net.luckperms.api.LuckPerms;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;
import org.incendo.cloud.annotations.AnnotationParser;
import org.incendo.cloud.execution.ExecutionCoordinator;
import org.incendo.cloud.paper.PaperCommandManager;
import org.incendo.cloud.paper.util.sender.Source;

import static org.incendo.cloud.paper.util.sender.PaperSimpleSenderMapper.simpleSenderMapper;

public final class EpicSuite extends JavaPlugin {

    private StorageFile storageFile;
    private TablistSorter tablistSorter;
    private ResourcePackCommand resourcePackCommand;
    private DonatorMessageCommands donatorMessageCommands;
    private AfkTracker afkTracker;

    @Override
    public void onEnable() {
        final LuckPerms luckPermsApi = getServer().getServicesManager().load(LuckPerms.class);
        if (luckPermsApi == null) {
            getComponentLogger().error("No permission handler found (LuckPerms). Disabling plugin.");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        storageFile = new StorageFile(this);
        tablistSorter = new TablistSorter(this, luckPermsApi);
        tablistSorter.addPlayers(); // Adds players that are already on the server (on reload).
        resourcePackCommand = new ResourcePackCommand(this);
        donatorMessageCommands = new DonatorMessageCommands(storageFile);
        afkTracker = new AfkTracker(this);

        registerListeners();
        registerCommands();

        getServer().getScheduler().runTaskTimer(this, new BroadcastTask(this), 0L, 20 * 60); // The task itself keeps track of the configured delay.
        getServer().getScheduler().runTaskTimer(this, afkTracker, 0L, 20 * 10); // Checks for idle players every ten seconds.
    }

    @Override
    public void onDisable() {
        if (tablistSorter != null) {
            tablistSorter.removePlayers(); // Removes players that are still on the server (on reload).
        }
        if (afkTracker != null) {
            afkTracker.clear();
        }
    }

    private void registerListeners() {
        register(new ChatHighlight());
        register(new ChatNotification(storageFile));
        register(donatorMessageCommands);
        register(resourcePackCommand);
        register(new PackTracker());
        register(tablistSorter);
        register(new TablistHandler(this));
        register(afkTracker);

        if (getServer().getPluginManager().getPlugin("Votifier") != null) {
            register(new VoteListener());
        } else {
            getComponentLogger().warn("Votifier not found! Cannot listen for voting events.");
        }
    }

    private void register(final Listener listener) {
        getServer().getPluginManager().registerEvents(listener, this);
    }

    private void registerCommands() {
        final PaperCommandManager<Source> commandManager = PaperCommandManager.builder(simpleSenderMapper())
            .executionCoordinator(ExecutionCoordinator.simpleCoordinator())
            .buildOnEnable(this);

        final AnnotationParser<Source> annotationParser = new AnnotationParser<>(commandManager, Source.class);
        annotationParser.parse(resourcePackCommand); // Registers the ResourcePack parser used by PackUpdateCommand below.
        annotationParser.parse(new ApplyCommand(this));
        annotationParser.parse(new ChatClearCommand());
        annotationParser.parse(new DonateCommand(this));
        annotationParser.parse(donatorMessageCommands);
        annotationParser.parse(new EmojiCommands());
        annotationParser.parse(new MapCommand(this));
        annotationParser.parse(new NotificationCommand(storageFile));
        annotationParser.parse(new PackUpdateCommand(this));
        annotationParser.parse(new PerksCommand(this));
        annotationParser.parse(new PingCommand());
        annotationParser.parse(new ReloadCommand(this));
        annotationParser.parse(new VoteCommand(this));
    }

}
