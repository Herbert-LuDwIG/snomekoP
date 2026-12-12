package pook;

import javax.swing.JOptionPane;

public class Berries extends HP_Item {
	// ========== Attributes ========== //
	private int restHP;
	private String MedName;
	
	// ========== Berries construct ========== //
	public Berries(String name, int restorehp) {
		super(name, restorehp);
		restHP = restorehp;
		MedName = name;
	}// Berries construct

	@Override // Applies the item's effect on the pokemon
	public void effect(Pokemons pokemon) {
	  if(pokemon.getHP() < pokemon.getMaxHP() && pokemon.getHP() > 0) {
		int before = pokemon.getHP();
		HP_Item.healSound();
	    pokemon.setHP(Math.min(pokemon.getMaxHP(), pokemon.getHP() + restHP));
	    if(pokemon.getHP() > (pokemon.getMaxHP() * 0.5)) {
	    	pokemon.setImage(pokemon.getName().toLowerCase());
	    }// hp >= 50%
	    JOptionPane.showMessageDialog(null, pokemon.getName() + " ate " + MedName + "!\nYummy!\nRestored health points: " + (pokemon.getHP() - before), "A " + MedName + " was eaten!", JOptionPane.INFORMATION_MESSAGE); 
	   
	  } else if(pokemon.getHP() == pokemon.getMaxHP()){
		  JOptionPane.showMessageDialog(null, pokemon.getName() + " doesn't need a medical attention!", "Oh no!", JOptionPane.WARNING_MESSAGE);
	  // 
	  } else if(pokemon.getHP() <= 0) {
		  JOptionPane.showMessageDialog(null, pokemon.getName() + " needs a special item!", "Oh no!", JOptionPane.WARNING_MESSAGE);
	  }
	}// effect

	@Override // Shows item's healing effect
	public String getEffect(HP_Item item) {
		return Integer.toString(item.restore_hp);
	}// getEffect

}// class
