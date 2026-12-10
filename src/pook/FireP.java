package pook;

public class FireP extends Pokemons {
	private String UnVuln2;
	
	// ========== FireP constructor ========== //
	public FireP(int hp, int lvl, int dmgOutput, int sDMGOutput, int def, int sDEF, String type, String name,
			String way, String Rarity, String[][] abilities, String[] abilitiesType, String vuln, String unVuln2, String unVuln) {
		super(hp, lvl, dmgOutput, sDMGOutput, def, sDEF, type, name, way, Rarity, abilities, abilitiesType, vuln, unVuln);
		UnVuln2 = unVuln2;
	}// FireP constructor
	// vuln: water | unvuln: fire, grass
	
	

	

	@Override
	// ========== evolve ========== //
	public void evolve(Pokemons pokemon) {
			
	}// evolve

	
	// ========== getUnVuln2 ========== //
	public String getUnVuln2()   {return UnVuln2;}  // getUnVuln2
}// class
