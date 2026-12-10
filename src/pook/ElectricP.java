package pook;

import javax.swing.JOptionPane;

public class ElectricP extends Pokemons {
	
	
	// ========== ElectricP constructor ========== //
	public ElectricP(int hp, int lvl, int dmgOutput, int sDMGOutput, int def, int sDEF, String type,
            String name, String way, String rarity, String[][] abilities, String[] abilitiesType, String vuln, String unvuln) {
        super(hp, lvl, dmgOutput, sDMGOutput, def, sDEF, type, name, way, rarity, abilities, abilitiesType, vuln, unvuln);
    }// ElectricP constructor

	
	
	
	
	// @Override methods
		@Override // Calculates the damage output
		public double attack(int def) {
	        double damage = (((2.0 * getLVL() / 5 + 2) * getDMG() / def) / 50) * 1.5 + 2;
	        double random = 0.85 + Math.random() * 0.15;
	        return Math.floor(damage * random);
	    }// attack
	// ----------------------------------------------------------------------//
		@Override // Shows information about the pokemon
		public void showInfo() {
			JOptionPane.showMessageDialog(null, "|===== Pokemon statistics =====|\n" + 
												"\n Name: " + getName() + 
												"\n ----------------------------" +
												"\n Level: " + getLVL() + 
												"\n ----------------------------" +
												"\n Health Points: " + getHP() +
												"\n ----------------------------" +
												"\n Physical damage: " + getDMG() +
												"\n ----------------------------" +
												"\n Elemental damage: " + getSpecialDMG()  + " (" + getType() + ")" + 
												"\n ----------------------------" +
												"\n Elemental defense: " + getSpecialDEF() + " (" + getType() + ")" + 
												"\n ----------------------------" +
												"\n Defense: " + getDEF() + 
												"\n ----------------------------" +
												"\n Resistance (Elemental): " + getUnVuln() + 
												"\n ----------------------------" +
												"\n Vulnerabilities: " + getVuln(), "Pokemon's specs", JOptionPane.INFORMATION_MESSAGE, getImage());
											
		}// showInfo
		// ----------------------------------------------------------------------//

}
