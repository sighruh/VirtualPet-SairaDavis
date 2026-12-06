// Class: Inventory.java
// Description: Manages the user's items

package code;
import java.util.*;

public class Inventory {
	private HashMap<String, Item> items;
	
	// Constructor
	public Inventory() {
		this.items = new HashMap<>();
	}
	
	// Displays the user's inventory
	public void displayInventory() {
		System.out.println("====Inventory====");
		if(myItems.isEmpty()) {
			System.out.println("Inventory is currently empty");
		} else {
			for(String key: myItems.keySet()) {
				item currentItem = myItems.get(key);
				System.out.println(currentItem.getName());
			}
		}
	}
	
	// Allows to add an item to the inventory
	public void addItem(Item newItem) {
		if(newItem != null) {
			String key = newItem.getName().toLowerCase();
			myItems.put(key, newItem);
			System.out.println(newItem.getName() + " was added to your inventory");
		}
	}
	
	// Uses an item that the user chose
	public Item useItem(String itemName) {
		if(itemName == null) {
			return null;
		}
		
		String key = itemName.toLowerCase();
		// Check to see if the item the user is looking for is actually there
		if(myItems.containsKey(key)) {
			Item itemUsed = myItems.get(key);
			myItems.remove(key);
			return itemUsed;
		} else {
			return null;
		}
	}
	
	// Boolean checks to see if the inventory was empty
	public boolean isEmpty() {
		if(myItems.size() == 0) {
			return true;
		} else {
			return false;
		}
	}
}