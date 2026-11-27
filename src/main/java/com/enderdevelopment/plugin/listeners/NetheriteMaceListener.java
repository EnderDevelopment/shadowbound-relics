package com.enderdevelopment.plugin.listeners;

import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class NetheriteMaceListener implements Listener {

    private final Plugin plugin;

    public NetheriteMaceListener(Plugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onEntityDamageByEntity(EntityDamageByEntityEvent event) {
        if (event.getDamager() instanceof Player) {
            Player player = (Player) event.getDamager();
            ItemStack item = player.getInventory().getItemInMainHand();
            if (item != null && item.hasItemMeta()) {
                ItemMeta meta = item.getItemMeta();
                if (meta != null && meta.getDisplayName().equals("Netherite Mace")) {
                    player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 20 * 3, 1));
                }
            }
        }
    }

    @EventHandler
    public void onPlayerMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();
        ItemStack item = player.getInventory().getItemInMainHand();
        if (item != null && item.hasItemMeta()) {
            ItemMeta meta = item.getItemMeta();
            if (meta != null && meta.getDisplayName().equals("Netherite Mace")) {
                player.setWalkSpeed(0.2f + 0.04f); // +20% movement speed
                player.setFallDistance(Math.max(player.getFallDistance() - 10, 0)); // +10 blocks safe-fall distance
            }
        }
    }

    @EventHandler
    public void onPlayerToggleSneak(PlayerToggleSneakEvent event) {
        Player player = event.getPlayer();
        ItemStack item = player.getInventory().getItemInMainHand();
        if (item != null && item.hasItemMeta()) {
            ItemMeta meta = item.getItemMeta();
            if (meta != null && meta.getDisplayName().equals("Netherite Mace")) {
                if (player.isSneaking() && player.isOnGround()) {
                    long lastUsed = meta.getPersistentDataContainer().get(new NamespacedKey(plugin, "mace_cooldown"), PersistentDataType.LONG);
                    if (System.currentTimeMillis() - lastUsed >= 5000) {
                        player.teleport(player.getLocation().add(player.getLocation().getDirection().multiply(5)));
                        meta.getPersistentDataContainer().set(new NamespacedKey(plugin, "mace_cooldown"), PersistentDataType.LONG, System.currentTimeMillis());
                        item.setItemMeta(meta);
                    }
                }
            }
        }
    }

}