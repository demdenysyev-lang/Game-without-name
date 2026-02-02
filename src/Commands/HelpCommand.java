package Commands;

import game.GameContext;

public class HelpCommand implements Command {

    private final GameContext ctx;

    public HelpCommand(GameContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public String getName() {
        return "help";
    }

    @Override
    public String getDescription() {
        return "Shows all available commands.";
    }

    @Override
    public void execute(String[] args) {
        System.out.println("Available commands:");
        for (Command c : ctx.commands.values()) {
            System.out.println("- " + c.getName() + " : " + c.getDescription());
        }
    }
}