package pook;

import javax.swing.JOptionPane;

public class Damage_Item_Simple extends DMG_Booster {
	// ========== Attributes ========== //
	private double bonus;  	 // Item's multiplying booster
	private String ItemName; // Item's name
	
	// =========== Damage_Item_Simple constructor ========== //
	public Damage_Item_Simple(String name, double mult, String type) {
		super(name, mult, type);
		bonus = mult;
		ItemName = name;
	}// Damage_Item_Simple constructor

	
	
	@Override
	public void effect(Pokemons pokemon) {
		if(pokemon.getFight()) {// if getFight
			pokemon.setDMG((int) Math.ceil(pokemon.getDMG() * bonus));
			JOptionPane.showMessageDialog(null, pokemon.getName() + "'s power is growing up!", ItemName + " was used!", JOptionPane.INFORMATION_MESSAGE);
		} else {
			JOptionPane.showMessageDialog(null, pokemon.getName() + " is not in a fight at the moment!", "Warning", JOptionPane.WARNING_MESSAGE);
		}// if...else
	}// effect
	
	
	
	
}// class