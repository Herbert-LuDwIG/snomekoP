package pook;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class WaterP extends Pokemons {
	// ========== Attributes ========== //
	private String UnVuln2;
	private String Vuln2;
	
	// ========== WaterP constructor ========== //
	public WaterP(int hp, int lvl, int dmgOutput, int sDMGOutput, int def, int sDEF, String type, String name,
			String way, String Rarity, String[][] abilities, String[] abilitiesType, String vuln,String vuln2, String unVuln, String unVuln2) {
		super(hp, lvl, dmgOutput, sDMGOutput, def, sDEF, type, name, way, Rarity, abilities, abilitiesType, vuln, unVuln);
		Vuln2 = vuln2;
		UnVuln2 = unVuln2;
	}// WaterP constructor
	// vuln: electrical, grass | unvuln: water, fire
	
	
	
	@Override
	// ========== evolve ========== //
	public void evolve(Pokemons pokemon) {
		ImageIcon image2 = pokemon.makeAnImage("EvolutionW");
		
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
	
	
	// ========== getVuln2 ========== //
	public String getVuln2()     {return Vuln2;}	// getVuln2
	// ========== getUnVuln2 ========== //
	public String getUnVuln2()   {return UnVuln2;}  // getUnVuln2

}
