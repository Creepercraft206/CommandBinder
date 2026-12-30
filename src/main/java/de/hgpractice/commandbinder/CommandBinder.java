package de.hgpractice.commandbinder;

import Commands.CommandBinderCmd;
import Listeners.InventoryListener;
import Listeners.ItemInteractListener;
import Utils.ConfigHandler;
import org.bukkit.plugin.java.JavaPlugin;
import org.mariuszgromada.math.mxparser.License;

public final class CommandBinder extends JavaPlugin {

    private static CommandBinder instance;

    public static CommandBinder getInstance() {
        return instance;
    }

    private static ConfigHandler permsConfig;
    private static ConfigHandler messagesConfig;
    public static ConfigHandler getPermsConfig() {
        return permsConfig;
    }

    @Override
    public void onEnable() {
        System.out.println("\n   \u001B[36mCommandBinder \u001B[34mv." + getDescription().getVersion() + "\u001B[0m");
        System.out.println("   \u001B[37mAuthor: \u001B[34m" + getDescription().getAuthors().get(0) + "\u001B[0m\n");
        instance = this;

        License.iConfirmNonCommercialUse("Tim Bahlinger");

        // ------------------ Configs ------------------ //
        ConfigHandler.createConfigs();
        ConfigHandler.mapMessageSettings();
        ConfigHandler.mapPermissionSettings();
        // ------------------ Configs ------------------ //

        // ------------------ Commands ------------------ //
        getCommand("commandbinder").setExecutor(new CommandBinderCmd());
        getCommand("commandbinder").setTabCompleter(new CommandBinderCmd());
        // ------------------ Commands ------------------ //

        // ------------------ Listeners ------------------ //
        getServer().getPluginManager().registerEvents(new ItemInteractListener(), this);
        getServer().getPluginManager().registerEvents(new InventoryListener(), this);
        // ------------------ Listeners ------------------ //
    }

    @Override
    public void onDisable() {

    }
}
