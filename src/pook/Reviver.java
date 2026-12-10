package pook;

import javax.swing.JOptionPane;

public class Reviver extends HP_Item {
	//private int restHP;
	private String ItemName;
	
	// ========== Berries construct ========== //
	public Reviver(String name, int restorehp) {
		super(name, restorehp);
		ItemName = name;
	}// Berries construct

	@Override
	public void effect(Pokemons pokemon) {
		  if(pokemon.getHP() <= 0) {
		    pokemon.setHP(pokemon.getMaxHP());
		    JOptionPane.showMessageDialog(null, "A bright light shines around " + pokemon.getName(), "A " + ItemName + " was used!", JOptionPane.INFORMATION_MESSAGE); 
		    JOptionPane.showMessageDialog(null, pokemon.getName() + " back in action and is very angry!"); 
		  } else {
			  JOptionPane.showMessageDialog(null, pokemon.getName() + " still standing!", "", JOptionPane.WARNING_MESSAGE);
		  }
		    
		}// resoreHP

	
	
}// class
