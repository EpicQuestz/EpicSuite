package com.epicquestz.epicsuite.commands;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class DonatorMessageCommandsTest {

    @Test
    void acceptsMessagesContainingTheName() {
        assertNull(DonatorMessageCommands.validate("Steal", "Steal has arrived from the Shire"));
        assertNull(DonatorMessageCommands.validate("Steal", "steal has arrived"), "the name may be cased differently");
    }

    @Test
    void rejectsMessagesWithoutTheName() {
        assertNotNull(DonatorMessageCommands.validate("Steal", "someone has arrived"));
    }

    @Test
    void rejectsMessagesPastTheLengthLimit() {
        assertNotNull(DonatorMessageCommands.validate("Steal", "Steal " + "and a very long message ".repeat(10)));
    }

}
