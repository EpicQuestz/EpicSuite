package com.epicquestz.epicsuite.resourcepack;

import net.kyori.adventure.resource.ResourcePackInfo;
import net.kyori.adventure.resource.ResourcePackRequest;
import net.kyori.adventure.resource.ResourcePackStatus;
import org.bukkit.entity.Player;

import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

public class ResourcePack {

    private final String key;
    private final UUID id;
    private String url;
    private String hash;

    public ResourcePack(final String key, final String url, final String hash) {
        this.key = key;
        this.id = UUID.nameUUIDFromBytes(key.getBytes(StandardCharsets.UTF_8)); // Stable per pack, so re-sending replaces the old one.
        this.url = url;
        this.hash = hash;
    }

    public String getKey() {
        return key;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(final String url) {
        this.url = url;
    }

    public String getHash() {
        return hash;
    }

    public void setHash(final String hash) {
        this.hash = hash;
    }

    public void sendTo(final Player player) {
        player.sendResourcePacks(ResourcePackRequest.resourcePackRequest()
            .packs(ResourcePackInfo.resourcePackInfo(id, URI.create(url), hash))
            .replace(true)
            .callback((packId, status, audience) -> {
                if (status == ResourcePackStatus.SUCCESSFULLY_LOADED) {
                    PackTracker.setActivePack(player.getUniqueId(), key);
                }
            })
            .build());
    }

}
