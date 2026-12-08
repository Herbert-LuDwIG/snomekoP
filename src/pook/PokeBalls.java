package pook;

import java.awt.Image;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class PokeBalls {
	// ========== Attributes ========== //
	protected static double ball_chances;		// 1 - 255
	protected ImageIcon image;			// Image for the PokeBall
	
	
	
	// ========== PokeBalls constructor ========== //
	public PokeBalls(double chances, String way) {
		ball_chances = chances;
		image = makeAnImage(way);
	}// PokeBalls constructor
	
	
	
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
		
		
	// ========== catchThePokemon ========== //
	public static double catchThePokemon(int maxhp, int currenthp, int times) {
		double a = ((3.0 * maxhp - 2.0 * currenthp) * ball_chances) / (3.0 * maxhp);
		double p = Math.pow((a / 225.0), 0.75);
		
		if(a >= 255.0) {
			System.out.println("odd: 1.0");
			return 1.0;
		}
		
		double odd = 1.0 - Math.pow(1.0 - p, times);
		System.out.println(Pokedatnis.df1.format(odd));
		System.out.println("odd: " + odd);
		return odd;
	}// catchThePokemon
		
	
	
	//get related methods
	// ========== getChances ========== //
	public double getChances() {return ball_chances;}	// getChances
	
	
		
		
}// class
