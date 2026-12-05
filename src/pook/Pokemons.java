package pook;

import java.awt.Image;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public abstract class Pokemons {
	// ========== Attributes ========== //
	private int hp;				// Pokemon's health
	private int dmgOutput; 		// how much 'the pokemon deals damage 
	private int dmgInput;  		// Incoming damage
	private int evlLVL;	   		// Evolution points to get a new level
	private int evlMULT;   		// Damage, health points and resistance multiplying
	private int rst;	   		// Resistance against specific type of damage
	private String type;   		// Pokemon's type
	private String name;  		// Pokemon's name
	private String evolution;	// Name of pokemon's evolution
	private ImageIcon image;	// Image for the pokemon
	
	// ========== Pokemons constructor ========== //
	public Pokemons(int hp, int dmgOutput, int dmgInput, int evlLVL, int rst, int rstElectricity, String type, String name, String evolution, String way) {
	    this.hp = hp;
	    this.dmgOutput = dmgOutput;
	    this.dmgInput = dmgInput;
	    this.evlLVL = evlLVL;
	    this.rst = rst;
	    this.type = type;
	    this.name = name;
	    this.evolution = evolution;
	    image = makeAnImage(way);
	} // Pokemons constructor




	// ========== Abstract methods ========== //
	public abstract void attack();  // Pocket monster will attack with its type of damage
	public abstract void injured(); // Uses specific pokemon's sound when injured and calculate incoming damage
	
	
	
	// Regular methods
	// ========== evolve ========== //
	public void evolve() {
		JOptionPane.showMessageDialog(null, "Your pokemon has been evolved!");
		}// evolve

	// ========== FreePokemon ========== // 
	public void FreePokemon() {
		
	}// FreePokemon
	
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
	// ========== getName ========== //
	public String getName() {return name;}	   // getName
	// ========== getType ========== //
	public String getType() {return type;}	   // getType
	// ========== getEVL ========== //
	public String getEVL() 	{return evolution;}// getEVL
}// class
