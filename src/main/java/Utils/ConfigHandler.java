package Utils;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;

public class ConfigHandler {
    private static final File dir = new File("plugins//CommandBinder//");
    private static final File messagesFile = new File("plugins//CommandBinder//Messages.yml");
    private static final File permissionsFile = new File("plugins//CommandBinder//PermissionSystem.yml");

    public static void createConfigs() {
        if (!dir.exists()) {
            dir.mkdir();
        }

        if (!messagesFile.exists()) {
            try {
                messagesFile.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        if (!permissionsFile.exists()) {
            try {
                permissionsFile.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        // Messages
        FileConfiguration msgCfg = YamlConfiguration.loadConfiguration(messagesFile);
        for (Messages msg : Messages.values()) {
            String configKey = msg.getConfigKey();
            if (configKey == null) {
                continue;
            }
            if (msgCfg.get(configKey) == null) {
                msgCfg.set(configKey, msg.getUnformattedMessage());
            }
        }
        try {
            msgCfg.save(messagesFile);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Permission-Commands
        FileConfiguration permCfg = YamlConfiguration.loadConfiguration(permissionsFile);
        for (PermissionCommands cmd : PermissionCommands.values()) {
            String configKey = cmd.getConfigKey();
            if (configKey == null) {
                continue;
            }
            if (permCfg.get(configKey) == null) {
                permCfg.set(configKey, cmd.Command);
            }
        }
        try {
            permCfg.save(permissionsFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void mapMessageSettings() {
        FileConfiguration cfg = YamlConfiguration.loadConfiguration(messagesFile);
        for (Messages msg : Messages.values()) {
            String configKey = msg.getConfigKey();
            if (configKey == null) {
                continue;
            }
            msg.setMessage(cfg.getString(configKey));
        }
    }

    public static void mapPermissionSettings() {
        FileConfiguration cfg = YamlConfiguration.loadConfiguration(permissionsFile);
        for (PermissionCommands cmd : PermissionCommands.values()) {
            String configKey = cmd.getConfigKey();
            if (configKey == null) {
                continue;
            }
            cmd.Command = cfg.getString(configKey);
        }
    }
}
