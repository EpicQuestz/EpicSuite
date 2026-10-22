package com.epicquestz.epicsuite.commands;

import com.epicquestz.epicsuite.Permissions;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.CommandSender;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.Permission;
import org.incendo.cloud.paper.util.sender.PlayerSource;
import org.incendo.cloud.paper.util.sender.Source;

import java.util.LinkedHashMap;
import java.util.Map;

@Permission(Permissions.EMOJIS)
public class EmojiCommands {

    private static final Map<String, String> EMOJIS = new LinkedHashMap<>();

    static {
        EMOJIS.put("shrug", "¯\\_(ツ)_/¯");
        EMOJIS.put("tableflip", "(╯°□°）╯︵ ┻━┻");
        EMOJIS.put("unflip", "┬─┬ ノ( ゜-゜ノ)");
        EMOJIS.put("riot", "ヽ(ﾟдﾟ)ノ RIOT ヽ(ﾟдﾟ)ノ");
        EMOJIS.put("lenny", "( ͡° ͜ʖ ͡°)");
        EMOJIS.put("sad", "(ಥ﹏ಥ)");
        EMOJIS.put("kawaii", "(づ｡◕‿‿◕｡)づ");
        EMOJIS.put("yay", "＼(^o^)／");
        EMOJIS.put("wave", "( ﾟ◡ﾟ)/");
        EMOJIS.put("stare", "ಠ_ಠ");
        EMOJIS.put("dance", "┏(・o･)┛♪");
    }

    @Command("emote|emotes|emoji|emojis")
    @Command("emote|emotes|emoji|emojis list")
    public void onCommand(final Source source) {
        final CommandSender sender = source.source();
        sender.sendMessage(Component.empty());
        EMOJIS.forEach((name, emoji) -> sender.sendMessage(
            Component.text(" %-12s".formatted("/" + name), NamedTextColor.YELLOW)
                .append(Component.text(emoji, NamedTextColor.AQUA))));
        sender.sendMessage(Component.empty());
    }

    @Command("shrug")
    public void onShrug(final PlayerSource source) {
        chat(source, "shrug");
    }

    @Command("tableflip")
    public void onTableflip(final PlayerSource source) {
        chat(source, "tableflip");
    }

    @Command("unflip")
    public void onUnflip(final PlayerSource source) {
        chat(source, "unflip");
    }

    @Command("riot")
    public void onRiot(final PlayerSource source) {
        chat(source, "riot");
    }

    @Command("lenny")
    public void onLenny(final PlayerSource source) {
        chat(source, "lenny");
    }

    @Command("sad")
    public void onSad(final PlayerSource source) {
        chat(source, "sad");
    }

    @Command("kawaii")
    public void onKawaii(final PlayerSource source) {
        chat(source, "kawaii");
    }

    @Command("yay")
    public void onYay(final PlayerSource source) {
        chat(source, "yay");
    }

    @Command("wave")
    public void onWave(final PlayerSource source) {
        chat(source, "wave");
    }

    @Command("stare")
    public void onStare(final PlayerSource source) {
        chat(source, "stare");
    }

    @Command("dance")
    public void onDance(final PlayerSource source) {
        chat(source, "dance");
    }

    private static void chat(final PlayerSource source, final String emoji) {
        source.source().chat(EMOJIS.get(emoji));
    }

}
