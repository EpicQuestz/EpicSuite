package com.epicquestz.epicsuite.vote;

import com.vexsoftware.votifier.model.VotifierEvent;
import net.kyori.adventure.sound.Sound;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import static net.kyori.adventure.text.minimessage.MiniMessage.miniMessage;

public class VoteListener implements Listener {

    private static final Sound THANK_YOU = Sound.sound(org.bukkit.Sound.ENTITY_ARROW_HIT_PLAYER, Sound.Source.PLAYER, 1f, 1f);

    @EventHandler
    public void onVote(final VotifierEvent event) {
        // Vote sites let people type any name, hence the unparsed placeholder.
        final String username = event.getVote().getUsername();
        Bukkit.broadcast(miniMessage().deserialize(
            "<green><name> voted for the server! Use <aqua>/vote<green> to support us too.",
            Placeholder.unparsed("name", username)));

        final Player player = Bukkit.getPlayerExact(username);
        if (player != null) {
            player.playSound(THANK_YOU);
        }
    }

}
