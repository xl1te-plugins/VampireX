package com.xl1te.vampirex;

import org.bstats.bukkit.Metrics;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.List;

public final class VampireX extends JavaPlugin implements Listener, CommandExecutor, TabCompleter {

    @Override
    public void onEnable() {
        int pluginId = 28854;
        Metrics metrics = new Metrics(this, pluginId);

        saveDefaultConfig();
        getCommand("vampirex").setExecutor(this);
        getCommand("vampirex").setTabCompleter(this);
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("VampireX plugin enabled!");
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> completions = new ArrayList<>();
        if (args.length == 1) {
            if (sender.hasPermission("vampirex.admin")) {
                if ("reload".startsWith(args[0].toLowerCase())) {
                    completions.add("reload");
                }
            }
        }
        return completions;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length > 0 && args[0].equalsIgnoreCase("reload")) {
            if (!sender.hasPermission("vampirex.admin")) {
                sender.sendMessage(ChatColor.RED + "You do not have permission to use this command.");
                return true;
            }

            reloadConfig();
            sender.sendMessage(ChatColor.GREEN + "[VampireX] Configuration reloaded successfully!");
            return true;
        }

        sender.sendMessage(ChatColor.RED + "Usage: /vampirex reload");
        return true;
    }

    @EventHandler
    public void onEntityDeath(EntityDeathEvent event) {
        if (event.getEntity().getKiller() != null) {
            Player killer = event.getEntity().getKiller();

            if (killer.hasPermission("vampirex.use")) {
                double healAmount;

                if (getConfig().getBoolean("custom-heal-amounts", true)) {
                    String entityType = event.getEntityType().name();
                    healAmount = getConfig().getDouble("entity-heal-amounts." + entityType,
                            getConfig().getDouble("heal-amount", 2.0));
                } else {
                    healAmount = getConfig().getDouble("heal-amount", 2.0);
                }

                double maxHealth = killer.getMaxHealth();
                double currentHealth = killer.getHealth();

                if (currentHealth < maxHealth) {
                    double newHealth = Math.min(currentHealth + healAmount, maxHealth);
                    killer.setHealth(newHealth);

                    if (getConfig().getBoolean("send-message", true)) {
                        String message = getConfig().getString("heal-message",
                                "&cYou drank the blood of your victim and felt rejuvenated!");
                        killer.sendMessage(ChatColor.translateAlternateColorCodes('&', message));
                    }
                }
            }
        }
    }
}