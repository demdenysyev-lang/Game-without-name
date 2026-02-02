import Commands.Command;

import java.util.HashMap;

public class Game {
    import Command .*;
    import java.util.HashMap;

    public class Game {

        private GameData world;
        private Player player;
        private HashMap<String, Command> commands;

        public void initialization() {

            commands = new HashMap<>();

            world = GameData.loadGameDataFromResources("/locations.json");

            player = new Player();


        }

        public void start() {
            initialization();
        }
    }
}