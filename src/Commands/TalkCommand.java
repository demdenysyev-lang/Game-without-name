package Commands;

import game.GameContext;

public class TalkCommand implements Command {

    private final GameContext ctx;

    public TalkCommand(GameContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public String getName() {
        return "talk";
    }

    @Override
    public String getDescription() {
        return "Talks to a character. Usage: talk <characterId>";
    }

    @Override
    public void execute(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: talk <characterId>");
            return;
        }

        String characterId = args[0].toLowerCase();


        System.out.println(characterId + " says: \"I have nothing to say yet.\"");
    }
}