package me.penguinx13.wautobroadcast;

import me.penguinx13.wapi.Managers.ConfigManager;
import me.penguinx13.wapi.Managers.MessageManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.List;
import java.util.Objects;

public final class WAutoBroadcast extends JavaPlugin {
    private ConfigManager configManager;
    @Override
    public void onEnable() {
        configManager = new ConfigManager(this);

        configManager.registerConfig("config.yml");
        configManager.registerConfig("messages.yml");

        CommandsExecutor executor = new CommandsExecutor();
        Objects.requireNonNull(getCommand("autobroadcast")).setExecutor(executor);
        Objects.requireNonNull(getCommand("wautobroadcast")).setExecutor(executor);

        AutoBroadcast();
        MessageManager.sendLog(this, "info", "WAutoBroadcast enabled successful!");
    }

    @Override
    public void onDisable() {
        MessageManager.sendLog(this, "info", "WAutoBroadcast disabled successful!");
    }

    private void AutoBroadcast() {
        List<String> messages = configManager.getConfig("messages.yml").getStringList("Messages");
        int interval = configManager.getConfig("config.yml").getInt( "Interval");

        new BukkitRunnable() {
            int currentIndex = 0;

            @Override
            public void run() {
                if (currentIndex >= messages.size()) {
                    currentIndex = 0;
                }
                String message = messages.get(currentIndex);
                sendMessageToAllPlayers(message);
                currentIndex++;
            }
        }.runTaskTimer(this, 0L, 20L * (long)interval);
    }

    private void sendMessageToAllPlayers(String message) {
        for (Player player : Bukkit.getOnlinePlayers()) {
            MessageManager.sendMessage(player, message);
        }
    }
}
