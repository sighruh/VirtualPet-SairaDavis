// Class: Store.java
// Description: Allows the user to buy items using PawPoints. 
// The store inventory changes depending on the time of year. This class uses a HashMap
// Source: w3schools on Java HashMaps

package code;

import java.util.*;
import java.time.LocalDate;

public class Store {
	// Source: w3schools on Java HashMaps
	private HashMap<String, Item> inventory = new HashMap<>();

	// Constructor
	public Store() {
		DefaultInventory();
		SeasonalInventory();
	}

	// Displays the store to user
	public void displayStore() {
		System.out.println("\n*=*=*=*=Pet Store=*=*=*=*");
		for (Item item : inventory.values()) {
			System.out.println(
					" * " + item.getName() + ": " + item.getItemDescription() + " Item price: " + item.getPrice());
		}
		System.out.println("*=*=*=*=*=*=*=*=*=*=*=*=*=*=*");
	}

	// This is the regular inventory that is accessible all-year round
	// Source: w3schools on Java HashMaps
	private void DefaultInventory() {
		// Food and Drinks
		inventory.put("kibble", new Item("kibble", "a crunchy filling meal.", 10, 8, 6, 10)); 
		inventory.put("seeds", new Item("seeds", "a meal of assorted seeds.", 10, 8, 6, 8));
		inventory.put("insects", new Item("insects", "a high protien meal.", 10, 8, 6, 8));
		inventory.put("fruits", new Item("fruit", "a sweet hearty meal.", 10, 8, 6, 10));
		inventory.put("veggies", new Item("veggies", "a meal rich in nutrients and fiber.", 10, 6, 6, 10));
		inventory.put("water", new Item("water", "a cool refreshing drink.", 6, 6, 5, 6));
		// Toys
		inventory.put("laser pointer", new Item("laser pointer", "a red laser that your pet can chase.", -10, -10, 14, 22));
		inventory.put("ball", new Item("ball", "a rubber ball that your pet can fetch.", -10, -10, 12, 22));
		inventory.put("stuffed animal",
				new Item("stuffed animal", "a fuzzy, soft stuffed animal your pet can cuddle with.", 0, 0, 16, 24));
		inventory.put("wheel", new Item("wheel", "get your pet movin',", -10, -10, 6, 22));
	}

	// This is the seasonal inventory unlocked during certain times of the year
	// Source: w3schools on Java HashMaps
	public void SeasonalInventory() {
		int currentMonth = LocalDate.now().getMonthValue();

		// Summer months (June - August)
		if (currentMonth >= 6 && currentMonth <= 8) {
			inventory.put("ice cream", new Item("ice cream", "a creamy, cool treat.", 24, 8, 10, 14));
			inventory.put("shaved ice",
					new Item("shaved ice", "a cool refreshing treat to beat the heat.", 22, 8, 2, 14));
			inventory.put("beach ball", new Item("beach ball", "a bouncy fun ball.", -10, -10, 18, 24));
		}

		// Fall months (September - November)
		else if (currentMonth >= 9 && currentMonth <= 11) {
			inventory.put("pumpkin pie", new Item("pumpkin pie", "a sweet savory pie.", 22, 0, 2, 22));
			inventory.put("vegetable stew", new Item("vegetable stew", "a warm yummy stew.", 20, 0, 6, 20 ));
			inventory.put("bat toy", new Item("bat toy", "a fun bat-shaped toy", -10, -10, 18, 22));
		}

		// Winter months (December - February)
		else if (currentMonth >= 12 || currentMonth <= 2) {
			inventory.put("hot carob", new Item("hot carob", "a hot drink that tastes like chocolate.", 14, 0, 2, 16));
			inventory.put("tree-shapped treats", new Item("tree-shapped treats", "cute treats for your pet.", 12, 6, 4, 12));
			inventory.put("reindeer plushie", new Item("reindeer plushie", "a soft toy to cuddle with.", 0, 0, 20, 22));
		}
	}

	// Checks
	public boolean purchaseItem(Pet pet, String itemName) {
		Item itemToPurchase = findItem(itemName);
	
		if (itemToPurchase == null) {
			System.out.println("Item not found in the store. Please input valid item name.");
			return false;
		}
		
		int itemPrice = itemToPurchase.getPrice();
		int currentPoints = pet.getPoints().getPawPoints();
	
		if(currentPoints >= itemPrice)
		{
			pet.getPoints().deductPawPoints(itemPrice);
			pet.getInventory().addItem(itemToPurchase);
			pet.logActivity(itemToPurchase.getName() + " was purchased from the store.");
			System.out.println("You bought " + itemToPurchase.getName() + ".");
			return true;
		} else {
			System.out.println("Oops. You don't have enough PawPoints.");
			return false;
		}
	}

	// Looks for items by name
	public Item findItem(String name) {
		if(name == null)
			return null;
		return inventory.get(name.trim().toLowerCase());
	}

	// Adds an item to the store
	public void addItem(String name, Item item) {
		if(name == null || item == null) {
			return;
		}
			inventory.put(name.toLowerCase(), item);
	}

	// Removes an item from the store
	public void removeItem(String name, Item item) {
		if(name == null) {
			inventory.remove(name.trim().toLowerCase(), item);
		}	
	}
}