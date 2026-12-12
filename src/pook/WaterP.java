package pook;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class WaterP extends Pokemons {
	// ========== Attributes ========== //
	private String UnVuln2;
	private String Vuln2;
	
	// ========== WaterP constructor ========== //
	public WaterP(int hp, int lvl, int dmgOutput, int sDMGOutput, int def, int sDEF, String type, String name, String way, String Rarity, String[][] abilities, String[] abilitiesType, String vuln,String vuln2, String unVuln, String unVuln2) {
		super(hp, lvl, dmgOutput, sDMGOutput, def, sDEF, type, name, way, Rarity, abilities, abilitiesType, vuln, unVuln);
		Vuln2 = vuln2;
		UnVuln2 = unVuln2;
	}// WaterP constructor
	// vuln: electrical, grass | unvuln: water, fire
	
	
	
	@Override // Evolves the pokemon
	// ========== evolve ========== //
	public void evolve(Pokemons pokemon) {
		ImageIcon image2 = pokemon.makeAnImage("EvolutionW");
		
		switch (pokemon.getName().toLowerCase()) {
	    case "squirtle":   if (pokemon.getLVL() >= 16) { pokemon.setImage("wartortle"); pokemon.setName("Wartortle"); } break;
	    // ---------------------------------------------------------------------------------------------------------------------- // 1st pokemon
	    case "mudkip":     if (pokemon.getLVL() >= 16) { pokemon.setImage("marshtomp"); pokemon.setName("Marshtomp"); } break;
	    // ---------------------------------------------------------------------------------------------------------------------- // 2nd pokemon
	    case "magikarp":   if (pokemon.getLVL() >= 20) { pokemon.setImage("gyarados"); pokemon.setName("Gyarados"); } break;
	    // ---------------------------------------------------------------------------------------------------------------------- // 3rd pokemon
	    case "totodile":   if (pokemon.getLVL() >= 18) { pokemon.setImage("croconaw"); pokemon.setName("Croconaw"); } break;
	    // ---------------------------------------------------------------------------------------------------------------------- // 4th pokemon
		} // switch "pokemon.getName()"
		
		int hp = pokemon.getHP();
		int maxhp = pokemon.getMaxHP();
		int dmg = pokemon.getDMG();
		int sdmg = pokemon.getSpecialDMG();
		int def = pokemon.getDEF();
		int sdef = pokemon.getSpecialDEF();
		
		pokemon.setMaxHP(pokemon.getMaxHP() * 2);   
		pokemon.setHP(pokemon.getHP() * 2);
		pokemon.setDMG((int) Math.floor(pokemon.getSpecialDEF() * 1.75));
		pokemon.setSpDMG((int) Math.floor(pokemon.getSpecialDEF() * 1.75));
		pokemon.setDEF((int) Math.floor(pokemon.getDEF() * 1.25));
		pokemon.setSpDEF((int) Math.floor(pokemon.getSpecialDEF() * 1.25));
		
		JOptionPane.showMessageDialog(null,
		        "Clouds are gathering above " + pokemon.getName()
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



	@Override // Calculates the incoming damage 
	public void injured(double enemyDamage, String attack_type) {
		double damage = enemyDamage; // incoming damage
		int x = 0;
		if(attack_type.equals(getVuln()) || attack_type.equals(getVuln2())) {
			damage *= 2; 
		} else if(attack_type.equals(getUnVuln()) || attack_type.equals(getUnVuln2())){
			damage /= 2;
		} else {
			damage = enemyDamage;
		}// calculates flat damage without status effects
		
		
		// --------------------------------//
		if(attack_type.equals("Fire")) {   //
										   //
		}// if attack_type is Fire		   //
		// --------------------------------//
		if(attack_type.equals("Grass")) {  //
			setStatus("Poisened");		   //
		}// if attack_type is Grass		   //
		// --------------------------------//
		if(attack_type.equals("Water")) {  //
			                			   //
		}// if attack_type is Water		   //
		// --------------------------------//
		// sets on the status effects
		
		if(getStatus().equals("Wet") && attack_type.equals("Electrical")) {
			damage *= 1.5;
		}// if the pokemon is wet than electric type of damage will be greater
		if (getStatus().equals("Ignited")) {
		     x += getUnVuln().equals("Fire") ? 5 : 10;
		     JOptionPane.showMessageDialog(null, getName() + " is set on fire!");
		}// if Ignited
		if (getStatus().equals("Poisened")) {
		     x += (int) Math.ceil(getMaxHP() * (getUnVuln().equals("Grass") ? 0.05 : 0.10));
		     JOptionPane.showMessageDialog(null, getName() + " is poisened!");
		}// if Poisened
		// calculates damage with status effects
		
		damageSound();
	    int hpbefore = getHP();
	    setHP((int) Math.floor(getHP() - (damage + x)));
	    JOptionPane.showMessageDialog(null, getName() + " has lost " + (getHP() - hpbefore));
	    
	    if(getHP() <= 0) {
	    	setHP(0);
	    	JOptionPane.showMessageDialog(null, getName() + " has been defeated!", "Oh no!", JOptionPane.ERROR_MESSAGE);
	    } else if(getHP() <= (getMaxHP() * 0.5)){// if hp <= 0
	    	setImage("Despair" + getName());
	    }// if...else if 
	}// injured 



	@Override
	// ========== showInfo ========== //
	public void showInfo() {
		JOptionPane.showMessageDialog(null, "|===== Pokemon statistics =====|\n" + 
											"\n Name: " + getName() + 
											"\n ----------------------------" +
											"\n Rarity: " + getRarity() + 
											"\n ----------------------------" +
											"\n Level: " + getLVL() + 
											"\n ----------------------------" +
											"\n Health Points: " + getHP() + "/" + getMaxHP() +
											"\n ----------------------------" +
											"\n" + getAbilities()[0][0] + ": "+ getDMG() + " (" + getAbilitiesType()[0] + ")" +
											"\n ----------------------------" +
											"\n" + getAbilities()[1][0] + ": "+ getSpecialDMG() + " (" + getAbilitiesType()[1] + ")" + 
											"\n ----------------------------" +
											"\n" + getAbilities()[2][0] + ": "+ getAbilities()[2][1] + " (" + getAbilitiesType()[2] + ")" + 
											"\n ----------------------------" +
											"\n Elemental defense: " + getSpecialDEF() + " (" + getType() + ")" + 
											"\n ----------------------------" +
											"\n Defense: " + getDEF() + 
											"\n ----------------------------" +
											"\n Resistance: " + getUnVuln() + (getUnVuln2().equals(null) ? "" : " " + UnVuln2) +
											"\n ----------------------------" +
											"\n Vulnerabilities: " + getVuln()+ (getVuln2().equals(null) ? "" : " " + Vuln2), 
											"Pokemon's specs", JOptionPane.INFORMATION_MESSAGE, getImage());
										
	}// showInfo

}
