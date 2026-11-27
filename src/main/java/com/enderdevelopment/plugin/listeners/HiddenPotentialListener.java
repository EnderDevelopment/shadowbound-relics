package com.enderdevelopment.plugin.listeners;

import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;

public class HiddenPotentialListener implements Listener {

    private final Plugin plugin;

    public HiddenPotentialListener(Plugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        ItemStack item = player.getInventory().getItemInMainHand();
        if (item != null && item.hasItemMeta()) {
            ItemMeta meta = item.getItemMeta();
            if (meta != null && meta.getPersistentDataContainer().has(new NamespacedKey(plugin, "hidden_potential_mode"), PersistentDataType.INTEGER)) {
                int mode = meta.getPersistentDataContainer().get(new NamespacedKey(plugin, "hidden_potential_mode"), PersistentDataType.INTEGER);
                mode = (mode + 1) % 3;
                meta.getPersistentDataContainer().set(new NamespacedKey(plugin, "hidden_potential_mode"), PersistentDataType.INTEGER, mode);
                item.setItemMeta(meta);
                applyInvisibility(player, mode);
            }
        }
    }

    private void applyInvisibility(Player player, int mode) {
        switch (mode) {
            case 0:
                player.setInvisible(false);
                break;
            case 1:
                player.setInvisible(true);
                break;
            case 2:
                player.setInvisible(true);
                // Additional logic for armor and tools invisibility
                break;
        }
    }

}