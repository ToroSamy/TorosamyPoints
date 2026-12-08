package net.torosamy.torosamyPoints.utils;


import net.torosamy.torosamyCore.commands.CommandManager;
import net.torosamy.torosamyPoints.TorosamyPoints;
import net.torosamy.torosamyPoints.commands.NormalCommand;

public class CommandUtil {
    private static final CommandManager commandManager = new CommandManager(TorosamyPoints.getInstance());

    public static final NormalCommand NORMAL_COMMAND = new NormalCommand();

    public static void registerCommand() {
        commandManager.annotationParser.parse(NORMAL_COMMAND);
    }
}
