package com.epicquestz.epicsuite.scoreboard;

import net.kyori.adventure.text.format.NamedTextColor;
import net.luckperms.api.model.group.Group;

public record TablistTeam(Group group, int priority, NamedTextColor color) {

    /**
     * Name of the backing scoreboard team. The tab list sorts teams alphabetically, hence the priority prefix.
     */
    public String teamName() {
        return priority + "_" + group.getName();
    }

}
