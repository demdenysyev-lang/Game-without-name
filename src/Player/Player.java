package Player;

public class Player {

    private String currentRoomId;
    private final Inventory inventory;

    public Player(String startRoomId, int inventoryCapacity) {
        this.currentRoomId = startRoomId;
        this.inventory = new Inventory(inventoryCapacity);
    }


    public String getCurrentRoomId() {
        return currentRoomId;
    }

    public void setCurrentRoomId(String roomId) {
        this.currentRoomId = roomId;
    }

    public Inventory getInventory() {
        return inventory;
    }
}
