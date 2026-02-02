package Commands;

import game.GameContext;
import game.GameData;

import java.util.Random;

public class MoveCommand implements Command {

    private final GameContext ctx;
    private final Random random = new Random();

    public MoveCommand(GameContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public String getName() {
        return "move";
    }

    @Override
    public String getDescription() {
        return "Moves to another location. Usage: move <direction>";
    }

    @Override
    public void execute(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: move <direction>");
            return;
        }

        String dir = args[0].toLowerCase();
        GameData.RoomDTO room = findRoom(ctx.player.getCurrentRoomId());
        if (room == null) {
            System.out.println("You are lost.");
            return;
        }

        // 1) locked exits
        if (room.lockedExits != null && room.lockedExits.containsKey(dir)) {
            GameData.LockedExitDTO locked = room.lockedExits.get(dir);
            if (ctx.player.getInventory().contains(locked.key)) {
                ctx.player.setCurrentRoomId(locked.target);
                System.out.println("You unlock the way and move " + dir + ".");
                onEnterRoom();
            } else {
                System.out.println("That way is locked. You need: " + locked.key);
            }
            return;
        }

        // 2) normal exits
        if (room.exits == null || !room.exits.containsKey(dir)) {
            System.out.println("You can't go that way.");
            return;
        }

        ctx.player.setCurrentRoomId(room.exits.get(dir));
        System.out.println("You move " + dir + ".");
        onEnterRoom();
    }

    private void onEnterRoom() {
        GameData.RoomDTO current = findRoom(ctx.player.getCurrentRoomId());
        if (current == null) return;

        // teleport feature
        if (current.teleport) {
            String target = randomTeleportTarget(current.id);
            System.out.println("The portal activates! You are teleported...");
            ctx.player.setCurrentRoomId(target);
        }

        // auto show room
        ctx.commands.get("look").execute(new String[0]);
    }

    private String randomTeleportTarget(String exclude) {
        // pick any room id except current
        int count = 0;
        for (GameData.RoomDTO r : ctx.world.rooms) if (r != null) count++;
        if (count <= 1) return exclude;

        while (true) {
            GameData.RoomDTO pick = ctx.world.rooms[random.nextInt(ctx.world.rooms.length)];
            if (pick != null && !exclude.equals(pick.id)) return pick.id;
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