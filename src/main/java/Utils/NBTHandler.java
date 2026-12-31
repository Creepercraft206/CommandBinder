package Utils;

import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import javax.annotation.Nullable;
import java.util.ArrayList;

public class NBTHandler {

    private final String commandPrefix = "cbcmd";
    private final String oneTimeUseIdentifier = "cbotu";
    private final String confirmIdentifier = "cbconfirm";
    private final String cooldownIdentifier = "cbcooldown";
    private final String cooldownStartIdentifier = "cbcooldown_start";
    private final String permissionPrefix = "cbperm";
    private final String messagePrefix = "cbmsg-";

    private final ItemStack item;

    /**
     * Creates a new NBTHandler that manages the stored CommandBinder data inside an item like commands, permissions, states and messages.
     * @param item The item to manage.
     */
    public NBTHandler(ItemStack item) {
        this.item = item;
    }

    // ------------------- Commands ------------------- //

    /**
     * Adds a command to the item. (NBT-Key: {@code cbcmd<id>})
     * @param cmd The command to add.
     */
    public void addCommand(String cmd) {
        ItemMeta itemMeta = this.item.getItemMeta();
        if (itemMeta != null) {
            itemMeta.getPersistentDataContainer().set(NamespacedKey.minecraft(this.commandPrefix + getHighestId()), PersistentDataType.STRING, cmd);
            this.item.setItemMeta(itemMeta);
        }
    }

    /**
     * Removes a command from the item by its ID. (NBT-Key: {@code cbcmd<id>})
     * @param id The ID of the command to remove.
     */
    public void removeCommand(int id) {
        ItemMeta itemMeta = this.item.getItemMeta();
        if (itemMeta != null) {
            ArrayList<String> cmds = getCmdArray();
            if (!cmds.isEmpty() && id > 0 && id <= cmds.size()) {
                // Remove the command from the array
                cmds.remove(id-1);
                // Cascading commands down to removed id, then remove last element.
                for (int i = id; i <= cmds.size(); i++) {
                    itemMeta.getPersistentDataContainer().set(NamespacedKey.minecraft(this.commandPrefix + i), PersistentDataType.STRING, cmds.get(i-1));
                }
                itemMeta.getPersistentDataContainer().remove(NamespacedKey.minecraft(this.commandPrefix + (cmds.size() + 1)));

                this.item.setItemMeta(itemMeta);
            }
        }
    }

    /**
     * Inserts a command at a specific position in the item. (NBT-Key: {@code cbcmd<id>})
     * @param id The position at which to insert the command.
     * @param cmd The command to insert.
     */
    public void insertCommand(int id, String cmd) {
        ItemMeta itemMeta = this.item.getItemMeta();
        if (itemMeta != null) {
            ArrayList<String> cmds = getCmdArray();
            // Iterate downwards and increase id by 1 for each command
            for (int i = cmds.size() - 1; i >= id; i--) {
                itemMeta.getPersistentDataContainer().set(NamespacedKey.minecraft(this.commandPrefix + (i + 2)), PersistentDataType.STRING, cmds.get(i));
            }
            // Insert the command at the new empty position
            itemMeta.getPersistentDataContainer().set(NamespacedKey.minecraft(this.commandPrefix + (id + 1)), PersistentDataType.STRING, cmd);
            this.item.setItemMeta(itemMeta);
        }
    }

    /**
     * Overrides a command at a specific position in the item. (NBT-Key: {@code cbcmd<id>})
     * @param id The position at which to set the command.
     * @param cmd The command to set.
     */
    public void setCommand(int id, String cmd) {
        ItemMeta itemMeta = this.item.getItemMeta();
        if (itemMeta != null) {
            // Simply replace the command with the new one
            itemMeta.getPersistentDataContainer().set(NamespacedKey.minecraft(this.commandPrefix + id), PersistentDataType.STRING, cmd);
            this.item.setItemMeta(itemMeta);
        }
    }

    /**
     * @return the highest stored command ID in the item.
     */
    public int getHighestId() {
        ItemMeta itemMeta = this.item.getItemMeta();
        if (itemMeta != null) {
            int id = 1;
            // Check NBT-Keys until cbcmd<id> is not found, then return the id
            while (itemMeta.getPersistentDataContainer().has(NamespacedKey.minecraft(this.commandPrefix + id), PersistentDataType.STRING)) {
                id++;
            }
            return id;
        }
        return 0;
    }

