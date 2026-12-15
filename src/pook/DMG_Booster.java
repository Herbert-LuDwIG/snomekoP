package pook;

public abstract class DMG_Booster {
	// ========== Attributes ========== //
	private double bonus;  	 // Item's multiplying booster
	private String ItemName; // Item's name
	private String type; 	 // Item's type of multiplying damage (Electrical, Grass, Fire, Water, Universal)
	
	// ========== DMG_Booster constructor ========== //
	public DMG_Booster(String name, double mult, String type) {
		ItemName = name;
		bonus = mult;
		this.type = type;
	}// DMG_Booster constructor

	
	
	// ========== Abstract methods ========== //
	public abstract void effect(Pokemons pokemon); // Applies item's effect on a pokemon  
	
	
	// Regular methods	
	// get related methods
		// ========== getDMGName ========== //
		public String getDMGName() {return ItemName;}   // getDMGName
		// ========== getBonus ========== //
		public double getBonus()   {return bonus;} 		// getBonus
		// ========== getType ========== //
		public String getType() {return type;}		// getType
		
		
}// class
