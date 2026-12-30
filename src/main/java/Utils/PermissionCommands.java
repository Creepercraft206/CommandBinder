package Utils;

import javax.annotation.Nullable;

public enum PermissionCommands {
    ADD_PERM("Cmd-add-permission", "lp user %player% permission set %permission%"),
    REMOVE_PERM("Cmd-remove-permission", "lp user %player% permission unset %permission%");

    PermissionCommands(String configKey, String command) {
        this.configKey = configKey;
        this.Command = command;
    }

    private final String configKey;

    public @Nullable String getConfigKey() {
        return configKey;
    }

    public String Command;
}