    /**
     * Gets a command by its ID. (NBT-Key: {@code cbcmd<id>})
     * @param id The ID of the command to get.
     * @return The command at the specified ID, or null if not found.
     */
    public String getCommand(int id) {
        ItemMeta itemMeta = this.item.getItemMeta();
        if (itemMeta != null) {
            return itemMeta.getPersistentDataContainer().get(NamespacedKey.minecraft(this.commandPrefix + id), PersistentDataType.STRING);
        }
        return null;
    }
    /**
     * Gets all commands in the item.
     * @return A list of all commands in the item.
     */
    public ArrayList<String> getCmdArray() {
        ArrayList<String> cmds = new ArrayList<>();
        ItemMeta itemMeta = this.item.getItemMeta();
        if (itemMeta != null) {
            int id = 1;
            while (itemMeta.getPersistentDataContainer().has(NamespacedKey.minecraft(this.commandPrefix + id), PersistentDataType.STRING)) {
                cmds.add(itemMeta.getPersistentDataContainer().get(NamespacedKey.minecraft(this.commandPrefix + id), PersistentDataType.STRING));
                id++;
            }
            return cmds;
        }
        return new ArrayList<>();
    }
    // ------------------- Commands ------------------- //


    // ------------------- Options ------------------- //

    /**
     * Sets the one-time-use state of the item.
     * @param state If the item should be one-time-use.
     */
    public void setOneTimeUseState(boolean state) {
        ItemMeta itemMeta = this.item.getItemMeta();
        if (itemMeta != null) {
            //
            // TODO: Check if migration from INT to BOOLEAN breaks anything on existing items. (why tf did I choose INT? :sob:)
            //
            itemMeta.getPersistentDataContainer().set(NamespacedKey.minecraft(this.oneTimeUseIdentifier), PersistentDataType.INTEGER, state ? 1 : 0);
            item.setItemMeta(itemMeta);
        }
    }

    /**
     * Sets the confirm-state of the item.
     * @param state If a confirmation should be required on execution of the item.
     */
    public void setConfirmState(boolean state) {
        ItemMeta itemMeta = this.item.getItemMeta();
        if (itemMeta != null) {
            //
            // TODO: Same for here. WHY INT??
            //
            itemMeta.getPersistentDataContainer().set(NamespacedKey.minecraft(this.confirmIdentifier), PersistentDataType.INTEGER, state ? 1 : 0);
            item.setItemMeta(itemMeta);
        }
    }

    /**
     * Gets the one-time-use state of the item.
     * @return If the item is one-time-use.
     */
    public boolean getOneTimeUseState() {
        ItemMeta itemMeta = this.item.getItemMeta();
        if (itemMeta != null) {
            var oneTimeUseState = itemMeta.getPersistentDataContainer().get(NamespacedKey.minecraft(this.oneTimeUseIdentifier), PersistentDataType.INTEGER);
            return oneTimeUseState != null && oneTimeUseState == 1;
        }
        return false;
    }

    /**
     * Gets the confirm-state of the item.
     * @return If a confirmation is required on execution of the item.
     */
    public boolean getConfirmState() {
        ItemMeta itemMeta = this.item.getItemMeta();
        if (itemMeta != null) {
            var confirmState = itemMeta.getPersistentDataContainer().get(NamespacedKey.minecraft(this.confirmIdentifier), PersistentDataType.INTEGER);
            return confirmState != null && confirmState == 1;
        }
        return false;
    }

    /**
     * Registers a cooldown for the item.
     * @param cooldown The cooldown in seconds.
     */
    public void setCooldown(double cooldown) {
        ItemMeta itemMeta = this.item.getItemMeta();
        if (itemMeta != null) {
            itemMeta.getPersistentDataContainer().set(NamespacedKey.minecraft(this.cooldownIdentifier), PersistentDataType.DOUBLE, cooldown);
            item.setItemMeta(itemMeta);
        }
    }

    /**
     * Removes the cooldown from the item.
     */
    public void removeCooldown() {
        ItemMeta itemMeta = this.item.getItemMeta();
        if (itemMeta != null) {
            // Remove cbcooldown and cbcooldown_start if it exists
            if (itemMeta.getPersistentDataContainer().has(NamespacedKey.minecraft(this.cooldownIdentifier), PersistentDataType.DOUBLE)) {
                itemMeta.getPersistentDataContainer().remove(NamespacedKey.minecraft(this.cooldownIdentifier));
                itemMeta.getPersistentDataContainer().remove(NamespacedKey.minecraft(this.cooldownStartIdentifier));
                item.setItemMeta(itemMeta);
            }
        }
    }

