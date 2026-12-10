package pook;

public class GrassP extends Pokemons {
	private String UnVuln2;
	
	// ========== GrassP constructor ========== //
	public GrassP(int hp, int lvl, int dmgOutput, int sDMGOutput, int def, int sDEF, String type, String name,
			String way, String Rarity, String[][] abilities, String[] abilitiesType, String vuln, String unVuln, String unVuln2) {
		super(hp, lvl, dmgOutput, sDMGOutput, def, sDEF, type, name, way, Rarity, abilities, abilitiesType, vuln, unVuln);
		UnVuln2 = unVuln2;
	}// GrassP constructor
	// vuln: fire | unvuln: grass, electrical
	
	

	@Override
	// ========== evolve ========== //
	public void evolve(Pokemons pokemon) {
			
	}// evolve

	
	// ========== getUnVuln2 ========== //
	public String getUnVuln2()   {return UnVuln2;}  // getUnVuln2
}// class
