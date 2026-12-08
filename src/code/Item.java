// Class: Item.java
// Description: Allows each item in the game to have a name, description, price, and status effect 

package code;

public class Item {
	// Fields
	private String name;
	private String itemDescription;
	private int hungerChange;
	private int energyChange;
	private int happinessChange;
	private int price;

	// Constructors
	public Item(String name, String itemDescription, int hungerChange, int energyChange, int happinessChange,
			int price) {
		super();
		this.name = name;
		this.itemDescription = itemDescription;
		this.hungerChange = hungerChange;
		this.energyChange = energyChange;
		this.happinessChange = happinessChange;
		this.price = price;
	}

	// Getters and setters
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getItemDescription() {
		return itemDescription;
	}

	public void setItemDescription(String itemDescription) {
		this.itemDescription = itemDescription;
	}

	public int getHungerChange() {
		return hungerChange;
	}

	public void setHungerChange(int hungerChange) {
		this.hungerChange = hungerChange;
	}

	public int getEnergyChange() {
		return energyChange;
	}

	public void setEnergyChange(int energyChange) {
		this.energyChange = energyChange;
	}

	public int getHappinessChange() {
		return happinessChange;
	}

	public void setHappinessChange(int happinessChange) {
		this.happinessChange = happinessChange;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

		// toString
		@Override
		public String toString() {
			return "Item [name=" + name + ", itemDescription=" + itemDescription + ", hungerChange=" + hungerChange
					+ ", energyChange=" + energyChange + ", happinessChange=" + happinessChange + ", price=" + price
					+ "]";
		}
}