package Commands;

import game.GameContext;

public class TakeCommand implements Command {

    private final GameContext ctx;

    public TakeCommand(GameContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public String getName() {
        return "take";
    }

    @Override
    public String getDescription() {
        return "Takes an item. Usage: take <itemId>";
    }

    @Override
    public void execute(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: take <itemId>");
            return;
        }

        String itemId = args[0].toLowerCase();

        // TODO: check if item exists in the current room (requires items.json / world.json)
        // For now we only demonstrate inventory behavior:
        if (ctx.player.getInventory().isFull()) {
            System.out.println("Your inventory is full.");
            return;
        }

        if (ctx.player.getInventory().contains(itemId)) {
            System.out.println("You already have that item.");
            return;
        }

        ctx.player.getInventory().add(itemId);
        System.out.println("You take: " + itemId);
    }
}
