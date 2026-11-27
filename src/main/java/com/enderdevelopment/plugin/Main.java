package com.enderdevelopment.plugin;

import com.enderdevelopment.plugin.items.HiddenPotential;
import com.enderdevelopment.plugin.items.NetheriteMace;
import com.enderdevelopment.plugin.items.TheDecay;
import com.enderdevelopment.plugin.listeners.HiddenPotentialListener;
import com.enderdevelopment.plugin.listeners.NetheriteMaceListener;
import com.enderdevelopment.plugin.listeners.TheDecayListener;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {

    @Override
    public void onEnable() {
        getCommand("givehiddenpotential").setExecutor((sender, command, label, args) -> {
            if (sender instanceof Player) {
                Player player = (Player) sender;
                player.getInventory().addItem(new HiddenPotential(this).createHiddenPotential());
                return true;
            }
            return false;
        });
        getCommand("givedecay").setExecutor((sender, command, label, args) -> {
            if (sender instanceof Player) {
                Player player = (Player) sender;
                player.getInventory().addItem(new TheDecay(this).createTheDecay());
                return true;
            }
            return false;
        });
        getCommand("givemace").setExecutor((sender, command, label, args) -> {
            if (sender instanceof Player) {
                Player player = (Player) sender;
                player.getInventory().addItem(new NetheriteMace(this).createNetheriteMace());
                return true;
            }
            return false;
        });
        getServer().getPluginManager().registerEvents(new HiddenPotentialListener(this), this);
        getServer().getPluginManager().registerEvents(new TheDecayListener(this), this);
        getServer().getPluginManager().registerEvents(new NetheriteMaceListener(this), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

}