package com.enderdevelopment.plugin;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.plugin.java.JavaPlugin;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

public final class Main extends JavaPlugin implements Listener {

    private boolean trackingEnabled = false;

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
        getCommand("trackinvis").setExecutor((sender, command, label, args) -> {
            if (sender instanceof Player) {
                trackingEnabled = !trackingEnabled;
                sender.sendMessage(Component.text("Invisibility kill tracking " + (trackingEnabled ? "enabled" : "disabled")).color(NamedTextColor.GREEN));
            }
            return true;
        });
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        if (trackingEnabled) {
            Player killer = event.getEntity().getKiller();
            if (killer != null && killer.hasPotionEffect(org.bukkit.potion.PotionEffectType.INVISIBILITY)) {
                Player victim = event.getEntity();
                Bukkit.broadcast(Component.text(killer.getName() + " killed " + victim.getName() + " while invisible!").color(NamedTextColor.RED));
            }
        }
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}