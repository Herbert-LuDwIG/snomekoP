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
	public double attack(int def) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void showInfo() {
		// TODO Auto-generated method stub

	}

}
