package game;

import com.google.gson.Gson;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;


public class GameData {

    public String startRoom;
    public RoomDTO[] rooms;

    /**
     * STATIC LOADER (same style as your example)
     */
    public static GameData loadGameDataFromResources(String path) {

        try {
            InputStream stream = GameData.class.getResourceAsStream(path);

            if (stream == null) {
                throw new RuntimeException("File not found: " + path);
            }

            Gson gson = new Gson();

            return gson.fromJson(new InputStreamReader(stream), GameData.class);

        } catch (Exception e) {
            throw new RuntimeException("Cannot load game data", e);
        }
    }


    /* =========================
       DTO CLASSES (inner)
       ========================= */

    public static class RoomDTO {
        public String id;
        public String name;
        public String description;
        public boolean teleport;

        public Map<String, String> exits = new HashMap<>();
        public Map<String, LockedExitDTO> lockedExits = new HashMap<>();
    }

    public static class LockedExitDTO {
        public String target;
        public String key;
    }
}
