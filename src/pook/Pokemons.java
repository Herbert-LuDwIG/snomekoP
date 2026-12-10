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
	protected int hp;									 // Pokemon's health
	protected int Maxhp;								 // Pokemon's max hp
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
	private ImageIcon image;						 // Image for the pokemon
	private String status;							 // Pokemon's status effect
	private String[][] abilities = new String[3][2]; // Contains pokemon's abilities and abilities' damage
	private String[] abilitiesType = new String[3];	 // Contains type of abilities (Electrical, Grass, Fire, Water)
	
	//private int evlMULT;   							// Damage, health points and resistance multiplying
	//private String evolution;			// Name of pokemon's evolution
	
	
	
	// ========== Pokemons constructor ========== //
	public Pokemons(int hp, int lvl, int dmgOutput, int sDMGOutput, int def, int sDEF, String type, String name, String way, String Rarity, String[][] abilities, String[] abilitiesType, String vuln, String unVuln) {
		Vuln = vuln;
		UnVuln = unVuln;
	    status = "None";
		Basehp = this.hp = hp;
		Maxhp = hp;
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
	public abstract double attack(int def); 		 // Pocket monster will attack with its ability
	public abstract void showInfo(); 				 // Shows actual information about the pokemon
	
	
	
	
	// Regular methods
	// ========== evolve ========== //
	public void evolve() {
		JOptionPane.showMessageDialog(null, "Your pokemon has been evolved!");
	}// evolve

	// ========== FreePokemon ========== // 
	public void FreePokemon() {
		JOptionPane.showMessageDialog(null, getName() + " was released from your team!"
													  + "\nBye bye " + getName() + "!");
	}// FreePokemon
	
	// ========== lvlProgress ========== //
	public void lvlProgress() {
		double x = Math.pow(LVL, 3);
		double x2 = Math.pow(LVL + 1, 3);
		JOptionPane.showMessageDialog(null, "LVL points to level up " + LVL + " ===> " + (LVL+1) + ": \n" + (x2 - x));
	}// lvlProgress
	
	// ========== lvlUp ========== //
	public void lvlUp() {
		LVL++;
		Maxhp += StatUp(Basehp);
		dmgOutput += StatUp(BasedmgOutput);
		SpecialdmgOutput += StatUp(BaseSpecialdmgOutput);
		DEF += StatUp(BaseDEF);
		SpecialDEF += StatUp(BaseSpecialDEF);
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
	
	public double injured(double enemyDamage, String attack_type) {
		double damage = enemyDamage; // incoming damage
		
		if(attack_type.equals(Vuln)) {
			damage *= 2; 
		} else if(attack_type.equals(UnVuln)){
			damage /= 2;
		} else {
			damage = enemyDamage;
		}// calculates flat damage without status effects
		
		if(status.equals("Wet") && attack_type.equals("Electrical")) {
			damage *= 1.5;
		}// if the pokemon is wet than electric type of damage will be greater
		
		
		if (status.equals("Ignited")) {
		    hp -= UnVuln.equals("Fire") ? 5 : 10;
		}// if Ignited
		if (status.equals("Poisened")) {
		    hp -= hp * (UnVuln.equals("Grass") ? 0.05 : 0.10);
		}// if isPoisened
		
		damageSound();
	    
	    hp -= damage;
	    
	    if(hp <= 0) {
	    	hp = 0;
	    	JOptionPane.showMessageDialog(null, getName() + " has been defeated!", "Oh no!", JOptionPane.ERROR_MESSAGE);
	    }// if hp <= 0
	    
	    return hp;
	}// injured 
	
	// ========== damageSound ========== //
	private void damageSound() {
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
	
	
	//get related methods
	// ========== getHP ========== //
	public int getHP() 		{return hp;}	    			// getHP
	// ========== getDMG ========== //
	public int getDMG() 	{return dmgOutput;} 			// getDMG
	// ========== getLVL ========== //
	public int getLVL() 	{return LVL;}       			// getlLVL
	// ========== getLVL ========== //
	public int getLVLpoints() 	{return LVLpoints;}      	// getLVLpoints
	// ========== getDEF ========== //
	public double getDEF() 	{return DEF;}	    			// getDEF
	// ========== getName ========== //
	public String getName() {return name;}	    			// getName
	// ========== getType ========== //
	public String getType() {return type;}	    			// getType
	// ========== getStatus ========== //
	public String getStatus() {return status;}  			// getStatus
	// ========== getSpecialDMG ========== //
	public int getSpecialDMG()  {return SpecialdmgOutput;}	// getSpecialDMG
	// ========== getSpecialDEF ========== //
	public int getSpecialDEF()  {return SpecialDEF;}		// getSpecialDEF
	// ========== getVuln ========== //
	public String getVuln()     {return Vuln;}				// getVuln
	// ========== getUnVuln ========== //
	public String getUnVuln()   {return UnVuln;}			// getUnVuln
	// ========== getImage ========== //
	public ImageIcon getImage() {return image;}				// getImage
	// ========== getRarity ========== //
	public String getRarity() {return Rarity;}				// getRarity
	
	//set related methods
	// ========== setStatus ========== //
	public void setStatus(String status) {this.status = status;} // setStatus
	
	// ========== getEVL ========== //
	//public String getEVL() 	{return evolution;}// getEVL

}// class
