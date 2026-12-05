package pook;

public abstract class HP_Item {
	// ========== Attributes ========== //
	private int restore_hp;
	private int multiplier;
	private String ItemName;
	
	// ========== HP_Item constructor ========== //
	public HP_Item(String name, int hp, int mult) {
		ItemName  = name;
		restore_hp = hp;
		multiplier = mult;
	}// HP_Item constructor

	
	
	// ========== Abstract methods ========== //
	public abstract void effect(); // Applies item's effect on the pokemon  
	
	
	// Regular methods	
	// get related methods
		// ========== getHP ========== //
		public String getMedName() {return ItemName;}   // getHP
		// ========== getDMG ========== //
		public int getMult() 	   {return multiplier;} // getMult
		// ========== getDMG ========== //
		public int getRestoreHP()  {return restore_hp;} // getRestoreHP
	
}// class
