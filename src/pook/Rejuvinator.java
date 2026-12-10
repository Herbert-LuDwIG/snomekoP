package pook;

import javax.swing.JOptionPane;

public class Rejuvinator extends HP_Item {
	private int restHP;
	private String MedName;
	
	// ========== Berries construct ========== //
	public Rejuvinator(String name, int restorehp) {
		super(name, restorehp);
		restHP = restorehp;
		MedName = name;
	}// Berries construct

	@Override
	public void restoreHP(Pokemons pokemon) {
		  if(pokemon.hp <= 0) {
		    pokemon.hp = pokemon.Maxhp;
		    JOptionPane.showMessageDialog(null, "A bright light shines around " + pokemon.getName()); 
		    JOptionPane.showMessageDialog(null, pokemon.getName() + " back in action and is very angry!"); 
		  } else {
			  JOptionPane.showMessageDialog(null, pokemon.getName() + " still standing!", "", JOptionPane.WARNING_MESSAGE);
		  }
		    
		}// resoreHP

}// class
