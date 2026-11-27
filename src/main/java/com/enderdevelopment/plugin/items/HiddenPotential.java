package com.enderdevelopment.plugin.items;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;

public class HiddenPotential {

    private final Plugin plugin;

    public HiddenPotential(Plugin plugin) {
        this.plugin = plugin;
    }

    public ItemStack createHiddenPotential() {
        ItemStack item = new ItemStack(Material.ROSE_BUSH);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName("Hidden Potential");
            meta.getPersistentDataContainer().set(new NamespacedKey(plugin, "hidden_potential_mode"), PersistentDataType.INTEGER, 0);
            item.setItemMeta(meta);
        }
        return item;
    }

}