package pook;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class FireP extends Pokemons {
	// ========== Attributes ========== //
	private String UnVuln2;
	
	// ========== FireP constructor ========== //
	public FireP(int hp, int lvl, int dmgOutput, int sDMGOutput, int def, int sDEF, String type, String name, String way, String Rarity, String[][] abilities, String[] abilitiesType, String vuln, String unVuln, String unVuln2) {
		super(hp, lvl, dmgOutput, sDMGOutput, def, sDEF, type, name, way, Rarity, abilities, abilitiesType, vuln, unVuln);
		UnVuln2 = unVuln2;
	}// FireP constructor
	// vuln: water | unvuln: fire, grass
	
	

	

	@Override // Evolves the pokemon
	public void evolve(Pokemons pokemon) {
		ImageIcon image2 = pokemon.makeAnImage("EvolutionF");
		String name = pokemon.getName();
		
		if (pokemon.getName().equals("Charmeleon") || pokemon.getName().equals("Quilava") || pokemon.getName().equals("Combusken") || pokemon.getName().equals("Ninetales")) { 
		    JOptionPane.showMessageDialog(null, name + " can't evolve");
		    return;
		}// if name.equals(name)
		
		switch(pokemon.getName().toLowerCase()) {
	    case "charmander": if (pokemon.getLVL() >= 16 && pokemon.getName().equals("Charmander")) { pokemon.setImage("charmeleon"); pokemon.setName("Charmeleon"); } else { JOptionPane.showMessageDialog(null, "Not enough LVL");} break;
	    // ---------------------------------------------------------------------------------------------------------------------- // 1st pokemon
	    case "cyndaquil":  if (pokemon.getLVL() >= 14 && pokemon.getName().equals("Cyndaquil")) { pokemon.setImage("quilava"); pokemon.setName("Quilava"); } else { JOptionPane.showMessageDialog(null, "Not enough LVL");} break;
	    // ---------------------------------------------------------------------------------------------------------------------- // 2nd pokemon
	    case "torchic":    if (pokemon.getLVL() >= 16 && pokemon.getName().equals("Torchic")) { pokemon.setImage("combusken"); pokemon.setName("Combusken"); } else { JOptionPane.showMessageDialog(null, "Not enough LVL");} break;
	    // ---------------------------------------------------------------------------------------------------------------------- // 3rd pokemon
	    case "vulpix":     if (pokemon.getLVL() >= 16 && pokemon.getName().equals("Vulpix")) { pokemon.setImage("ninetales"); pokemon.setName("Ninetales"); } else { JOptionPane.showMessageDialog(null, "Not enough LVL");} break;
	    // ---------------------------------------------------------------------------------------------------------------------- // 4th pokemon
		}// switch "pokemon.getName()"
		
		if (pokemon.getName().equals(name)) { 
		    JOptionPane.showMessageDialog(null, name + " can't evolve yet (level " + pokemon.getLVL() + ").");
		    return;
		}
		
		int hp = pokemon.getHP();
		int maxhp = pokemon.getMaxHP();
		int dmg = pokemon.getDMG();
		int sdmg = pokemon.getSpecialDMG();
		int def = pokemon.getDEF();
		int sdef = pokemon.getSpecialDEF();
		
		pokemon.setMaxHP(pokemon.getMaxHP() * 2);   
		pokemon.setHP(pokemon.getHP() * 2);
		pokemon.setDMG((int) Math.floor(pokemon.getDMG() * 1.75));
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
		        + "\n" + sdef + " ---> " + pokemon.getSpecialDEF() + " (Special defense)"
		        +"\n" + name + " ---> " + pokemon.getName(),
		        "Evolution!", JOptionPane.INFORMATION_MESSAGE, image2);
	}// evolve

	@Override // Calculates the incoming damage 
	public void injured(double enemyDamage, String attack_type) {
		double damage = enemyDamage; // incoming damage
		int x = 0;
		if(attack_type.equals(getVuln())) {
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
			setStatus("Wet");			   //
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
	    JOptionPane.showMessageDialog(null, getName() + " has lost " + (hpbefore - getHP()));;
	    
	    if(getHP() <= 0) {
	    	setHP(0);
	    	JOptionPane.showMessageDialog(null, getName() + " has been defeated!", "Oh no!", JOptionPane.ERROR_MESSAGE);
	    } else if(getHP() <= (getMaxHP() * 0.5)){// if hp <= 0
	    	setImage("Despair" + getName());
	    }// if...else if 
	}// injured 
	
	// ========== getUnVuln2 ========== //
	public String getUnVuln2()   {return UnVuln2;}  // getUnVuln2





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
											"\n Vulnerabilities: " + getVuln(), 
											"Pokemon's specs", JOptionPane.INFORMATION_MESSAGE, getImage());
										
	}// showInfo
}// class
