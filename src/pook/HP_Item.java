package pook;

public abstract class HP_Item {
	// ========== Attributes ========== //
	private int restore_hp;		// How many health this item will restore
	private int duration;		// Item's duration
	private String ItemName;	// Item's name
	
	// ========== HP_Item constructor ========== //
	public HP_Item(String name, int hp, int duration) {
		ItemName  = name;
		restore_hp = hp;
		this.duration = duration;
	}// HP_Item constructor

	
	// ========== Abstract method ========== //
	public abstract void effect(); // Applies item's effect on the pokemon  
	
	
	// Regular methods	
	// get related methods
		// ========== getMedName ========== //
		public String getMedName() {return ItemName;}   // getMedName
		// ========== getRestoreHP ========== //
		public int getRestoreHP()  {return restore_hp;} // getRestoreHP
		// ========== getDuration ========== //
		public int getDuration()   {return duration;}   // getDuration
}// class
