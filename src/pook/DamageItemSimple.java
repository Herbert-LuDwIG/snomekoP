package pook;

import javax.swing.JOptionPane;

public class DamageItemSimple extends DMG_Booster {
	// ========== Attributes ========== //
	private double bonus;  	 // Item's multiplying booster
	private String ItemName; // Item's name
	
	
	public DamageItemSimple(String name, double mult) {
		super(name, mult);
		bonus = mult;
		ItemName = name;
	}

	@Override
	public void effect(Pokemons pokemon) {
		if(pokemon.getFight()) {// if getFight == true
			pokemon.setDMG((int) Math.ceil(pokemon.getDMG() * bonus));
		} else {
			JOptionPane.showMessageDialog(null, pokemon.getName() + " is not in a fight at the moment!", "Warning", JOptionPane.WARNING_MESSAGE);
		}// if...else
	}// effect

	
	
}// class
