package pook;

import java.util.ArrayList;

public class Pokedatnis {

	// ========== main ========== //
	public static void main(String[] args) {
		ArrayList<Pokemons> pObj = new ArrayList<>();		 // ArrayList for the pokemons
		ArrayList<HP_Item> pHPItem = new ArrayList<>();		 // ArrayList for the medical items
		ArrayList<DMG_Booster> pDMGItem = new ArrayList<>(); // ArrayList for the damage items
		ArrayList<DMG_Booster> PokeBall = new ArrayList<>(); // ArrayList for the damage items
		int credits = 1500;
		//ElectricP( hp,  lvl,  dmgOutput,  sDMGOutput,  def,  sDEF,  type,  name,  evolution,  way
		Pokemons pokemon = new ElectricP(35, 1, 55, 50, 40, 50, "Electrical", "Pikachu", "Evolution", "pikachu");
		pokemon.attack(40);
		pokemon.showInfo();
		pokemon.lvlUp();
		pokemon.showInfo();
		pokemon.lvlProgress();
		pokemon.attack(40);
	}// main

}// class