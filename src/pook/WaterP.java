package pook;

public class WaterP extends Pokemons {
	// ========== Attributes ========== //
	private String UnVuln2;
	private String Vuln2;
	
	// ========== WaterP constructor ========== //
	public WaterP(int hp, int lvl, int dmgOutput, int sDMGOutput, int def, int sDEF, String type, String name,
			String way, String Rarity, String[][] abilities, String[] abilitiesType, String vuln,String vuln2, String unVuln, String unVuln2) {
		super(hp, lvl, dmgOutput, sDMGOutput, def, sDEF, type, name, way, Rarity, abilities, abilitiesType, vuln, unVuln);
		Vuln2 = vuln2;
		UnVuln2 = unVuln2;
	}// WaterP constructor
	// vuln: electrical, grass | unvuln: water, fire
	
	
	
	@Override
	// ========== evolve ========== //
	public void evolve(Pokemons pokemon) {
			
	}// evolve
	
	
	// ========== getVuln2 ========== //
	public String getVuln2()     {return Vuln2;}	// getVuln2
	// ========== getUnVuln2 ========== //
	public String getUnVuln2()   {return UnVuln2;}  // getUnVuln2

}
