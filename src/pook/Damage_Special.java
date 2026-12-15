package pook;

import javax.swing.JOptionPane;

public class Damage_Special extends DMG_Booster {
	// ========== Attributes ========== //
	private double bonus;  	 // Item's multiplying booster
	private String ItemName; // Item's name
	private double bonus2;	 // Item's multiplying booster
	
	// ========== Damage_Special constructor ========== //
	public Damage_Special(String name, double mult, String type) {
		super(name, mult, type);
		bonus = mult;
		ItemName = name;
	}// Damage_Special constructor
	
	// ========== Damage_Special constructor ========== //
	public Damage_Special(String name, double mult, double multSpecial, String type) {
		super(name, mult, type);
		bonus = mult;
		ItemName = name;
		bonus2 = multSpecial;
	}// Damage_Special constructor
	

	@Override
	public void effect(Pokemons pokemon) {
		if(pokemon.getFight() && getType().equals("Universal")){
			pokemon.setDMG((int) Math.ceil(pokemon.getDMG() * bonus));
			pokemon.setSpDMG((int) Math.ceil(pokemon.getSpecialDMG() * bonus2));
			JOptionPane.showMessageDialog(null, pokemon.getName() + "'s power is growing up!", ItemName + " was used!", JOptionPane.INFORMATION_MESSAGE);
		// ---------------------------------------------------------------------------------------------------------------------------------------------- // if pokemon.getFight() && type.equals("Universal") 
		} else if(pokemon.getFight() && getType().equals(pokemon.getType())){// if getFight == true
			pokemon.setSpDMG((int) Math.ceil(pokemon.getSpecialDMG() * bonus));
			JOptionPane.showMessageDialog(null, pokemon.getName() + "'s power is growing up!", ItemName + " was used!", JOptionPane.INFORMATION_MESSAGE);
		// ---------------------------------------------------------------------------------------------------------------------------------------------- // if pokemon.getFight() && type.equals(pokemon.getType()) 
		} else if(pokemon.getFight() && !getType().equals(pokemon.getType())){
			JOptionPane.showMessageDialog(null, ItemName + " can not be applied on " + pokemon.getName() + "!\n" + 
												ItemName + " (" + getType() + ") | " + pokemon.getName() + " (" + pokemon.getType() + ")",
												"Warning", JOptionPane.WARNING_MESSAGE);
		// ---------------------------------------------------------------------------------------------------------------------------------------------- // if pokemon.getFight() && !type.equals(pokemon.getType())
		} else if(!pokemon.getFight()){
			JOptionPane.showMessageDialog(null, pokemon.getName() + " is not in a fight at the moment!", "Warning", JOptionPane.WARNING_MESSAGE);
		}// if...else if...else if...else if
	}// effect

	
	
}// class
