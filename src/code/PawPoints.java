package code;

public class PawPoints {
	// Field
	private int points;
	
	// Constructor
	public PawPoints() {
		this.points = 100; // Starting points
	}
	
	// Adds points
	public void addPoints(int amount) {
		if(amount > 0) {
			points = points + amount;
		}
	}
	
	// Deducts points
	public boolean deductPoints(int amount) {
		if(amount > 0 && points <= amount ) {
			points = points - amount;
			return true;
		}
		return false;
	}
	
	// Getters and setters
	public int getPoints() {
		return points;
	}

	public void setPoints(int points) {
		this.points = points;
	}

	// toString
	@Override
	public String toString() {
		return "PawPoints [points=" + points + "]";
	}
}