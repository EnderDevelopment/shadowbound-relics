package com.enderdevelopment.plugin.items;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;

public class TheDecay {

    private final Plugin plugin;

    public TheDecay(Plugin plugin) {
        this.plugin = plugin;
    }

    public ItemStack createTheDecay() {
        ItemStack item = new ItemStack(Material.DIAMOND_SWORD);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName("The Decay");
            meta.addEnchant(Enchantment.getByKey(NamespacedKey.minecraft("sharpness")), 5, true);
            meta.getPersistentDataContainer().set(new NamespacedKey(plugin, "decay_cooldown"), PersistentDataType.LONG, 0L);
            item.setItemMeta(meta);
        }
        return item;
    }

}