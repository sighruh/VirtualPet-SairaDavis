// Class: Pet.java
// Description: This holds the pet's states and handles the pet's behaviors.
// Source: w3schools on Java System currentTimeMillis() Method

package code;

public class Pet {
    // Constants
    private static final int MIN_LEVEL = 0;
    private static final int MAX_LEVEL = 100;
    private static final int WARNING_LEVEL = 50;
    private static final long INTERVAL_MS = 30000;

    // Fields
    private String type;
    private String name;
    private int happiness; // higher = more happy
    private int hunger; // higher = more full
    private int energy; // higher = more energy
    private String state; // "awake", "sleeping", "playing"
    private long lastUpdate;
    private TrickList tricks;
    private PawPoints points;
    private ActivityLog log;
    private Inventory inventory;

    // Constructors
    public Pet(String type, String name) {
		super();
		this.type = type;
		this.name = name;
		this.happiness = 70;
		this.hunger = 70;
		this.energy = 70;
		this.state = "idle";
		this.lastUpdate = System.currentTimeMillis();
		this.tricks = new TrickList();
		this.points = new PawPoints();
		this.log = new ActivityLog(10);
		this.inventory = new Inventory();
	}

	// Actions
    public void feed(Item item) {
    	updateStats();
        hunger = changeStat(hunger, item.getHungerChange());
        energy = changeStat(energy, item.getEnergyChange());
        log.addEntry("You fed " + name + " with " + item.getName() + ".");
    }

    public void play(Item toy) {
        updateStats();
        state = "playing";
        happiness = changeStat(happiness,toy.getHappinessChange());
        energy = changeStat(energy, -10);
        log.addEntry("Played with " + name + ".");
    }
    
    public boolean learnTrick(String trickName) {
    	boolean learned = tricks.learnTrick(trickName);
    	if(learned) {
    		log.addEntry(name + " learned " + trickName + ".");
    		points.addPawPoints(15);
    	}
    	return learned;
    }

    public void sleep() {
        updateStats();
        state = "sleeping";
        log.addEntry(name + " went to sleep.");
    }

    public void wakeUp() {
    	updateStats();
        state = "awake";
        log.addEntry(name + " woke up.");
    }
    
    public void logActivity(String message) {
    	if(message != null && !message.trim().isEmpty()) {
    		log.addEntry(message);
    	}
    }
    
    // Time and stats logic
    // Source: w3schools on Java System currentTimeMillis() Method
    public void updateStats() {
    	long currentTime = System.currentTimeMillis();
    	long timePassed = currentTime - lastUpdate;
    	
    	int intervals = (int)(timePassed / INTERVAL_MS);
    	
    	for (int i = 0; i < intervals; i++) {
            if (state.equals("sleeping")) {
                energy = changeStat(energy, 5); // Gain energy while sleeping
                hunger = changeStat(hunger, -1); // Slowly gets hungry
            } else if (state.equals("playing")) {
                energy = changeStat(energy, -5); // Lose energy faster while playing
                happiness = changeStat(happiness, 2);
            } else {
                // Default "idle" state
                hunger = changeStat(hunger, -1);
                energy = changeStat(energy, -1);
            }
            
            // If energy hits the minimum level, make the pet sleep
            if (energy <= MIN_LEVEL) {
                state = "sleeping";
                log.addEntry(name + " fell asleep from exhaustion.");
            }
        }
        
        // Move lastUpdate forward by the total time we just processed
        if (intervals > 0) {
            lastUpdate = lastUpdate + intervals * INTERVAL_MS;
        }
    }

    private int changeStat(int current, int change) {
        int result = current + change;
        // Limit the result so it doesn't go below MIN or above MAX
        if (result < MIN_LEVEL) {
            return MIN_LEVEL;
        }
        if (result > MAX_LEVEL) {
            return MAX_LEVEL;
        }
        return result;
    }

    // Checks
    public boolean needsAttention() {
        updateStats();       
        // Return true if any stat has dropped to or below the warning level
        return (hunger <= WARNING_LEVEL) || (energy <= WARNING_LEVEL) || (happiness <= WARNING_LEVEL);
    }

    public boolean isSadInBed() {
        updateStats();
        // Return true if the pet is sleeping AND all three main stats are at 0 (MIN_LEVEL)
        return state.equals("sleeping") && (hunger == MIN_LEVEL) && (energy == MIN_LEVEL) && (happiness == MIN_LEVEL);
    }

    // Getters and setters
	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getHappiness() {
		return happiness;
	}

	public void setHappiness(int happiness) {
		this.happiness = happiness;
	}

	public int getHunger() {
		return hunger;
	}

	public void setHunger(int hunger) {
		this.hunger = hunger;
	}

	public int getEnergy() {
		return energy;
	}

	public void setEnergy(int energy) {
		this.energy = energy;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public long getLastUpdate() {
		return lastUpdate;
	}

	public void setLastUpdate(long lastUpdate) {
		this.lastUpdate = lastUpdate;
	}

	public TrickList getTricks() {
		return tricks;
	}

	public void setTricks(TrickList tricks) {
		this.tricks = tricks;
	}

	public PawPoints getPoints() {
		return points;
	}

	public void setPoints(PawPoints points) {
		this.points = points;
	}

	public ActivityLog getLog() {
		return log;
	}

	public void setLog(ActivityLog log) {
		this.log = log;
	}

	public Inventory getInventory() {
		return inventory;
	}

	public void setInventory(Inventory inventory) {
		this.inventory = inventory;
	}

	public static int getMinLevel() {
		return MIN_LEVEL;
	}

	public static int getMaxLevel() {
		return MAX_LEVEL;
	}

	public static int getWarningLevel() {
		return WARNING_LEVEL;
	}

	public static long getIntervalMs() {
		return INTERVAL_MS;
	}

	// toString
	@Override
	public String toString() {
		return "Pet [type=" + type + ", name=" + name + ", happiness=" + happiness + ", hunger=" + hunger + ", energy="
				+ energy + ", state=" + state + ", lastUpdate=" + lastUpdate + ", tricks=" + tricks + ", points="
				+ points + ", log=" + log + ", inventory=" + inventory + "]";
	}
}
