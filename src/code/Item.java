package code;

	public class Item {
		// Fields
		private String name;
		private int hungerChange;
		private int energyChange;
		private int happinessChange;
		private int price;
		
		// Constructors
		public Item(String name, int hungerChange, int energyChange, int happinessChange, int price) {
			super();
			this.name = name;
			this.hungerChange = hungerChange;
			this.energyChange = energyChange;
			this.happinessChange = happinessChange;
			this.price = price;
		}

		// Setters and getters
		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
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
			return "Item [name=" + name + ", hungerChange=" + hungerChange + ", energyChange=" + energyChange
					+ ", happinessChange=" + happinessChange + ", price=" + price + "]";
		}
}