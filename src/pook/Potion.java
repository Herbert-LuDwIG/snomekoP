package pook;

import javax.swing.JOptionPane;

public class Potion extends HP_Item {
	// ========== Attributes ========== //
	private int restHP;
	private String MedName;
	
	// ========== Potion construct ========== //
	public Potion(String name, int restorehp) {
		super(name, restorehp);
		restHP = restorehp;
		MedName = name;
	}// Potion construct

	@Override // Applies the item's effect on the pokemon
	public void effect(Pokemons pokemon) {
		  if(pokemon.getHP() < pokemon.getMaxHP() && pokemon.getHP() > 0) {
			int before = pokemon.getHP();
		    pokemon.setHP(Math.min(pokemon.getMaxHP(), pokemon.getHP() + restHP));
		    if(pokemon.getHP() > (pokemon.getMaxHP() * 0.5)) {
		    	pokemon.setImage(pokemon.getName().toLowerCase());
		    }// hp >= 50%
		    JOptionPane.showMessageDialog(null, pokemon.getName() + " drunk " + MedName + "!\nA bit sour and sweet at the same time!\nRestored health points: " + (pokemon.getHP() - before), "A " + MedName + " was drunk!", JOptionPane.INFORMATION_MESSAGE); 
		  } else {
			  JOptionPane.showMessageDialog(null, pokemon.getName() + " doesn't need a medical attention!", "", JOptionPane.WARNING_MESSAGE);
		  }// if pokemon is in a demand of healing and not dead 
		}// resoreHP

	@Override // Shows item's healing effect
	public String getEffect(HP_Item item) {
		return Integer.toString(item.restore_hp);
	}// getEffect

}// class
