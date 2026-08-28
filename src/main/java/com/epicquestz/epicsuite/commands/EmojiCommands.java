package com.epicquestz.epicsuite.commands;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.Permission;

public class EmojiCommands {

    @Command("emote|emotes|emoji|emojis")
    @Command("emote|emotes|emoji|emojis list")
    @Permission("epicsuite.chat.emojis")
    public void onCommand(final CommandSender commandSender) {
        commandSender.sendMessage("");
        commandSender.sendMessage(" §e/shrug      §b¯\\_(ツ)_/¯");
        commandSender.sendMessage(" §e/tableflip  §b(╯°□°）╯︵ ┻━┻");
        commandSender.sendMessage(" §e/unflip     §b┬─┬ ノ( ゜-゜ノ)");
        commandSender.sendMessage(" §e/riot       §bヽ༼ຈل͜ຈ༽ﾉ RIOT ヽ༼ຈل͜ຈ༽ﾉ\"");
        commandSender.sendMessage(" §e/lenny      §b( ͡° ͜ʖ ͡°)");
        commandSender.sendMessage(" §e/sad        §b(ಥ﹏ಥ)");
        commandSender.sendMessage(" §e/kawaii     §b(づ｡◕‿‿◕｡)づ");
        commandSender.sendMessage("");
    }

    @Command("shrug")
    @Permission("epicsuite.chat.emojis")
    public void onShrug(final Player player) {
        player.chat("¯\\_(ツ)_/¯");
    }

    @Command("tableflip")
    @Permission("epicsuite.chat.emojis")
    public void onTableflip(final Player player) {
        player.chat("(╯°□°）╯︵ ┻━┻");
    }

    @Command("unflip")
    @Permission("epicsuite.chat.emojis")
    public void onUnflip(final Player player) {
        player.chat("┬─┬ ノ( ゜-゜ノ)");
    }

    @Command("riot")
    @Permission("epicsuite.chat.emojis")
    public void onRiot(final Player player) {
        player.chat("ヽ༼ຈل͜ຈ༽ﾉ RIOT ヽ༼ຈل͜ຈ༽ﾉ");
    }

    @Command("lenny")
    @Permission("epicsuite.chat.emojis")
    public void onLenny(final Player player) {
        player.chat("( ͡° ͜ʖ ͡°)");
    }

    @Command("sad")
    @Permission("epicsuite.chat.emojis")
    public void onSad(final Player player) {
        player.chat("(ಥ﹏ಥ)");
    }

    @Command("kawaii")
    @Permission("epicsuite.chat.emojis")
    public void onKawaii(final Player player) {
        player.chat("(づ｡◕‿‿◕｡)づ");
    }

}
