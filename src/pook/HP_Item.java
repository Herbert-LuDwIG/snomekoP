package pook;

public abstract class HP_Item {
	// ========== Attributes ========== //
	private int restore_hp;		// How many health this item will restore
	private String ItemName;	// Item's name
	
	
	
	// ========== HP_Item constructor ========== //
	public HP_Item(String name, int hp) {
		ItemName  = name;
		restore_hp = hp;
	}// HP_Item constructor

	
	
	
	// ========== Abstract method ========== //
	public abstract int resoreHP(int hp, String name); // Applies item's effect on the pokemon  
	
	
	// Regular methods	
	// get related methods
		// ========== getMedName ========== //
		public String getMedName() {return ItemName;}   // getMedName
		// ========== getRestoreHP ========== //
		public int getRestoreHP()  {return restore_hp;} // getRestoreHP
		// ========== getDuration ========== //
}// class
