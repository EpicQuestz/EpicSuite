package com.epicquestz.epicsuite.autobroadcast;

import com.epicquestz.epicsuite.EpicSuite;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextReplacementConfig;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;

import java.util.List;
import java.util.regex.Pattern;

import static net.kyori.adventure.text.minimessage.MiniMessage.miniMessage;

public final class BroadcastTask implements Runnable {

    private static final Pattern URL_PATTERN = Pattern.compile("(?:(https?)://)?([-\\w_.]+\\.\\w{2,})(/\\S*)?");
    private static final Pattern URL_SCHEME_PATTERN = Pattern.compile("^[a-z][a-z0-9+\\-.]*:");

    private static final TextReplacementConfig CLICKABLE_URLS = TextReplacementConfig.builder()
        .match(URL_PATTERN)
        .replacement(url -> {
            final String content = url.content();
            return url.clickEvent(ClickEvent.openUrl(URL_SCHEME_PATTERN.matcher(content).find() ? content : "http://" + content));
        }).build();

    private static final Component PREFIX =
        miniMessage().deserialize("<dark_gray>[<dark_red>Epic<dark_green>Questz<dark_gray>]");
    private static final String MESSAGES_PATH = "autobroadcast.messages";
    private static final String DELAY_PATH = "autobroadcast.delay";

    private final EpicSuite plugin;
    private int index;
    private int minutesWaited;

    public BroadcastTask(final EpicSuite plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {
        // Ticks once a minute and reads the delay and the messages straight from the live configuration,
        // so /epicsuite reload takes effect without rescheduling the task.
        if (++minutesWaited < plugin.getConfig().getLong(DELAY_PATH)) return;
        minutesWaited = 0;

        final List<String> messages = plugin.getConfig().getStringList(MESSAGES_PATH);
        if (messages.isEmpty() || Bukkit.getOnlinePlayers().isEmpty()) return;

        index %= messages.size();
        final Component message = miniMessage().deserialize(messages.get(index))
            .replaceText(CLICKABLE_URLS)
            .colorIfAbsent(NamedTextColor.GREEN);
        index++;

        Bukkit.broadcast(Component.empty());
        Bukkit.broadcast(PREFIX.append(Component.space()).append(message));
        Bukkit.broadcast(Component.empty());
    }

}
