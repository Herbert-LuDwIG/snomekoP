package pook;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.JOptionPane;

public class ElectricP extends Pokemons {
	// ========== Attributes ========== //
	private int SpecialDMG;
	private int SpecialDEF;
	
	
	// ========== ElectricP constructor ========== //
	public ElectricP(int hp, int lvl, int dmgOutput, int sDMGOutput, int def, int sDEF, String type, String name,
			String evolution, String way) {
		super(hp, lvl, dmgOutput, sDMGOutput, def, sDEF, type, name, evolution, way);
		SpecialDMG = sDMGOutput;
		SpecialDEF = sDEF;
	}// ElectricP constructor

	// @Override methods
		@Override // Calculates the damage output
		public double attack(int def) {
			double damage = (((2.0 * LVL / 5 + 2)* dmgOutput / def) / 50) * 1.5 + 2;   // Formula for damage calculation 
			double random = 0.85 + Math.random() * 0.15;						 // From 0.85 to 1
			System.out.println(Math.ceil(damage * random));
			return Math.floor(damage * random);									 // Damage * random
		}// attack
		// ----------------------------------------------------------------------//
		@Override // Uses sound when the pokemon is injured
		public double injured(double damage) {
			hp -= damage;
			
		    try {
		        java.net.URL soundURL = ElectricP.class.getResource("/SFX/ring.wav"); // Searches sound 
		        AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL);	  // Does some stuff
		        Clip clip = AudioSystem.getClip();									  // Clip stuff
		        clip.open(ais);
		        clip.start();
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    
		    return hp;
		}// injured 
		// ----------------------------------------------------------------------//
		@Override // Shows information about the pokemon
		public void showInfo() {
			JOptionPane.showMessageDialog(null, "|===== Pokemon statistics =====|\n" + 
												"\n Name: " + name + 
												"\n ----------------------------" +
												"\n Level: " + LVL + 
												"\n ----------------------------" +
												"\n Health Points: " + hp +
												"\n ----------------------------" +
												"\n Physical damage: " + dmgOutput +
												"\n ----------------------------" +
												"\n Elemental damage: " + SpecialDMG  + " (" + type + ")" + 
												"\n ----------------------------" +
												"\n Elemental defense: " + SpecialDEF + " (" + type + ")" + 
												"\n ----------------------------" +
												"\n Defense: " + DEF + 
												"\n ----------------------------" +
												"\n Defense (Elemental): Electrical damage" + 
												"\n ----------------------------" +
												"\n Vulnerabilities: Grass damage", "Pokemon's specs", JOptionPane.INFORMATION_MESSAGE, image);
											
		}// showInfo
		// ----------------------------------------------------------------------//

}
