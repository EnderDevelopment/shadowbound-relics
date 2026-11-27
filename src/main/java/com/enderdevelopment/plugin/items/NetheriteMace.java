package com.enderdevelopment.plugin.items;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;

public class NetheriteMace {

    private final Plugin plugin;

    public NetheriteMace(Plugin plugin) {
        this.plugin = plugin;
    }

    public ItemStack createNetheriteMace() {
        ItemStack item = new ItemStack(Material.NETHERITE_AXE);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName("Netherite Mace");
            meta.getPersistentDataContainer().set(new NamespacedKey(plugin, "mace_cooldown"), PersistentDataType.LONG, 0L);
            item.setItemMeta(meta);
        }
        return item;
    }

}