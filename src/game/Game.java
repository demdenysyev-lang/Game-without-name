package game;
import Commands.*;

import java.util.HashMap;
import java.util.Scanner;

public class Game {

    private final GameContext ctx = new GameContext();

    public void initialization() {
        ctx.commands = new HashMap<>();

        ctx.world = GameData.loadGameDataFromResources("/locations.json");
        ctx.player = new Player(ctx.world.startRoom, 5);

        // Register commands
        ctx.commands.put("help", new HelpCommand(ctx));
        ctx.commands.put("look", new LookCommand(ctx));
        ctx.commands.put("move", new MoveCommand(ctx));
        ctx.commands.put("inventory", new InventoryCommand(ctx));
        ctx.commands.put("take", new TakeCommand(ctx));
        ctx.commands.put("talk", new TalkCommand(ctx));
        ctx.commands.put("use", new UseCommand(ctx));
    }

    public void start() {
        initialization();

        System.out.println("Welcome to Library of Echoes!");
        System.out.println("Type 'help' to see commands.\n");
        ctx.commands.get("look").execute(new String[0]);

        Scanner sc = new Scanner(System.in);

        while (ctx.running) {
            System.out.print("\n> ");
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split("\\s+");
            String cmdName = parts[0].toLowerCase();
            String[] args = new String[Math.max(0, parts.length - 1)];
            System.arraycopy(parts, 1, args, 0, args.length);

            Command cmd = ctx.commands.get(cmdName);
            if (cmd == null) {
                System.out.println("Unknown command. Type 'help'.");
                continue;
            }

            cmd.execute(args);
        }
    }
}