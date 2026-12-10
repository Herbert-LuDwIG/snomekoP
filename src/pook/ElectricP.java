package pook;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class ElectricP extends Pokemons {
	
	
	// ========== ElectricP constructor ========== //
	public ElectricP(int hp, int lvl, int dmgOutput, int sDMGOutput, int def, int sDEF, String type,
            String name, String way, String rarity, String[][] abilities, String[] abilitiesType, String vuln, String unvuln) {
        super(hp, lvl, dmgOutput, sDMGOutput, def, sDEF, type, name, way, rarity, abilities, abilitiesType, vuln, unvuln);
    }// ElectricP constructor

	
		// ----------------------------------------------------------------------//
		@Override // Evolves the pokemon
		public void evolve(Pokemons pokemon) {
			ImageIcon image2 = pokemon.makeAnImage("EvolutionE");
			
			int hp = pokemon.getHP();
			int maxhp = pokemon.getMaxHP();
			int dmg = pokemon.getDMG();
			int sdmg = pokemon.getSpecialDMG();
			int def = pokemon.getDEF();
			int sdef = pokemon.getSpecialDEF();
			
			pokemon.setMaxHP(pokemon.getMaxHP() * 2);   
			pokemon.setHP(pokemon.getHP() * 2);
			pokemon.setDMG(pokemon.getDMG() * 2);
			pokemon.setSpDMG(pokemon.getSpecialDMG() * 2);
			pokemon.setDEF((int) Math.floor(pokemon.getDEF() * 1.5));
			pokemon.setSpDEF((int) Math.floor(pokemon.getSpecialDEF() * 1.5));
			
			
			
			JOptionPane.showMessageDialog(null,
			        "Lightning bolts are coming out of " + pokemon.getName()
			        + "\n" + hp + " ---> " + pokemon.getHP() + " (HP)"
			        + "\n" + maxhp + " ---> " + pokemon.getMaxHP() + " (Max HP)"
			        + "\n" + dmg + " ---> " + pokemon.getDMG() + " (Damage)"
			        + "\n" + sdmg + " ---> " + pokemon.getSpecialDMG() + " (Special damage)"
			        + "\n" + def + " ---> " + pokemon.getDEF() + " (Defense)"
			        + "\n" + sdef + " ---> " + pokemon.getSpecialDEF() + " (Special defense)",
			        "Evolution!", JOptionPane.INFORMATION_MESSAGE, image2);
		}// evolve
}// class