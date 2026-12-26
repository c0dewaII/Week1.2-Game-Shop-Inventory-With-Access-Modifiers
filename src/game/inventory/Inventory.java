package game.inventory;

/**
 * Manages a collection of Items in the game shop.
 * Your Name:        Buse Melek Yorulmaz
 * Your Student ID:  250444030
 * Your Date:        5.10.2026
 */
public class Inventory {

    private Item[] items;
    private int count;

    public Inventory() {
        items = new Item[10];
        count = 0;
    }

    //adding an item to the inventory
    public void addItem(Item item) {
        if (item == null) {
            return;
        }
        if (count >= items.length) {
            System.out.println("WARNING: Inventory is full. Cannot add " + item.getName());
            return;
        }
        items[count] = item;
        count++;
    }

    //displaying name, genre, and stock count for every item
    public void displayAll() {
        System.out.println("--- Inventory Listing ---");
        for (int i = 0; i < count; i++) {
            Item item = items[i];
            System.out.printf("%-15s | %-8s | Stock: %d%n",
                    item.getName(), item.getGenre(), item.getStockCount());
        }
    }

    //printing each item's name and serial code
    //is allowed because of package
    public void auditSerialCodes() {
        System.out.println("--- Serial Code Audit ---");
        for (int i = 0; i < count; i++) {
            Item item = items[i];
            System.out.printf("%-15s -> %s%n",
                    item.getName(), item.getSerialCode());
        }
    }
}
