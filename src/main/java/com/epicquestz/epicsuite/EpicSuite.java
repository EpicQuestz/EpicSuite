package com.epicquestz.epicsuite;

import com.epicquestz.epicsuite.autobroadcast.BroadcastTask;
import com.epicquestz.epicsuite.chat.ChatHighlight;
import com.epicquestz.epicsuite.chat.ChatNotification;
import com.epicquestz.epicsuite.commands.ApplyCommand;
import com.epicquestz.epicsuite.commands.ChatClearCommand;
import com.epicquestz.epicsuite.commands.DonateCommand;
import com.epicquestz.epicsuite.commands.DonatorMessageCommands;
import com.epicquestz.epicsuite.commands.EmojiCommands;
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
import com.epicquestz.epicsuite.tablist.TablistHandler;
import com.epicquestz.epicsuite.vote.VoteListener;
import net.luckperms.api.LuckPerms;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;
import org.incendo.cloud.annotations.AnnotationParser;
import org.incendo.cloud.bukkit.CloudBukkitCapabilities;
import org.incendo.cloud.execution.ExecutionCoordinator;
import org.incendo.cloud.paper.LegacyPaperCommandManager;

import java.util.UUID;

public final class EpicSuite extends JavaPlugin implements Listener {

    private StorageFile storageFile;

    private ChatNotification chatNotification;
    private TablistSorter tablistSorter;

    private LuckPerms luckPermsApi;

    private DonatorMessageCommands donatorMessageCommands;
    private ResourcePackCommand resourcePackCommand;

    private BroadcastTask broadcastTask;

    @Override
    public void onEnable() {
        // Plugin startup logic

        storageFile = new StorageFile(this);

        chatNotification = new ChatNotification(this);

        final Plugin luckPerms = getServer().getPluginManager().getPlugin("LuckPerms");
        if (luckPerms != null) {
            final RegisteredServiceProvider<LuckPerms> provider = Bukkit.getServicesManager().getRegistration(LuckPerms.class);
            if (provider != null) {
                luckPermsApi = provider.getProvider();
                tablistSorter = new TablistSorter(this, luckPermsApi);
                tablistSorter.addPlayers(); // Adds players that are already on the server (on reload).
            }
        } else {
            Bukkit.getLogger().severe("No permission handler found (LuckPerms)\nDisabling plugin.");
            this.getServer().getPluginManager().disablePlugin(this);
        }

        donatorMessageCommands = new DonatorMessageCommands(getStorageFile());
        resourcePackCommand = new ResourcePackCommand(this);

        broadcastTask = new BroadcastTask(getConfig());

        registerListeners();
        setupAutoBroadcast();
        registerCommands();

        fetchNotficationSubscribers();

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic

        tablistSorter.removePlayers(); // Removes players that are still on the server (on reload).
    }

    private void registerListeners() {
        this.getServer().getPluginManager().registerEvents(broadcastTask, this);
        this.getServer().getPluginManager().registerEvents(new ChatHighlight(luckPermsApi), this);
        this.getServer().getPluginManager().registerEvents(chatNotification, this);
        this.getServer().getPluginManager().registerEvents(donatorMessageCommands, this);
        this.getServer().getPluginManager().registerEvents(resourcePackCommand, this);
        this.getServer().getPluginManager().registerEvents(new PackTracker(), this);
        this.getServer().getPluginManager().registerEvents(tablistSorter, this);
        this.getServer().getPluginManager().registerEvents(new TablistHandler(getConfig()), this);
        registerVoteListener();
//        this.getServer().getPluginManager().registerEvents(this, this);  // hope this isn't needed
    }

    private void registerVoteListener() {
        final Plugin votifier = getServer().getPluginManager().getPlugin("Votifier");
        if (votifier != null) {
            this.getServer().getPluginManager().registerEvents(new VoteListener(), this);
        } else {
            Bukkit.getLogger().warning("Votifier not found! Cannot listen for voting events.");
        }
    }

    private void setupAutoBroadcast() {
        final long delay = this.getConfig().getLong("autobroadcast.delay");
        Bukkit.getServer().getScheduler().runTaskTimer(this, broadcastTask, 0L, 20 * 60 * delay);
    }

    private void registerCommands() {
        final LegacyPaperCommandManager<CommandSender> commandManager =
            LegacyPaperCommandManager.createNative(this, ExecutionCoordinator.simpleCoordinator());
        if (commandManager.hasCapability(CloudBukkitCapabilities.NATIVE_BRIGADIER)) {
            commandManager.registerBrigadier();
        } else if (commandManager.hasCapability(CloudBukkitCapabilities.ASYNCHRONOUS_COMPLETION)) {
            commandManager.registerAsynchronousCompletions();
        }

        final AnnotationParser<CommandSender> annotationParser = new AnnotationParser<>(commandManager, CommandSender.class);
        annotationParser.parse(resourcePackCommand); // Registers the ResourcePack parser used by PackUpdateCommand below.
        annotationParser.parse(new ApplyCommand(this));
        annotationParser.parse(new ChatClearCommand());
        annotationParser.parse(new DonateCommand(this));
        annotationParser.parse(donatorMessageCommands);
        annotationParser.parse(new EmojiCommands());
        annotationParser.parse(new NotificationCommand(this));
        annotationParser.parse(new PackUpdateCommand(this));
        annotationParser.parse(new PerksCommand(this));
        annotationParser.parse(new PingCommand());
        annotationParser.parse(new ReloadCommand(this));
        annotationParser.parse(new VoteCommand(this));
    }

    private void fetchNotficationSubscribers() {
        if (getStorageFile().getSubscribers() != null) {
            for (final String string : getStorageFile().getSubscribers()) {
                chatNotification.addSubscriber(UUID.fromString(string));
            }
        }
    }

    public StorageFile getStorageFile() {
        return storageFile;
    }

    public ChatNotification getChatNotifier() {
        return chatNotification;
    }

    public LuckPerms getLuckPermsApi() {
        return luckPermsApi;
    }

}
