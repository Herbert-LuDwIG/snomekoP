package pook;

import javax.swing.JOptionPane;

public abstract class PokeBalls {
	// ========== Attributes ========== //
	private int restore_hp;
	private int multiplier;
	private String ItemName;
	
	// ========== HP_Item constructor ========== //
	public PokeBalls(String name, int hp, int mult) {
		ItemName  = name;
		restore_hp = hp;
		multiplier = mult;
	}// HP_Item constructor

	
	
	// ========== Abstract methods ========== //
	public abstract void effect(); // Applies item's effect on the pokemon  
	
	
	// Regular methods
	// ========== heal ========== //
	public void heal() {
		JOptionPane.showMessageDialog(null, "Your pokemon has been healed!");
	}// heal
	
	
	
}// class
