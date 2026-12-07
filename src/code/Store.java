package code;

import java.util.*;
import java.time.LocalDate;

public class Store {
	private HashMap<String, Item> inventory = new HashMap<>();

	// Constructor
	public Store() {
		DefaultStock();
		SeasonalStock();
	}

	// Displays the store to user
	public void displayStore() {
		System.out.println("\n====Pet Store====");
		for (Item item : inventory.values()) {
			System.out.println(
					" * " + item.getName() + ": " + item.getItemDescription() + " Item price: " + item.getPrice());
		}
		System.out.println("============================");
	}

	// This is the regular stock that is accessible all-year round
	private void DefaultStock() {
		// Food and Drinks
		inventory.put("kibble", new Item("kibble", "a crunchy filling meal.", 10, 0, 2, 5)); // Will fix numbers later
		inventory.put("seeds", new Item("seeds", "a meal of assorted seeds.", 10, 0, 2, 5));
		inventory.put("insects", new Item("insects", "a high protien meal.", 10, 0, 2, 5));
		inventory.put("fruits", new Item("fruit", "a sweet hearty meal.", 10, 0, 2, 5));
		inventory.put("veggies", new Item("veggies", "a meal rich in nutrients and fiber.", 10, 0, 2, 5));
		inventory.put("fresh Meat", new Item("fresh meat", "a fresh meal for our meateaters.", 10, 0, 2, 5));
		inventory.put("water", new Item("water", "a cool refreshing drink.", 10, 0, 2, 5));
		// Toys
		inventory.put("frizbee", new Item("frizbee", "a flying disc your pet can catch.", 0, -5, 10, 10));
		inventory.put("ball", new Item("ball", "a rubber ball that your pet can catch.", 0, -5, 10, 10));
		inventory.put("stuffed animal",
				new Item("stuffed animal", "a fuzzy, soft stuffed animal your pet can cuddle with.", 0, -5, 10, 10));
	}

	// This is the seasonal stock unlocked during certain times of the year
	public void SeasonalStock() {
		int currentMonth = LocalDate.now().getMonthValue();

		// Summer months (June - August)
		if (currentMonth >= 6 && currentMonth <= 8) {
			inventory.put("ice cream", new Item("ice cream", "a creamy, cool treat.", 10, 0, 2, 5));
			inventory.put("shaved ice",
					new Item("shaved ice", "a cool refreshing treat to beat the heat.", 10, 0, 2, 5));
			// Add items
		}

		// Fall months (September - November)
		else if (currentMonth >= 9 && currentMonth <= 11) {
			inventory.put("pumpkin pie", new Item("pumpkin pie", "a sweet savory pie", 10, 0, 2, 5));
			// Add another treat
			// Add items
		}

		// Winter months (December - February)
		else if (currentMonth >= 12 && currentMonth <= 2) {
			inventory.put("hot carob", new Item("hot carob", "a hot drink that tastes like chocolate", 10, 0, 2, 5));
			// Add another treat
			// Add items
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
		int currentPoints = pet.getPoints().getPoints();
	
		if(currentPoints>=itemPrice)
		{
			pet.getPoints().deductPoints(itemPrice);
			pet.getInventory().addItem(itemToPurchase);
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
		inventory.put(name.toLowerCase(), item);
	}

	// Removes an item from the store
	public void removeItem(String name, Item item) {
		if (name != null) {
			inventory.remove(name.toLowerCase(), item);
		}	
	}
}