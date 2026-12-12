package pook;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class ElectricP extends Pokemons {
	
	
	// ========== ElectricP constructor ========== //
	public ElectricP(int hp, int lvl, int dmgOutput, int sDMGOutput, int def, int sDEF, String type, String name, String way, String rarity, String[][] abilities, String[] abilitiesType, String vuln, String unvuln) {
        super(hp, lvl, dmgOutput, sDMGOutput, def, sDEF, type, name, way, rarity, abilities, abilitiesType, vuln, unvuln);
    }// ElectricP constructor

	
		// ----------------------------------------------------------------------//
		@Override // Evolves the pokemon
		public void evolve(Pokemons pokemon) {
			ImageIcon image2 = pokemon.makeAnImage("EvolutionE");

			switch(pokemon.getName().toLowerCase()) {
		    case "pikachu":    if (pokemon.getLVL() >= 15) pokemon.setImage("raichu");   pokemon.setName("Raichu");   break;
		    // -------------------------------------------------------------------------------- // 1st pokemon
		    case "mareep":     if (pokemon.getLVL() >= 15) pokemon.setImage("flaaffy");  pokemon.setName("Flaaffy");  break;
		    // -------------------------------------------------------------------------------- // 2nd pokemon
		    case "shinx":      if (pokemon.getLVL() >= 15) pokemon.setImage("luxio"); 	 pokemon.setName("Luxio"); 	  break;
		    // -------------------------------------------------------------------------------- // 3rd pokemon  
		    case "electrike":  if (pokemon.getLVL() >= 26) pokemon.setImage("manectric");pokemon.setName("Manectric");break;
		    // -------------------------------------------------------------------------------- // 4th pokemon
			}// switch "pokemon.getName()"
			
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
			        "Lightning bolts are coming out of " + pokemon.getName()
			        + "\n" + hp + " ---> " + pokemon.getHP() + " (HP)"
			        + "\n" + maxhp + " ---> " + pokemon.getMaxHP() + " (Max HP)"
			        + "\n" + dmg + " ---> " + pokemon.getDMG() + " (Damage)"
			        + "\n" + sdmg + " ---> " + pokemon.getSpecialDMG() + " (Special damage)"
			        + "\n" + def + " ---> " + pokemon.getDEF() + " (Defense)"
			        + "\n" + sdef + " ---> " + pokemon.getSpecialDEF() + " (Special defense)",
			        "Evolution!", JOptionPane.INFORMATION_MESSAGE, image2);
		}// evolve


		@Override // Calculates the incoming damage 
		public void injured(double enemyDamage, String attack_type) {
			double damage = enemyDamage; // incoming damage
			int x = 0;
			if(attack_type.equals(getVuln())) {
				damage *= 2; 
			} else if(attack_type.equals(getUnVuln())){
				damage /= 2;
			} else {
				damage = enemyDamage;
			}// calculates flat damage without status effects
			
			
			// --------------------------------//
			if(attack_type.equals("Fire")) {   //
				setStatus("Ignited");		   //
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
				setStatus("None");
			}// if the pokemon is wet than electric type of damage will be greater
			if (getStatus().equals("Ignited")) {
			     x += getUnVuln().equals("Fire") ? 5 : 10;
			     JOptionPane.showMessageDialog(null, getName() + " set on fire!");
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
												"\n Resistance: " + getUnVuln()   +
												"\n ----------------------------" +
												"\n Vulnerabilities: " + getVuln(), 
												"Pokemon's specs", JOptionPane.INFORMATION_MESSAGE, getImage());
											
		}// showInfo
}// class