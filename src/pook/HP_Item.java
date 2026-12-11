package pook;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public abstract class HP_Item {
	// ========== Attributes ========== //
	private int restore_hp;		// How many health this item will restore
	private String ItemName;	// Item's name
	
	
	
	// ========== HP_Item constructor ========== //
	public HP_Item(String name, int hp) {
		ItemName  = name;
		restore_hp = hp;
	}// HP_Item constructor

	
	
	
	// ========== Abstract method ========== //
	public abstract void effect(Pokemons pokemon); // Applies item's effect on the pokemon  
	
	
	// Regular methods	
	// ========== healSound ========== //
		public static void healSound() {
			
		    java.net.URL soundURL = HP_Item.class.getResource("/SFX/heal.wav");
		    
		    try (AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL)) {
		        Clip clip = AudioSystem.getClip();
		        clip.open(ais);
		        clip.start();
		        Thread.sleep(clip.getMicrosecondLength() / 1000);
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		}// healSound
	
		// get related methods
		// ========== getMedName ========== //
		public String getMedName() {return ItemName;}   // getMedName
		// ========== getRestoreHP ========== //
		public int getRestoreHP()  {return restore_hp;} // getRestoreHP
		// ========== getDuration ========== //
}// class
