package pook;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.JOptionPane;

public class Reviver extends HP_Item {
	// ========== Attributes ========== //
	//private int restHP;
	private String ItemName;
	private double bonusDMG, bonusDEF;
	
	
	// ========== Reviver construct ========== // (Reviver)
	public Reviver(String name, int restorehp) {
		super(name, restorehp);
		ItemName = name;
	}// Reviver construct (Reviver)

	
	// ========== Reviver construct ========== // (Rejuvenator)
	public Reviver(String name, int restorehp, double bonusDMG, double bonusDEF) {
		super(name, restorehp);
		ItemName = name;
		this.bonusDMG = bonusDMG;
		this.bonusDEF = bonusDEF;
	}// Reviver construct (Rejuvenator)
	
	
	@Override
	public void effect(Pokemons pokemon) {
		  if(pokemon.getHP() <= 0 && ItemName.equals("Reviver")) {
			reviveSound();  
		    pokemon.setHP(pokemon.getMaxHP());
		    pokemon.setImage(pokemon.getName().toLowerCase());
		    JOptionPane.showMessageDialog(null, "A bright light shines around " + pokemon.getName(), "A " + ItemName + " was used!", JOptionPane.INFORMATION_MESSAGE); 
		    JOptionPane.showMessageDialog(null, pokemon.getName() + " is back!"); 
		  
		  // ----------------------------------------------------------------------------------------------------------------------------------------------------------- // if pokemon.getHP() <= 0 && ItemName.equals("Reviver")
		  } else if(pokemon.getFight() && pokemon.getHP() <= 0 && ItemName.equals("Rejuvenator")){
			  reviveSound();
			  pokemon.setHP(pokemon.getMaxHP());
			  pokemon.setImage(pokemon.getName().toLowerCase());
			  pokemon.setDMG((int) Math.ceil(pokemon.getDMG() * bonusDMG));
			  pokemon.setDEF((int) Math.floor(pokemon.getDEF() * bonusDEF));
			  JOptionPane.showMessageDialog(null, "A bright light shines around " + pokemon.getName(), "A " + ItemName + " was used!", JOptionPane.INFORMATION_MESSAGE); 
			  JOptionPane.showMessageDialog(null, pokemon.getName() + " is back and full of power!");   
			  
		  // ----------------------------------------------------------------------------------------------------------------------------------------------------------- // pokemon.getFight() && pokemon.getHP() <= 0 && ItemName.equals("Rejuvinator")
		  } else if(!pokemon.getFight() && pokemon.getHP() <= 0 && ItemName.equals("Rejuvenator")) {
			  reviveSound();
			  pokemon.setHP(pokemon.getMaxHP());
			  pokemon.setImage(pokemon.getName().toLowerCase());
			  JOptionPane.showMessageDialog(null, "A bright light shines around " + pokemon.getName(), "A " + ItemName + " was used!", JOptionPane.INFORMATION_MESSAGE); 
			  JOptionPane.showMessageDialog(null, pokemon.getName() + " is back but without any blessing");
			  
		  // ----------------------------------------------------------------------------------------------------------------------------------------------------------- // !pokemon.getFight() && pokemon.getHP() <= 0 && ItemName.equals("Rejuvinator")
		  } else if(pokemon.getHP() == pokemon.getMaxHP()) {
			     JOptionPane.showMessageDialog(null, pokemon.getName() + " still standing!", "", JOptionPane.WARNING_MESSAGE);
		  }
		  // ----------------------------------------------------------------------------------------------------------------------------------------------------------- // if pokemon.getHP() <= 0 && ItemName.equals("Reviver")
	}// effect
	
	
	
	
	// ========== reviveSound ========== //
			public static void reviveSound() {
				
			    java.net.URL soundURL = HP_Item.class.getResource("/SFX/revive.wav");
			    
			    try (AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL)) {
			        Clip clip = AudioSystem.getClip();
			        clip.open(ais);
			        clip.start();
			        //System.out.println("Length (ms): " + clip.getMicrosecondLength() / 1000);
			        Thread.sleep(clip.getMicrosecondLength() / 1000);
			    } catch (Exception e) {
			        e.printStackTrace();
			    }
			}// reviveSound
	
	
			@Override // Shows item's healing effect
			public String getEffect(HP_Item item) {
				if(item.getMedName().equals("Reviver")) {
					return "Revives the pokemon";
				}// if it is a Reviver
				return "Revives pokemon +20% DMG, +10% DEF";
			}// getEffect
	
	
	
	
	
}// class