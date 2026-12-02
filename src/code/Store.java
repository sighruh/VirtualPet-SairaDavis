package code;

import java.time.LocalDate;
import java.util.*;

public class Store {
		private Map<String, Item> inventory;
		
		public Store() {
			this.inventory = new HashMap<>();
			DefaultStock();
			SeasonalStock();
		}
		
		// This is the regular stock that is accessible all-year round
		private void DefaultStock() {
			// Food and Drinks
			addItem("Kibble", new Item("Kibble", "A crunchy filling meal.", 10, 0, 2, 5)); // Will fix numbers later
			addItem("Seeds", new Item("Seeds", "A meal of assorted seeds.", 10, 0, 2, 5));
			addItem("Insects", new Item("Insects", "A high protien meal.", 10, 0, 2, 5));
			addItem("Fruits", new Item("Fruit", "A sweet hearty meal.", 10, 0, 2, 5));
			addItem("Veggies", new Item("Veggies", "A meal rich in nutrients and fiber.", 10, 0, 2, 5));
			addItem("Fresh Meat", new Item("Fresh Meat", "A fresh meal for our meateaters.", 10, 0, 2, 5));
			addItem("Water", new Item("Water", "A cool refreshing drink.", 10, 0, 2, 5));
			// Toys
			addItem("Frizbee", new Item("Frizbee", "A flying disc your pet can catch.", 0, -5, 10, 10));
			addItem("Ball", new Item("Ball", "A rubber ball that your pet can catch.", 0, -5, 10, 10));
			addItem("Stuffed Animal", new Item("Stuffed Animal", "A fuzzy, soft stuffed animal your pet can cuddle with.", 0, -5, 10, 10));
		}
		
		// This is the seasonal stock unlocked during certain times of the year
		public void SeasonalStock() {
			int currentMonth = LocalDate.now().getMonthValue();
			
			// Summer months (June - August)
			if(currentMonth >= 6 && currentMonth <= 8) {
				addItem("Ice Cream", new Item("Ice Cream", "A creamy, cool treat.", 10, 0, 2, 5));
				addItem("Shaved Ice", new Item("A cool refreshing treat to beat the heat.", 10, 0, 2, 5));
				// Add items
			}
			
			// Fall months (September - November)
			else if(currentMonth >= 9 && currentMonth <= 11) {
				addItem("Pumpkin Pie", new Item("Pumpkin Pie", "A sweet savory pie", 10, 0, 2, 5));
				// Add another treat
				// Add items
			}
			
			// Winter months (December - February)
			else if(currentMonth >= 12 && currentMonth <= 2) {
				addItem("Hot Carob", new Item("Hot Carob", "A hot drink that tastes like chocolate"));
				// Add another treat 
				// Add items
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
			inventory.remove(name.toLowerCase(), item);
		}
		
		// Checks
		public boolean purchaseItem(Pet pet, String itemName) {
			Item item = findItem(itemName);
			
			if(item == null);
				System.out.println("Item not found in the store. Please input valid item name.");
				return false;
		}
		
		PawPoints points = pet.getPoints();
		
		// Displays the store to user
		public void displayStore() {
			System.out.println("\n====Pet Store====");
			for(Item item : inventory.values()); {
				System.out.println(" - " + item);
			}
		System.out.println("============================");	
		}
}