package Commands;
import Player.Player;
import game.GameContext;
import game.GameData;

import java.util.Map;

public class LookCommand implements Command {
    private final GameContext ctx;

    public LookCommand(GameContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public String getName() {
        return "look";
    }

    @Override
    public String getDescription() {
        return "Shows details about the current location.";
    }

    @Override
    public void execute(String[] args) {
        GameData.RoomDTO room = findRoom(ctx.player.getCurrentRoomId());
        if (room == null) {
            System.out.println("You are in an unknown place.");
            return;
        }

        System.out.println("\n== " + room.name + " ==");
        System.out.println(room.description);

        // exits
        if (room.exits != null && !room.exits.isEmpty()) {
            System.out.println("\nExits:");
            for (Map.Entry<String, String> e : room.exits.entrySet()) {
                System.out.println("- " + e.getKey());
            }
        } else {
            System.out.println("\nNo obvious exits.");
        }

        // locked exits
        if (room.lockedExits != null && !room.lockedExits.isEmpty()) {
            System.out.println("\nLocked exits:");
            for (String dir : room.lockedExits.keySet()) {
                System.out.println("- " + dir + " (locked)");
            }
        }
    }

    private GameData.RoomDTO findRoom(String id) {
        if (ctx.world.rooms == null) return null;
        for (GameData.RoomDTO r : ctx.world.rooms) {
            if (r != null && id.equals(r.id)) return r;
        }
        return null;
    }
}
