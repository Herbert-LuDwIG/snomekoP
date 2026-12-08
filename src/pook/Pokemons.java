package pook;

import java.awt.Image;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public abstract class Pokemons {
	// ========== Attributes ========== //
	protected int hp;					// Pokemon's health
	protected int Maxhp;				// Pokemon's max hp
	protected int Basehp;				// Base value of hp
	protected int dmgOutput; 			// Pokemon's damage 
	protected int BasedmgOutput; 		// Base value of dmgOutput
	protected int SpecialdmgOutput; 	// Pokemon's special damage 
	protected int BaseSpecialDEF; 		// Base value of SpecialDEF
	protected int SpecialDEF; 			// Resistance against special type of damage
	protected int BaseSpecialdmgOutput; // Base value of SpecialdmgOutput
	protected int LVL = 1;  			// Pokemon's level
	protected int LVLpoints = 0;		// Level points to get a new level
	protected int evlMULT;   			// Damage, health points and resistance multiplying
	protected int DEF;	   				// Resistance against physical type of damage
	protected int BaseDEF;	   			// Base value of DEF
	protected String type;   			// Pokemon's type (Electrical, Grass, Fire, Water)
	protected String name;  			// Pokemon's name
	protected String Rarity;			// Pokemon's rarity (Common, Rare, Epic, Legendary)
	//protected String evolution;			// Name of pokemon's evolution
	protected ImageIcon image;			// Image for the pokemon
	protected boolean isWet=false;		// Status effect
	
	// ========== Pokemons constructor ========== //
	public Pokemons(int hp,int lvl, int dmgOutput, int sDMGOutput, int def, int sDEF, String type, String name, String way, String Rarity, int maxhp) {
		Basehp = this.hp = hp;
		Maxhp = maxhp;
	    LVL = lvl;
	    BasedmgOutput = this.dmgOutput = dmgOutput;
	    BaseSpecialdmgOutput = SpecialdmgOutput = sDMGOutput;
	    BaseDEF = DEF = def;
	    this.type = type;
	    this.name = name;
	    //this.evolution = evolution;
	    this.Rarity = Rarity;
	    image = makeAnImage(way);
	} // Pokemons constructor




	// ========== Abstract methods ========== //
	public abstract double attack(int def); 						// Pocket monster will attack with its ability
	public abstract double injured(double damage);  				// Uses sound when pokemon is injured and calculates incoming damage
	public abstract void showInfo(); 								// Shows actual information about the pokemon
	
	
	
	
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
	
	
	
	
	//get related methods
	// ========== getHP ========== //
	public int getHP() 		{return hp;}	   // getHP
	// ========== getDMG ========== //
	public int getDMG() 	{return dmgOutput;}// getDMG
	// ========== getHP ========== //
	public int getevlLVL() 	{return LVL;}      // getevlLVL
	// ========== getDMG ========== //
	public double getDEF() 	{return DEF;}	   // getRST
	// ========== getName ========== //
	public String getName() {return name;}	   // getName
	// ========== getType ========== //
	public String getType() {return type;}	   // getType
	
	
	// ========== getEVL ========== //
	//public String getEVL() 	{return evolution;}// getEVL

}// class
