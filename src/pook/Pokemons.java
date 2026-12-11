package pook;

import java.awt.Image;
import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public abstract class Pokemons {
	// ========== Attributes ========== //
	private int hp;									 // Pokemon's health
	private int Maxhp;								 // Pokemon's max hp
	private int Basehp;								 // Base value of hp
	private int dmgOutput; 							 // Pokemon's damage 
	private int BasedmgOutput; 						 // Base value of dmgOutput
	private int SpecialdmgOutput; 					 // Pokemon's special damage 
	private int BaseSpecialDEF; 					 // Base value of SpecialDEF
	private int SpecialDEF; 						 // Resistance against special type of damage
	private int BaseSpecialdmgOutput; 				 // Base value of SpecialdmgOutput
	private int LVL = 1;  							 // Pokemon's level
	private int LVLpoints = 0;						 // Level points to get a new level
	private int DEF;	   							 // Resistance against physical type of damage
	private int BaseDEF;	   						 // Base value of DEF
	private String type;   							 // Pokemon's type (Electrical, Grass, Fire, Water)
	private String name;  							 // Pokemon's name
	private String Rarity;							 // Pokemon's rarity (Common, Rare, Epic, Legendary)
	private String Vuln;							 // Pokemon's weakness to a specific type of attack
	private String UnVuln;							 // Pokemon's resistance to a specific type of attack;
	protected ImageIcon image;						 // Image for the pokemon
	private String status;							 // Pokemon's status effect
	private boolean inFight = false;				 // Is the pokemon in the fight
	private String[][] abilities; 					 // Contains pokemon's abilities and abilities' damage
	private String[] abilitiesType;	  				 // Contains type of abilities (Electrical, Grass, Fire, Water)
	
	
	
	// ========== Pokemons constructor ========== //
	public Pokemons(int hp, int lvl, int dmgOutput, int sDMGOutput, int def, int sDEF, String type, String name, String way, String Rarity, String[][] abilities, String[] abilitiesType, String vuln, String unVuln) {
		Vuln = vuln;
		UnVuln = unVuln;
	    status = "None";
		Maxhp = Basehp = this.hp = hp;
	    LVL = lvl;
	    BasedmgOutput = this.dmgOutput = dmgOutput;
	    BaseSpecialdmgOutput = SpecialdmgOutput = sDMGOutput;
	    BaseDEF = DEF = def;
	    BaseSpecialDEF = SpecialDEF = sDEF;
	    this.type = type;
	    this.name = name;
	   	this.abilities = abilities;
	   	this.abilitiesType = abilitiesType;
	    this.Rarity = Rarity;
	    
	    image = makeAnImage(way);  
	} // Pokemons constructor




	// ========== Abstract methods ========== //
	public abstract void evolve(Pokemons pokemon);			  				// Evolution of pokemon
	public abstract void injured(double enemyDamage, String attack_type);   //
	
	
	// Regular methods
	// ========== FreePokemon ========== // 
	public void FreePokemon() {
		JOptionPane.showMessageDialog(null, getName() + " was released from your team!" + "\nBye bye " + getName() + "!");
	}// FreePokemon
	
	// ========== lvlUp ========== //
	public void lvlUp(Pokemons pokemon) {
		if(pokemon.getLVLpoints() >= Math.pow(LVL + 1, 3)) {
			LVL++;
			pokemon.setMaxHP(pokemon.getMaxHP() + StatUp(Basehp));
			pokemon.setDMG(pokemon.getDMG() + StatUp(BasedmgOutput));
			pokemon.setSpDMG(pokemon.getSpecialDMG() + StatUp(BaseSpecialdmgOutput));
			pokemon.setDEF(pokemon.getDEF() + StatUp(BasedmgOutput));
			pokemon.setSpDEF(pokemon.getSpecialDEF() + StatUp(BaseSpecialdmgOutput));
			
			if (LVL >= 40) {
			    Rarity = "Legendary";
			} else if (LVL >= 20) {
			    Rarity = "Epic";
			}
			
		} else {	
			double x = Math.pow(LVL, 3);
			double x2 = Math.pow(LVL + 1, 3);
			JOptionPane.showMessageDialog(null, "LVL points to level up " + LVL + " ===> " + (LVL+1) + ": \n" + (x2 - x), "Not enough points!", JOptionPane.ERROR_MESSAGE);
		}
	}//lvlUp
	
	// ========== StatUp ========== //
	public int StatUp(int base) {
		return (base * LVL) / 50;
	}// StatUp
	
	// ========== makeAnImage ========== // 
	public ImageIcon makeAnImage(String way) {
			if(!way.endsWith(".jpg")) {
				way += ".jpg";
			}
			URL Resource = getClass().getResource("/images/" + way);
			if(Resource != null) {
				return new ImageIcon(new ImageIcon(Resource).getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH));
			} else {
				JOptionPane.showMessageDialog(null, "Can not find any images: " + way, "Warning", JOptionPane.WARNING_MESSAGE);
				return null;
			}
	}// makeAnImage	
	
	// ========== damageSound ========== //
	public void damageSound() {
		String sound = "";
		int x = Pokedatnis.rand.nextInt(2);
		switch(x) {
		case 0: sound = "/SFX/damage1.wav"; break;
		case 1: sound = "/SFX/damage2.wav"; break;
		}// switch "x"
		
	    try {
	        java.net.URL soundURL = ElectricP.class.getResource(sound); 		// Searches sound 
	        AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL);	// Does some stuff
	        Clip clip = AudioSystem.getClip();									// Clip stuff
	        clip.open(ais);
	        clip.start();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }// try...catch
	}// damageSound
	
	// ========== attack ========== // Pocket monster will attack with its ability 
	public double attack(int def, int DMGOutput) {
        double damage = (((2.0 * getLVL() / 5 + 2) * DMGOutput / def) / 50) * 1.5 + 2;
        double random = 0.85 + Math.random() * 0.15;
        return Math.floor(damage * random);
    }// attack
	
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
											"\n Resistance: " + getUnVuln() + 
											"\n ----------------------------" +
											"\n Vulnerabilities: " + getVuln(), "Pokemon's specs", JOptionPane.INFORMATION_MESSAGE, getImage());
										
	}// showInfo
	
	
	//get related methods
	// ========== getHP ========== //
	public int getHP() 		{return hp;}	    			  // getHP
	// ========== getHP ========== //
	public int getMaxHP() 		{return Maxhp;}	    		  // getMaxHP
	// ========== getDMG ========== //
	public int getDMG() 	{return dmgOutput;} 			  // getDMG
	// ========== getLVL ========== //
	public int getLVL() 	{return LVL;}       			  // getlLVL
	// ========== getLVL ========== //
	public int getLVLpoints() 	{return LVLpoints;}      	  // getLVLpoints
	// ========== getDEF ========== //
	public int getDEF() 	{return DEF;}	    			  // getDEF
	// ========== getName ========== //
	public String getName() {return name;}	    			  // getName
	// ========== getType ========== //
	public String getType() {return type;}	    			  // getType
	// ========== getStatus ========== //
	public String getStatus() {return status;}  			  // getStatus
	// ========== getSpecialDMG ========== //
	public int getSpecialDMG()  {return SpecialdmgOutput;}	  // getSpecialDMG
	// ========== getSpecialDEF ========== //
	public int getSpecialDEF()  {return SpecialDEF;}		  // getSpecialDEF
	// ========== getVuln ========== //
	public String getVuln()     {return Vuln;}				  // getVuln
	// ========== getUnVuln ========== //
	public String getUnVuln()   {return UnVuln;}			  // getUnVuln
	// ========== getImage ========== //
	public ImageIcon getImage() {return image;}				  // getImage
	// ========== getRarity ========== //
	public String getRarity() {return Rarity;}				  // getRarity
	// ========== getRarity ========== //
	public boolean getFight() {return inFight;}				  // getFight
	// ========== getAbilities ==========
	public String[][] getAbilities(){return abilities;}		  // getAbilities
	// ========== getAbilities ==========
	public String[] getAbilitiesType(){return abilitiesType;} // getAbilities
	// ========== getLVLPoints ========== //
	public int getLVLPoints() {return LVLpoints;} 			  // getLVLPoints
	
	//set related methods
	// ========== setName ========== //
	public void setName(String name) {this.name = name;}		     // setName
	// ========== setStatus ========== //
	public void setStatus(String status) {this.status = status;}     // setStatus
	// ========== setHP ========== //
	public void setHP(int hp) {this.hp = hp;} 					     // setHP
	// ========== setHP ========== //
	public void setMaxHP(int Maxhp) {this.Maxhp = Maxhp;} 		     // setMaxHP
	// ========== setDEF ========== //
	public void setDEF(int DEF) {this.DEF = DEF;} 		 	 	     // setDEF
	// ========== setSpDEF ========== //
	public void setSpDEF(int sDEF) {this.SpecialDEF = sDEF;} 	     // setSpDEF
	// ========== setDMG ========== //
	public void setDMG(int DMG) {this.dmgOutput = DMG;} 		     // setDMG
	// ========== setLVLPoints ========== //
	public void setLVLPoints(int points) {this.LVLpoints += points;} // setLVLPoints
	// ========== setSpDMG ========== //
	public void setSpDMG(int sDMG) {this.SpecialdmgOutput = sDMG;}   // setSpDMG
	// ========== setImage ========= // 
	public ImageIcon setImage(String way) {
	    ImageIcon image2 = makeAnImage(way);
	    if (image2 != null) image = image2;
		return image2;   
	}																 // setImage
	// ========== setFight ========== //
	public void setFight(boolean x){
		inFight = x;
		if(inFight) {
			setImage(getName().toLowerCase() + "InFight");
		} else {
			if(getHP() <= (getMaxHP() * 0.5)){// if hp <= 0
		    	setImage("Despair" + getName());
			} else if(getHP() > (getMaxHP() * 0.5)) {
				setImage(getName().toLowerCase());
			}
		}// if InFight 																 
	}																// setFight



}// class