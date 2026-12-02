package code;

import java.util.*;

public class Main {
	public static void main(String [] args) {
		Scanner scanner = new Scanner(System.in);
		
		// Welcome in the user
		System.out.println("====Welcome to VirtualPet====");
		System.out.println("Enter your pet type: "); // User can input any pet they would like to adopt
		String type = scanner.nextLine();
		System.out.println("Enter your pet's name: "); // User can input their chosen pet's name
		String name = scanner.nextLine();
		
		Pet myPet = new Pet(type, name);
		
		// Displays current status
		boolean running = true;
		while(running) {
			myPet.updateStats();
			System.out.println("Pet type: " + myPet.getType() + "Pet name: " + myPet.getName());
			System.out.println("Current state: " + myPet.getState());
			System.out.println("Hunger: " + myPet.getHunger() + Pet.getMaxLevel());
			System.out.println("Energy: " + myPet.getEnergy() + Pet.getMaxLevel());
			System.out.println("Happiness: " + myPet.getHappiness() + Pet.getMaxLevel());
			System.out.println("\n====Recent Activity====");
			// Displays recent activity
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
				System.out.println(myPet.getName() + "is sad and went to bed");
			}
			
			// Menu
			System.out.println("/What would you like to do with your pet?");
			System.out.println("1. Give your pet food");
			System.out.println("2. Play with your pet");
			System.out.println("3. Dress your pet");
			System.out.println("4. Put your pet to sleep");
			System.out.println("5. Wake your pet up");
			System.out.println("6. Go to the Store");
			System.out.println("7. Save and exit game");
			int choice = nextInt();
			
			// Choices the user can choose from
			switch(choice) {
				case 1:
					myPet.feed(food); // Change later?
					System.out.println("You gave " + myPet.getName() + "some food. They are happy.");
					break;
				case 2:
					myPet.play(toy); // Change later?
					System.out.println("You are now playing with " + myPet.getName() + "using a" + toy + " ."); // Fix later
					break;
				case 3:
					myPet.dress(clothes); // Fix later
					System.out.println("You put " + myPet.getName() + "in " + clothes); // Fix later
					break;
				case 4:
					myPet.sleep();
					System.out.println("You put " + myPet.getName() + "to sleep.");
					break;
				case 5:
					myPet.wake();
					System.out.println("You woke up" + myPet.getName());
					break;
				case 6:
					petStore.displayStore();
					boolean shopping = true;
					
					while(shopping) {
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
				case 7:
					running = false;
					System.out.println("Game saved. Goodbye!");
					break;
					
			}
			
		}
			
		scanner.close();
	}
}
