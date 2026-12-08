package net.torosamy.torosamyPoints.commands;

import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyPoints.api.TorosamyPointsAPI;
import net.torosamy.torosamyPoints.data.Userdata;
import net.torosamy.torosamyPoints.utils.ConfigUtil;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.incendo.cloud.annotations.Argument;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;
import org.incendo.cloud.annotations.Permission;
import org.incendo.cloud.annotations.suggestion.Suggestions;
import org.incendo.cloud.context.CommandContext;
import org.incendo.cloud.context.CommandInput;

import java.util.List;

public class NormalCommand {
    @Command(value = "points reload")
    @Permission("torosamyPoints.reload")
    @CommandDescription("重载TorosamyPoints配置文件")
    public void reloadConfig(CommandSender sender) {
        ConfigUtil.reloadConfig();

        TorosamyPointsAPI.load();

        sender.sendMessage(MessageUtil.format(ConfigUtil.langConfig.reloadMessage));
    }
    @Command(value = "points look")
    @Permission("torosamypoints.look")
    @CommandDescription("查看自己的点券")
    public void lookPoints(Player sender) {
        lookPoints(sender, sender.getName());
    }

    @Command(value = "points look <player>")
    @Permission("torosamypoints.look.other")
    @CommandDescription("查看玩家的点券")
    public void lookPoints(CommandSender sender, @Argument(value = "player", suggestions = "userdata")String playerName) {
        int points = TorosamyPointsAPI.getUserdata(playerName).getPoints();

        sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.lookupPoints
                .replace("%amount%",TorosamyPointsAPI.format(points))
                .replace("%player_name%", playerName)
        ));
    }

    @Command(value = "points give <player> <amount>")
    @Permission("torosamypoints.give")
    @CommandDescription("给予玩家的点券")
    public void givePoints(CommandSender sender, @Argument(value = "player", suggestions = "userdata")String playerName, @Argument("amount")int amount) {
        Userdata userdata = TorosamyPointsAPI.getUserdata(playerName);

        userdata.setPoints(userdata.getPoints() + amount);

        int newPoint = userdata.getPoints();

        sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.economyGive
                .replace("%amount%", TorosamyPointsAPI.format(amount))
                .replace("%player_name%", playerName)
                .replace("%now_amount%", TorosamyPointsAPI.format(newPoint))
        ));

        if (!sender.getName().equals(playerName)) {
            Player player = Bukkit.getPlayer(playerName);

            if (player != null && player.isOnline()) {
                player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.economyBeenGive
                        .replace("%amount%", TorosamyPointsAPI.format(amount))
                        .replace("%now_amount%", TorosamyPointsAPI.format(newPoint))
                ));
            }
        }

        TorosamyPointsAPI.save();
    }


    @Command(value = "points take <player> <amount>")
    @Permission("torosamypoints.take")
    @CommandDescription("扣除玩家的点券")
    public void takePoints(CommandSender sender, @Argument(value = "player", suggestions = "userdata")String playerName, @Argument("amount")int amount) {
        Userdata userdata = TorosamyPointsAPI.getUserdata(playerName);

        int oldPoints = userdata.getPoints();

        if (oldPoints < amount) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.economyMinLimit.replace("%player_name%", playerName)));
            return;
        }

        userdata.setPoints(userdata.getPoints() - amount);

        int newPoints = userdata.getPoints();

        sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.economyTake
                .replace("%amount%", TorosamyPointsAPI.format(amount))
                .replace("%player_name%", playerName)
                .replace("%now_amount%", TorosamyPointsAPI.format(newPoints))
        ));

        if (!sender.getName().equals(playerName)) {
            Player player = Bukkit.getPlayer(playerName);

            if (player != null && player.isOnline()) {
                player.sendMessage(MessageUtil.component(ConfigUtil.langConfig.economyBeenTake
                        .replace("%amount%", TorosamyPointsAPI.format(amount))
                        .replace("%now_amount%", TorosamyPointsAPI.format(newPoints))
                ));
            }
        }

        TorosamyPointsAPI.save();
    }


    @Command(value = "points help")
    @Permission("torosamypoints.help")
    @CommandDescription("查看帮助")
    public void help(CommandSender sender) {
        ConfigUtil.langConfig.help.forEach(
                it-> sender.sendMessage(MessageUtil.component(it))
        );
    }

    @Suggestions("userdata")
    public List<String> suggestOnlinePlayers(CommandContext<CommandSender> context, CommandInput input) {
        return TorosamyPointsAPI.getUserdataNames();
    }
}
