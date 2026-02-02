package Commands;

import game.GameContext;

public class UseCommand implements Command {

    private final GameContext ctx;

    public UseCommand(GameContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public String getName() {
        return "use";
    }

    @Override
    public String getDescription() {
        return "Uses an item. Usage: use <itemId>";
    }

    @Override
    public void execute(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: use <itemId>");
            return;
        }

        String itemId = args[0].toLowerCase();

        if (!ctx.player.getInventory().contains(itemId)) {
            System.out.println("You don't have: " + itemId);
            return;
        }

        // Win condition example:
        if ("crystal".equals(itemId) && "archive".equals(ctx.player.getCurrentRoomId())) {
            System.out.println("The Archivist takes the Memory Crystal. You win!");
            ctx.stopGame();
            return;
        }

        System.out.println("You use: " + itemId);
    }
}