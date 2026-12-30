package Utils;

import javax.annotation.Nullable;

public enum MessageType {
    CMD_ADDED("cmd-added"),
    CMD_REMOVED("cmd-removed"),
    CMD_INSERTED("cmd-inserted"),
    CMD_SET("cmd-set"),
    ONE_TIME_USE_TRUE("one-time-use-true"),
    ONE_TIME_USE_FALSE("one-time-use-false"),
    CONFIRM_TRUE("confirm-true"),
    CONFIRM_FALSE("confirm-false"),
    ON_COOLDOWN("on-cooldown"),
    COOLDOWN_SET("cooldown-set"),
    COOLDOWN_REMOVED("cooldown-removed"),
    NO_PERMS("no-perms");

    MessageType(String messageIdentifier) {
        this.messageIdentifier = messageIdentifier;
    }

    private final String messageIdentifier;

    /**
     * Gets the identifier used on items and in the config.
     * @return The identifier.
     */
    public String getMessageIdentifier() {
        return messageIdentifier;
    }

    /**
     * Gets all the message-type-identifiers as a String array.
     * @return An array of all message-type identifiers.
     */
    public static String[] getMessageTypes() {
        MessageType[] messageTypes = MessageType.values();
        String[] messageTypeStrings = new String[messageTypes.length];
        for (int i = 0; i < messageTypes.length; i++) {
            messageTypeStrings[i] = messageTypes[i].getMessageIdentifier();
        }
        return messageTypeStrings;
    }

    /**
     * Converts a string to a MessageType.
     * @param string The string to convert.
     * @return null if the string is not a valid message type identifier, otherwise the corresponding MessageType.
     */
    public static @Nullable MessageType fromString(String string) {
        for (MessageType type : MessageType.values()) {
            if (type.getMessageIdentifier().equalsIgnoreCase(string)) {
                return type;
            }
        }
        return null;
    }
}
