package com.enderdevelopment.plugin.listeners;

import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class TheDecayListener implements Listener {

    private final Plugin plugin;

    public TheDecayListener(Plugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onEntityDamageByEntity(EntityDamageByEntityEvent event) {
        if (event.getDamager() instanceof Player) {
            Player player = (Player) event.getDamager();
            ItemStack item = player.getInventory().getItemInMainHand();
            if (item != null && item.hasItemMeta()) {
                ItemMeta meta = item.getItemMeta();
                if (meta != null && meta.getDisplayName().equals("The Decay")) {
                    if (event.getEntity() instanceof Player) {
                        Player target = (Player) event.getEntity();
                        target.addPotionEffect(new PotionEffect(PotionEffectType.WITHER, 20 * 15, 1));
                    }
                }
            }
        }
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        ItemStack item = player.getInventory().getItemInMainHand();
        if (item != null && item.hasItemMeta()) {
            ItemMeta meta = item.getItemMeta();
            if (meta != null && meta.getDisplayName().equals("The Decay")) {
                long lastUsed = meta.getPersistentDataContainer().get(new NamespacedKey(plugin, "decay_cooldown"), PersistentDataType.LONG);
                if (System.currentTimeMillis() - lastUsed >= 5000) {
                    player.setVelocity(player.getLocation().getDirection().multiply(5));
                    meta.getPersistentDataContainer().set(new NamespacedKey(plugin, "decay_cooldown"), PersistentDataType.LONG, System.currentTimeMillis());
                    item.setItemMeta(meta);
                }
            }
        }
    }

}