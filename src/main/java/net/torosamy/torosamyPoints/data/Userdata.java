package net.torosamy.torosamyPoints.data;

import net.torosamy.torosamyPoints.utils.ConfigUtil;

public class Userdata {
    private final String name;

    private int points;

    public Userdata(String name) {
        this(name, 0);
    }

    public Userdata(String name, int points) {
        this.name = name;
        this.points = points;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public String getName() {
        return name;
    }
}
