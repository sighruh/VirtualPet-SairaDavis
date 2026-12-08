// Class: PawPoints.java
// Description: Manages the uesr's PawPoints.

package code;

public class PawPoints {
	// Field
	private int points;
	
	// Constructor
	public PawPoints() {
		this.points = 100; // Starting points
	}
	
	// Adds points
	public void addPawPoints(int amount) {
		if(amount > 0) {
			points = points + amount;
		}
	}
	
	// Deducts points
	public boolean deductPawPoints(int amount) {
		if(amount > 0 && points >= amount ) {
			points = points - amount;
			return true;
		}
		return false;
	}
	
	// Getters and setters
	public int getPawPoints() {
		return points;
	}

	public void setPawPoints(int points) {
		if(points >= 0) {
		this.points = points;
		}
	}

	// toString
	@Override
	public String toString() {
		return "PawPoints [points=" + points + "]";
	}
}