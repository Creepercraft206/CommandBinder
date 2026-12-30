package Listeners;

import Utils.CommandBuilder;
import Utils.Messages;
import Utils.NBTHandler;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public class InventoryListener implements Listener {

    @EventHandler
    private void onClick(InventoryClickEvent e) {
        if (e.getView().getTitle().equals(Messages.CONFIRM_INV_TITLE.getMessage())) {
            if (e.getCurrentItem() == null || e.getCurrentItem().getItemMeta() == null) {
                return;
            }

            ItemMeta clickedItemMeta = e.getCurrentItem().getItemMeta();
            String cbItemId = clickedItemMeta.getPersistentDataContainer().get(NamespacedKey.minecraft("cb-item-id"), PersistentDataType.STRING);

            if (cbItemId != null) {
                Player p = (Player) e.getWhoClicked();
                e.setCancelled(true);
                if (cbItemId.equals("glass_pane")) {
                    return;
                }

                // Close if confirm=false was clicked or before confirm=true
                p.closeInventory();

                if (cbItemId.equals("confirmTrue")) {
                    ItemStack item = p.getInventory().getItemInMainHand();
                    NBTHandler nbtHandler = new NBTHandler(item);
                    CommandBuilder builder = new CommandBuilder(p, nbtHandler.getCmdArray(), nbtHandler.getPermArray());
                    if (nbtHandler.getOneTimeUseState()) {
                        item.setAmount(item.getAmount() - 1);
                    }
                    builder.startCmds();
                }
            }
        }
    }
}
