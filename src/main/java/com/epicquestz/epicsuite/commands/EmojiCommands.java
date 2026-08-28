package com.epicquestz.epicsuite.commands;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.Permission;

@Permission("epicsuite.chat.emojis")
public class EmojiCommands {

    @Command("emote|emotes|emoji|emojis")
    @Command("emote|emotes|emoji|emojis list")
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
    public void onShrug(final Player player) {
        player.chat("¯\\_(ツ)_/¯");
    }

    @Command("tableflip")
    public void onTableflip(final Player player) {
        player.chat("(╯°□°）╯︵ ┻━┻");
    }

    @Command("unflip")
    public void onUnflip(final Player player) {
        player.chat("┬─┬ ノ( ゜-゜ノ)");
    }

    @Command("riot")
    public void onRiot(final Player player) {
        player.chat("ヽ༼ຈل͜ຈ༽ﾉ RIOT ヽ༼ຈل͜ຈ༽ﾉ");
    }

    @Command("lenny")
    public void onLenny(final Player player) {
        player.chat("( ͡° ͜ʖ ͡°)");
    }

    @Command("sad")
    public void onSad(final Player player) {
        player.chat("(ಥ﹏ಥ)");
    }

    @Command("kawaii")
    public void onKawaii(final Player player) {
        player.chat("(づ｡◕‿‿◕｡)づ");
    }

}
