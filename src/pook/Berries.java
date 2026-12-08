package pook;

import javax.swing.JOptionPane;

public class Berries extends HP_Item {
	private int restHP;
	private String MedName;
	
	// ========== Berries construct ========== //
	public Berries(String name, int restorehp) {
		super(name, restorehp);
		restHP = restorehp;
		MedName = name;
	}// Berries construct

	@Override
	public int resoreHP(int hp, String name) {
		hp += restHP;
		JOptionPane.showMessageDialog(null, name + " healed for " + hp + " HP");
		return hp;
	}// resoreHP

}// class
