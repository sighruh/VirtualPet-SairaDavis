// Class: TrickList.java
// Description: Manages the new and learned tricks a pet learns.

package code;

import java.util.*;

public class TrickList {
	private List<String> learnedTricks;
	
	// Constructor
	public TrickList() {
		this.learnedTricks = new ArrayList<>();
	}
	
	// This adds a new trick
	public boolean learnTrick(String trickName) {
		if(!learnedTricks.contains(trickName)) {
			learnedTricks.add(trickName);
			return true;  // Trick is learned
		}
		return false; // Trick is already learned
	}
	
	// This checks if the pet knows a specific trick
	public boolean knowsTrick(String trickName) {
		return learnedTricks.contains(trickName);
	}
	
	// Getters and setters
	public List<String> getLearnedTricks() {
		return learnedTricks;
	}

	public void setLearnedTricks(List<String> learnedTricks) {
		this.learnedTricks = learnedTricks;
	}

	// toString
	@Override
	public String toString() {
		return "TrickList [learnedTricks=" + learnedTricks + "]";
	}
}
