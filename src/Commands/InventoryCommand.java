package Commands;

import game.GameContext;

import java.util.List;

public class InventoryCommand implements Command {

    private final GameContext ctx;

    public InventoryCommand(GameContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public String getName() {
        return "inventory";
    }

    @Override
    public String getDescription() {
        return "Shows items in your inventory.";
    }

    @Override
    public void execute(String[] args) {
        List<String> items = ctx.player.getInventory().getAll();
        System.out.println("Inventory (" + items.size() + "/" + ctx.player.getInventory().getCapacity() + "):");
        if (items.isEmpty()) {
            System.out.println("- (empty)");
            return;
        }
        for (String it : items) {
            System.out.println("- " + it);
        }
    }
}
