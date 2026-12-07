// Class: Main.java
// Description: Manages the main loop and handles the users choices throughout the game.

package code;

import java.util.*;

public class Main {
	public static void main(String [] args) {
		Scanner scanner = new Scanner(System.in);
		
		// Welcomes in the user
		System.out.println("====Welcome to VirtualPet====");
		System.out.println("Choose the animal you want to adopt");
		System.out.println("1. Cat");
		System.out.println("2. Dog");
		System.out.println("3. Bird");
		System.out.println("4. Lizard");
		System.out.println("5. Rabbit");
		String petType = "";
		
		boolean Choice = false;
		while(!Choice) {
			int petChoice = scanner.nextInt();
			scanner.nextLine();
			
			// The user has to choose between 1-6
			switch(petChoice) {
				case 1: petType = "Cat";
					Choice = true;
					break;
				case 2: petType = "Dog";
					Choice = true;
					break;
				case 3: petType = "Bird";
					Choice = true;
					break;
				case 4: petType = "Lizard";
					Choice = true;
					break;
				case 5: petType = "Rabbit";
					Choice = true;
					break;
			}
		}
		
		System.out.println("Enter your pet's name: ");
		String name = scanner.nextLine();
	
		Pet myPet = new Pet(petType, name);
		Store petStore = new Store();
		
		// Displays current status
		boolean running = true;
		while(running) {
			myPet.updateStats();
			System.out.println("Pet type: " + myPet.getType() + "\nPet name: " + myPet.getName());
			System.out.println("Current state: " + myPet.getState());
			System.out.println("Hunger: " + myPet.getHunger() + Pet.getMaxLevel());
			System.out.println("Energy: " + myPet.getEnergy() + Pet.getMaxLevel());
			System.out.println("Happiness: " + myPet.getHappiness() + Pet.getMaxLevel());
			System.out.println("PawPoints: " + myPet.getPoints().getPoints());
			System.out.println("\n====Recent Activity====");
			
			// Displays recent activity log
			if(myPet.getLog() != null && !myPet.getLog().isEmpty()) {
				System.out.println(myPet.getLog().toString());
			} else {
				System.out.println("No recent activity");
			}
			
			// Check if pet needs attention
			if(myPet.needsAttention()) {
				System.out.println("WARNING: " + myPet.getName() + "needs attention!");
			}
			if(myPet.isSadInBed()) {
				System.out.println(myPet.getName() + "is sad and went to bed.");
			}
			
			// Menu: These are the options the user can see and choose from.
			System.out.println("\nWhat would you like to do with your pet?");
			System.out.println("Enter your choice using 1-6");
			System.out.println("1. Give your pet food");
			System.out.println("2. Play with your pet");
			System.out.println("3. Put your pet to sleep");
			System.out.println("4. Wake your pet up");
			System.out.println("5. Go to the store");
			System.out.println("6. Save and exit game");
			int choice = scanner.nextInt();
			scanner.nextLine();
			
			// Choices the user can choose from
			switch(choice) {
				case 1:
					if(myPet.getInventory().isEmpty()) {
						System.out.println("Your inventory is empty. You can buy food at the store.");
						break;
					}
					
					// This displays the user's inventory
					myPet.getInventory().displayInventory();
					System.out.println("Type the food you would like to give your pet.");
					String foodChoice = scanner.nextLine();
					
					// This takes the user's choice from the inventory
					Item enteredFood = myPet.getInventory().useItem(foodChoice);
					
					if(enteredFood != null) {
						myPet.feed(enteredFood);
					} else {
						System.out.println("Uh oh. You don't have this item.");
					}
					break;
				case 2:
					myPet.getInventory().displayInventory();
					System.out.println("What toy would you like to use?");
					String toyChoice = scanner.nextLine();
					
					Item toyItem = myPet.getInventory().useItem(toyChoice);
					if(toyItem != null) {
						myPet.play(toyItem);
						System.out.print("Oops. You don't have that toy in your inventory at the momement.");
					}
					System.out.println("You are now playing with " + myPet.getName() + "using a" + toyItem + " ."); // Fix later
					break;
				case 3:
					myPet.sleep();
					System.out.println("You put " + myPet.getName() + "to sleep.");
					break;
				case 4:
					myPet.wakeUp();
					System.out.println("You woke up " + myPet.getName() + ".");
					break;
				case 5:
					boolean shopping = true;
					while(shopping) {
						petStore.displayStore();
						System.out.println("You and " + myPet.getName() + " went to the store.");
						System.out.println("Enter the name of the item you would like to buy.");
						String itemName = scanner.nextLine();
					
					Item purchasedItem = petStore.findItem(itemName);
					if(purchasedItem != null) {
						boolean success = petStore.purchaseItem(myPet, itemName);
						if(success) {
							shopping = false;
						}
						} else {
							System.out.println("Item was not found. Please try again.");
						}
					}
					break;
				case 6:
					// SaveManager.saveGame(myPet, "savefile.dat");
					running = false;
					System.out.println("Game saved. Goodbye!");
					break;
					
			}
			
			if(choice < 1 || choice > 6) {
				System.out.println("ERROR: Invalid choice. Please enter a number 1 - 6.");
				continue;
			}
			
		}
			
		scanner.close();
	}
}