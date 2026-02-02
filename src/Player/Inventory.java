package Player;


import java.util.ArrayList;
import java.util.List;

public class Inventory {

    private final int capacity;
    private final List<String> items;

    public Inventory(int capacity) {
        this.capacity = capacity;
        this.items = new ArrayList<>();
    }

    public List<String> getAll() {
        return new ArrayList<>(items);
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean add(String itemId) {
        if (items.size() >= capacity) return false;
        items.add(itemId);
        return true;
    }

    public boolean remove(String itemId) {
        return items.remove(itemId);
    }

    public boolean isFull() {
        return items.size() >= capacity;
    }
}