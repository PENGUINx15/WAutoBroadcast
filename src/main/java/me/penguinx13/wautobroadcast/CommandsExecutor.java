package me.penguinx13.wautobroadcast;

import me.penguinx13.wapi.Managers.MessageManager;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.CommandExecutor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class CommandsExecutor implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, String[] args) {
        if(args[0].equalsIgnoreCase("reload")){
            if(sender.hasPermission("wautobroadcast.reload")){
                Bukkit.getPluginManager().disablePlugin(Objects.requireNonNull(Bukkit.getPluginManager().getPlugin("WAutoBroadcast")));
                Bukkit.getPluginManager().enablePlugin(Objects.requireNonNull(Bukkit.getPluginManager().getPlugin("WAutoBroadcast")));
                MessageManager.sendMessage((Player) sender, "{message} &aPlugin reload successful!");
            }
        }
        return false;
    }
}
