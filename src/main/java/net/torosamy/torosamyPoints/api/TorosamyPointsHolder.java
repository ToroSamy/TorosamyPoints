package net.torosamy.torosamyPoints.api;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import net.torosamy.torosamyPoints.TorosamyPoints;
import net.torosamy.torosamyPoints.data.Userdata;
import org.bukkit.OfflinePlayer;
import org.jspecify.annotations.NonNull;

public class TorosamyPointsHolder extends PlaceholderExpansion {
    @Override
    public String getIdentifier() {
        return "playerpoints";
    }

    @Override
    public String getAuthor() {
        return "Torosamy";
    }

    @Override
    public String getVersion() {
        return TorosamyPoints.getInstance().getDescription().getVersion();
    }

    @Override
    public boolean persist() {
        return true;
    }

    @Override
    public String onRequest(OfflinePlayer player, @NonNull String params) {
        if (params.isEmpty()) {
            return null;
        }

        if (params.startsWith("points_formatted_for_")) {
            String targetName = params.substring("points_formatted_for_".length());

            Userdata account = TorosamyPointsAPI.getUserdata(targetName);

            return TorosamyPointsAPI.format(account.getPoints());
        }

        if (params.startsWith("points_for_")) {
            String targetName = params.substring("points_for_".length());

            Userdata account = TorosamyPointsAPI.getUserdata(targetName);

            return String.valueOf(account.getPoints());
        }

        if (player == null) {
            return null;
        }

        int points = TorosamyPointsAPI.getUserdata(player.getName()).getPoints();


        return switch (params) {
            case "points", "balance" -> String.valueOf(points);
            case "points_formatted", "balance_formatted" -> TorosamyPointsAPI.format(points);
            default -> null;
        };
    }


}

