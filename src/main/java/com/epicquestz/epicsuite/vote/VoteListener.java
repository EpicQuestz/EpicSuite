package com.epicquestz.epicsuite.vote;

import com.vexsoftware.votifier.model.VotifierEvent;
import net.kyori.adventure.sound.Sound;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class VoteListener implements Listener {

    private static final Sound THANK_YOU = Sound.sound(org.bukkit.Sound.ENTITY_ARROW_HIT_PLAYER, Sound.Source.PLAYER, 1f, 1f);

    @EventHandler
    public void onVote(final VotifierEvent event) {
        final Player player = Bukkit.getPlayerExact(event.getVote().getUsername());
        if (player != null) {
            player.playSound(THANK_YOU);
        }
    }

}
