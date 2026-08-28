package com.epicquestz.epicsuite.commands;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class DonatorMessageCommandsTest {

    @Test
    void acceptsMessagesContainingTheName() {
        assertNull(DonatorMessageCommands.validate("Steal", "Steal has arrived from the Shire"));
        assertNull(DonatorMessageCommands.validate("Steal", "steal has arrived"), "the name may be cased differently");
        assertNull(DonatorMessageCommands.validate("Steal", "S<red>teal has arrived"), "a tag may split the name");
    }

    @Test
    void rejectsMessagesWithoutTheName() {
        assertNotNull(DonatorMessageCommands.validate("Steal", "someone has arrived"));
        assertNotNull(DonatorMessageCommands.validate("Steal", "<red>a very long message ".repeat(10) + "Steal"));
    }

    @Test
    void doesNotCountTagsTowardsTheLengthLimit() {
        assertNull(DonatorMessageCommands.validate("Steal", "<rainbow><bold>Steal</bold></rainbow> <gradient:red:blue>has arrived</gradient>"));
    }

    @Test
    void keepsColoursButDropsEverythingElse() {
        assertEquals(NamedTextColor.RED, DonatorMessageCommands.render("<red>Steal").color());

        final Component clickable = DonatorMessageCommands.render("<click:run_command:'/op Steal'>Steal</click>");
        assertNull(clickable.clickEvent(), "click tags must not survive");
        assertEquals("<click:run_command:'/op Steal'>Steal</click>",
            PlainTextComponentSerializer.plainText().serialize(clickable), "unknown tags stay literal text");
    }

}
