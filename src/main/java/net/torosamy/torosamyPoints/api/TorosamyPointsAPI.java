package net.torosamy.torosamyPoints.api;

import net.torosamy.torosamyCore.config.ConfigFile;
import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyPoints.TorosamyPoints;
import net.torosamy.torosamyPoints.data.Userdata;
import net.torosamy.torosamyPoints.utils.ConfigUtil;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

public class TorosamyPointsAPI {
    private static final ConcurrentHashMap<String, Userdata> USERDATA = new ConcurrentHashMap<>();

    public static Userdata getUserdata(String playerName) {
        return USERDATA.computeIfAbsent(playerName, Userdata::new);
    }

    public static void load() {
        USERDATA.clear();

        YamlConfiguration dataFile = new ConfigFile(TorosamyPoints.getInstance(), "data.yml").getConfig(false);

        for (String name : dataFile.getKeys(false)) {
            int points = dataFile.getInt(name, 0);
            USERDATA.put(name, new Userdata(name, points));
        }

        Bukkit.getConsoleSender().sendMessage(MessageUtil.format(ConfigUtil.langConfig.loadUserdataMessage.replace("%amount%", String.valueOf(USERDATA.size()))));
    }

    public static void save() {
        ConfigFile configFile = new ConfigFile(TorosamyPoints.getInstance(), "data.yml");


        YamlConfiguration dataFile = new YamlConfiguration();
        USERDATA.forEach((name, data) -> dataFile.set(name, data.getPoints()));

        try {
            dataFile.save(configFile.getFile(false));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String format(int amount) {
        return String.format(Locale.US, "%,d", amount);
    }

    public static List<String> getUserdataNames() {
        return List.copyOf(USERDATA.keySet());
    }
}
