package com.epicquestz.epicsuite.chat;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ChatHighlightTest {

    @Test
    void highlightsMentions() {
        assertTrue(isHighlighted("hey Steal, wanna build?", "Steal"));
        assertTrue(isHighlighted("STEAL!", "Steal"), "mentions should match regardless of casing");
        assertTrue(isHighlighted("Steal", "Steal"), "a message that is only a name");
    }

    @Test
    void leavesNamesThatAreNotMentionsAlone() {
        assertFalse(isHighlighted("look at epicquestz.com/Steal", "Steal"), "part of a url path");
        assertFalse(isHighlighted("mail me at hi@Steal.de", "Steal"), "part of a mail address");
        assertFalse(isHighlighted("StealWonders is someone else", "Steal"), "part of a longer name");
    }

    @Test
    void detectsMentionsTheSameWayItHighlightsThem() {
        assertTrue(ChatHighlight.isMentioned("hey Steal", "Steal"));
        assertTrue(ChatHighlight.isMentioned("STEAL!", "Steal"));
        assertFalse(ChatHighlight.isMentioned("StealWonders is someone else", "Steal"));
        assertFalse(ChatHighlight.isMentioned("look at epicquestz.com/Steal", "Steal"));
    }

    @Test
    void keepsTheMessageItself() {
        assertEquals("hey Steal", plainText("hey Steal", "Steal"));
        assertEquals("STEAL!", plainText("STEAL!", "Steal"), "the spelling the player typed survives, signature and all");
    }

    private static Component replace(final String message, final String name) {
        return Component.text(message).replaceText(ChatHighlight.highlight(name));
    }

    private static boolean isHighlighted(final String message, final String name) {
        return containsGold(replace(message, name));
    }

    private static boolean containsGold(final Component component) {
        return component.color() == NamedTextColor.GOLD
            || component.children().stream().anyMatch(ChatHighlightTest::containsGold);
    }

    private static String plainText(final String message, final String name) {
        return PlainTextComponentSerializer.plainText().serialize(replace(message, name));
    }

}
