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
	public void restoreHP(Pokemons pokemon) {
		  if(pokemon.hp != pokemon.Maxhp) {
			int before = pokemon.getHP();
		    pokemon.hp = Math.min(pokemon.Maxhp, pokemon.hp + restHP);

		    JOptionPane.showMessageDialog(null, pokemon.getName() + " drunk " + MedName + "!\nA bit sour and sweet at the same time!\nRestored health points: " + (pokemon.hp - before)); 
		  } else {
			  JOptionPane.showMessageDialog(null, pokemon.getName() + " doesn't need a medical attention!", "", JOptionPane.WARNING_MESSAGE);
		  }
		    
		}// resoreHP

}// class
