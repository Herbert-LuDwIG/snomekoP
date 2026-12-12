package pook;

import java.awt.Image;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class PokeBalls {
	// ========== Attributes ========== //
	private double ball_chances;		// 1 - 255
	private ImageIcon image;			// Image for a PokeBall
	private String name;				// Pokeball's name
	
	
	
	// ========== PokeBalls constructor ========== //
	public PokeBalls(double chances, String way, String name) {
		ball_chances = chances;
		image = makeAnImage(way);
		this.name = name;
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
	public double catchThePokemon(Pokemons enemy, int times) {
		double a = ((3.0 * enemy.getMaxHP() - 2.0 * enemy.getHP()) * getChances()) / (3.0 * enemy.getMaxHP());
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
	// ========== getChances ========== //
	public ImageIcon getImage() {return image;}	// getImage
	// ========== getBallName ========== //
	public String getBallName() {return name;}	// getBallName
	
		
		
}// class