    /**
     * Starts the cooldown for the item if one was registered.
     */
    public void startCooldown() {
        ItemMeta itemMeta = this.item.getItemMeta();
        if (itemMeta != null) {
            if (itemMeta.getPersistentDataContainer().has(NamespacedKey.minecraft(this.cooldownIdentifier), PersistentDataType.DOUBLE)) {
                itemMeta.getPersistentDataContainer().set(NamespacedKey.minecraft(this.cooldownStartIdentifier), PersistentDataType.LONG, System.currentTimeMillis());
                item.setItemMeta(itemMeta);
            }
        }
    }

    /**
     * Checks if the item is on cooldown or even has one.
     * @return If the item has a cooldown registered and running.
     */
    public boolean isOnCooldown() {
        ItemMeta itemMeta = this.item.getItemMeta();
        if (itemMeta != null) {
            var cooldown = itemMeta.getPersistentDataContainer().get(NamespacedKey.minecraft(this.cooldownIdentifier), PersistentDataType.DOUBLE);
            var startTime = itemMeta.getPersistentDataContainer().get(NamespacedKey.minecraft(this.cooldownStartIdentifier), PersistentDataType.LONG);
            if (cooldown != null && startTime != null) {
                // startTime contains the old System.currentTimeMillis() value from the start.
                // Check if the diff is smaller than the cooldown in millis.
                return System.currentTimeMillis() - startTime < cooldown * 1000;
            }
        }
        return false;
    }

    /**
     * Gets the remaining cooldown in seconds.
     * @return The remaining cooldown in seconds, or 0 if no cooldown is active or registered.
     */
    public double getRemainingCooldown() {
        ItemMeta itemMeta = this.item.getItemMeta();
        if (itemMeta != null) {
            var cooldown = itemMeta.getPersistentDataContainer().get(NamespacedKey.minecraft(this.cooldownIdentifier), PersistentDataType.DOUBLE);
            var startTime = itemMeta.getPersistentDataContainer().get(NamespacedKey.minecraft(this.cooldownStartIdentifier), PersistentDataType.LONG);
            if (cooldown != null && startTime != null) {
                return Math.max(0, (startTime + (cooldown * 1000)) - System.currentTimeMillis()) / 1000.0;
            }
        }
        return 0;
    }
    // ------------------- Options ------------------- //

    // ------------------ Permissions ------------------ //

    /**
     * Adds a permission to the item. (NBT-Key: {@code cbperm<id>})
     * @param permission The permission to add.
     */
    public void addPermission(String permission) {
        ItemMeta itemMeta = this.item.getItemMeta();
        if (itemMeta != null) {
            itemMeta.getPersistentDataContainer().set(NamespacedKey.minecraft(this.permissionPrefix + getHighestPermId()), PersistentDataType.STRING, permission);
            this.item.setItemMeta(itemMeta);
        }
    }

    /**
     * Removes a permission from the item. (NBT-Key: {@code cbperm<id>})
     * @param permission The permission to remove.
     * @return {@code true} if the permission was removed, otherwise {@code false}.
     */
    public boolean removePermission(String permission) {
        ItemMeta itemMeta = this.item.getItemMeta();
        if (itemMeta != null) {
            ArrayList<String> perms = getPermArray();
            if (perms.contains(permission)) {
                int id = perms.indexOf(permission) + 1;
                perms.remove(permission);
                // Cascading logic like with commands.
                for (int i = id; i < perms.size(); i++) {
                    itemMeta.getPersistentDataContainer().set(NamespacedKey.minecraft(this.permissionPrefix + i), PersistentDataType.STRING, perms.get(i + 1));
                }
                itemMeta.getPersistentDataContainer().remove(NamespacedKey.minecraft(this.permissionPrefix + perms.size()));

                item.setItemMeta(itemMeta);
                return true;
            }
        }
        return false;
    }

    /**
     * Gets a permission by its ID. (NBT-Key: {@code cbperm<id>})
     * @param id The ID of the permission to get.
     * @return The permission, or {@code null} if it doesn't exist.
     */
    public String getPermission(int id) {
        ItemMeta itemMeta = this.item.getItemMeta();
        if (itemMeta != null) {
            return itemMeta.getPersistentDataContainer().get(NamespacedKey.minecraft(this.permissionPrefix + id), PersistentDataType.STRING);
        }
        return null;
    }

