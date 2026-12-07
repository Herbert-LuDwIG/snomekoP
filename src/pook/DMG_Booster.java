package pook;

public abstract class DMG_Booster {
	// ========== Attributes ========== //
	private int multiplier;  // Item's multiplying booster
	private String ItemName; // Item's name
	private int duration;    // Item's duration
	
	// ========== DMG_Booster constructor ========== //
	public DMG_Booster(String name, int hp, int mult) {
		ItemName  = name;
		multiplier = mult;
	}// DMG_Booster constructor

	
	
	// ========== Abstract methods ========== //
	public abstract void effect(); // Applies item's effect on the pokemon  
	
	
	// Regular methods	
	// get related methods
		// ========== getHP ========== //
		public String getMedName() {return ItemName;}   // getHP
		// ========== getDMG ========== //
		public int getMult() 	   {return multiplier;} // getMult
		// ========== getDMG ========== //
	
}// class
