package com.raghavgaur.boostingPad;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.util.Vector;

public class BoostingPad extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
        getLogger().info("BoostingPad Enabled");
    }

    @EventHandler
    public void onPlayerMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();
        Material block = player.getLocation().getBlock().getType();

        if (block == Material.WHITE_CARPET) {
            Vector direction = player.getLocation().getDirection().normalize();
            direction.setY(0.3); // small vertical lift
            direction.multiply(50); // adjust this to change boost strength

            player.setVelocity(direction);
        }
    }
}