    /**
     * @return The highest ID of the added permissions of the item.
     */
    public int getHighestPermId() {
        ItemMeta itemMeta = this.item.getItemMeta();
        if (itemMeta != null) {
            int id = 1;
            while (itemMeta.getPersistentDataContainer().has(NamespacedKey.minecraft(this.permissionPrefix + id), PersistentDataType.STRING)) {
                id++;
            }
            return id;
        }
        return 0;
    }

    /**
     * Gets all permissions in the item.
     * @return A list of all permissions in the item.
     */
    public ArrayList<String> getPermArray() {
        ArrayList<String> perms = new ArrayList<>();
        ItemMeta itemMeta = this.item.getItemMeta();
        if (itemMeta != null) {
            int id = 1;
            while (itemMeta.getPersistentDataContainer().has(NamespacedKey.minecraft(this.permissionPrefix + id), PersistentDataType.STRING)) {
                perms.add(itemMeta.getPersistentDataContainer().get(NamespacedKey.minecraft(this.permissionPrefix + id), PersistentDataType.STRING));
                id++;
            }
            return perms;
        }
        return null;
    }
    // ------------------ Permissions ------------------ //

    // ------------------- Messages ------------------- //
    /**
     * Sets a item-specific message for the given message type. (NBT-Key: {@code cbmsg-<messageType>})
     * @param messageType The message type to set the message for.
     * @param message The message to set.
     */
    public void setMessage(MessageType messageType, String message) {
        ItemMeta itemMeta = this.item.getItemMeta();
        if (itemMeta != null) {
            itemMeta.getPersistentDataContainer().set(NamespacedKey.minecraft(this.messagePrefix + messageType.getMessageIdentifier()), PersistentDataType.STRING, message);
            this.item.setItemMeta(itemMeta);
        }
    }

    /**
     * Resets a item-specific message to the default value.
     * @param messageType The message type to reset the message for.
     */
    public void resetMessage(MessageType messageType) {
        ItemMeta itemMeta = this.item.getItemMeta();
        if (itemMeta != null) {
            if (itemMeta.getPersistentDataContainer().has(NamespacedKey.minecraft(this.messagePrefix + messageType.getMessageIdentifier()), PersistentDataType.STRING)) {
                itemMeta.getPersistentDataContainer().remove(NamespacedKey.minecraft(this.messagePrefix + messageType.getMessageIdentifier()));
                this.item.setItemMeta(itemMeta);
            }
        }
    }

    /**
     * Gets a item-specific message for the given message type. If no message is set, the default value from the config will be returned.
     * @param messageType The message type to get the message for.
     * @return The message for the given message type.
     */
    public @Nullable String getMessage(MessageType messageType) {
        ItemMeta itemMeta = this.item.getItemMeta();
        if (itemMeta != null) {
            String message = itemMeta.getPersistentDataContainer().get(NamespacedKey.minecraft(this.messagePrefix + messageType.getMessageIdentifier()), PersistentDataType.STRING);
            if (message != null) {
                return message.isEmpty() ? null : message;
            }

            return switch (messageType) {
                case CMD_ADDED -> Messages.CMD_ADDED.getMessage();
                case CMD_REMOVED -> Messages.CMD_REMOVED.getMessage();
                case CMD_INSERTED -> Messages.CMD_INSERTED.getMessage();
                case CMD_SET -> Messages.CMD_SET.getMessage();
                case ONE_TIME_USE_TRUE -> Messages.ONE_TIME_USE_TRUE.getMessage();
                case ONE_TIME_USE_FALSE -> Messages.ONE_TIME_USE_FALSE.getMessage();
                case CONFIRM_TRUE -> Messages.CONFIRM_TRUE.getMessage();
                case CONFIRM_FALSE -> Messages.CONFIRM_FALSE.getMessage();
                case ON_COOLDOWN -> Messages.ON_COOLDOWN.getMessage().replace("%remaining%", String.valueOf(getRemainingCooldown()));
                case COOLDOWN_SET -> Messages.COOLDOWN_SET.getMessage();
                case COOLDOWN_REMOVED -> Messages.COOLDOWN_REMOVED.getMessage();
                case NO_PERMS -> Messages.NO_PERMS.getMessage();
            };
        }
        return null;
    }
    // ------------------- Messages ------------------- //
}
