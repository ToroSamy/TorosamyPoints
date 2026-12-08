package net.torosamy.torosamyPoints;

import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyPoints.api.TorosamyPointsAPI;
import net.torosamy.torosamyPoints.api.TorosamyPointsHolder;
import net.torosamy.torosamyPoints.utils.CommandUtil;
import net.torosamy.torosamyPoints.utils.ConfigUtil;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class TorosamyPoints extends JavaPlugin {
    private static TorosamyPoints instance;

    @Override
    public void onEnable() {
        instance = this;
        ConfigUtil.initConfig();
        ConfigUtil.reloadConfig();

        CommandUtil.registerCommand();
        TorosamyPointsAPI.load();

        if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            new TorosamyPointsHolder().register();
        }

        Bukkit.getConsoleSender().sendMessage(MessageUtil.format("&b[服务器娘]&a插件 &eTorosamyPoints &a成功开启喵~"));
    }

    @Override
    public void onDisable() {
        instance = null;

        Bukkit.getConsoleSender().sendMessage(MessageUtil.format("&b[服务器娘]&c插件 &eTorosamyPoints &c成功关闭喵~"));
        Bukkit.getConsoleSender().sendMessage(MessageUtil.format("&b[服务器娘]&c作者 &eTorosamy|yweiyang"));
    }

    public static TorosamyPoints getInstance() {
        return instance;
    }
}
