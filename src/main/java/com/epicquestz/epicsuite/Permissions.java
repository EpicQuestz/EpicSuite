package com.epicquestz.epicsuite;

/**
 * All permission nodes used by this plugin. Constants only, so they stay usable in annotations.
 */
public final class Permissions {

    private static final String ROOT = "epicsuite.";

    /** Required in addition to the specific node by the administrative commands. */
    public static final String COMMAND = ROOT + "command";

    public static final String CLEAR_CHAT = ROOT + "clearchat";
    public static final String DONATOR_MESSAGE = ROOT + "donatormessage";
    public static final String EMOJIS = ROOT + "chat.emojis";
    public static final String PACK_UPDATE = ROOT + "packupdate";
    public static final String RELOAD = ROOT + "reload";

    private Permissions() {
    }

}
