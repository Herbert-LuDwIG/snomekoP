package pook;

import javax.swing.JOptionPane;

public abstract class Pokemons {
	// ========== Attributes ========== //
	private int hp;
	// damage output---------------------
	private int dmgOutput; // how much damage pokemon deals
	private int dmgOutputEarth;
	private int dmgOutputIce;
	private int dmgOutputPoison;
	private int dmgOutputWater;;
	private int dmgOutputGrass;
	private int dmgOutputElectricity;
	// damage output----------------------
	private int dmgInput;  // Incoming damage
	private int evlLVL;
	// resistances-----------------------
	private int rst;
	private int rstGrass;
	private int rstPoision;
	private int rstWater;
	private int rstIce;
	private int rstElectricity;
	// resistances-----------------------
	private String type;
	private String name;
	private String evolution;
	
	
	// ========== Pokemons constructor ========== //
	public Pokemons(
	    int hp,
	    int dmgOutput,
	    int dmgOutputEarth,
	    int dmgOutputIce,
	    int dmgOutputPoison,
	    int dmgOutputWater,
	    int dmgOutputGrass,
	    int dmgOutputElectricity,
	    int dmgInput,
	    int evlLVL,
	    int rst,
	    int rstGrass,
	    int rstPoision,
	    int rstWater,
	    int rstIce,
	    int rstElectricity,
	    String type,
	    String name,
	    String evolution
	    // Parameters
	) {
	    this.hp = hp;

	    this.dmgOutput = dmgOutput;
	    this.dmgOutputEarth = dmgOutputEarth;
	    this.dmgOutputIce = dmgOutputIce;
	    this.dmgOutputPoison = dmgOutputPoison;
	    this.dmgOutputWater = dmgOutputWater;
	    this.dmgOutputGrass = dmgOutputGrass;
	    this.dmgOutputElectricity = dmgOutputElectricity;

	    this.dmgInput = dmgInput;
	    this.evlLVL = evlLVL;

	    this.rst = rst;
	    this.rstGrass = rstGrass;
	    this.rstPoision = rstPoision;
	    this.rstWater = rstWater;
	    this.rstIce = rstIce;
	    this.rstElectricity = rstElectricity;

	    this.type = type;
	    this.name = name;
	    this.evolution = evolution;
	   
	} // Pokemons constructor




	// ========== Abstract methods ========== //
	public abstract void attack();  // Pocket monster will attack with its type of damage
	public abstract void injured(); // Uses specific pokemon's sound when injured and calculate incoming damage
	
	
	
	// Regular methods
	// ========== evolve ========== //
	public void evolve() {
		JOptionPane.showMessageDialog(null, "Your pokemon has been evolved!");
	}// evolve
	
	// ========== heal ========== //
	public void heal() {
		JOptionPane.showMessageDialog(null, "Your pokemon has been healed!");
	}// heal
	
	
	
	//get related methods
	// ========== getHP ========== //
	public int getHP() {
		return hp;
	}// getHP
	// ========== getDMG ========== //
	public int getDMG() {
		return dmgOutput;
	}// getDMG
	// ========== getName ========== //
	public String getName() {
		return name;
	}// getName
	// ========== getType ========== //
	public String getType() {
		return type;
	}// getType
	// ========== getEVL ========== //
	public String getEVL() {
		return evolution;
	}// getEVL
}// class
