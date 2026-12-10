package pook;

import javax.swing.JOptionPane;

public class Potion extends HP_Item {
	private int restHP;
	private String MedName;
	
	// ========== Berries construct ========== //
	public Potion(String name, int restorehp) {
		super(name, restorehp);
		restHP = restorehp;
		MedName = name;
	}// Berries construct

	@Override
	public void effect(Pokemons pokemon) {
		  if(pokemon.getHP() < pokemon.getMaxHP() && pokemon.getHP() > 0) {
			int before = pokemon.getHP();
		    pokemon.setHP(Math.min(pokemon.getMaxHP(), pokemon.getHP() + restHP));
		    JOptionPane.showMessageDialog(null, pokemon.getName() + " drunk " + MedName + "!\nA bit sour and sweet at the same time!\nRestored health points: " + (pokemon.getHP() - before), "A " + MedName + " was drunk!", JOptionPane.INFORMATION_MESSAGE); 
		  } else {
			  JOptionPane.showMessageDialog(null, pokemon.getName() + " doesn't need a medical attention!", "", JOptionPane.WARNING_MESSAGE);
		  }
		    
		}// resoreHP

}// class
