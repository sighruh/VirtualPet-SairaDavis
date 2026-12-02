package code;

	public class Item {
		// Fields
		private String name;
		private int hungerChange;
		private int energyChange;
		private int happinessChange;
		
		// Constructors
		public Item(String name, int hungerChange, int energyChange, int happinessChange) {
			super();
			this.name = name;
			this.hungerChange = hungerChange;
			this.energyChange = energyChange;
			this.happinessChange = happinessChange;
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
		
		// toString
		@Override
		public String toString() {
			return "Item [name=" + name + ", hungerChange=" + hungerChange + ", energyChange=" + energyChange
					+ ", happinessChange=" + happinessChange + "]";
		}
}