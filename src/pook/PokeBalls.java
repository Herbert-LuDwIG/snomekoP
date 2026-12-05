package pook;

import java.awt.Image;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public abstract class PokeBalls {
	// ========== Attributes ========== //
	private int ball_lvl;		// Level of the pokeball (the higher level, the higher chance to get powerful pokemon)
	private ImageIcon image;	// Image for the PokeBall
	// ========== PokeBalls constructor ========== //
	public PokeBalls(int lvl, String way) {
		ball_lvl = lvl;
		image = makeAnImage(way);
	}// PokeBalls constructor

	
	
	// ========== Abstract methods ========== //
	public abstract void effect(); // Applies item's effect on the pokemon  
	
	
	// Regular methods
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
		public int getLVL() {return ball_lvl;}	// getHP
	
}// class
