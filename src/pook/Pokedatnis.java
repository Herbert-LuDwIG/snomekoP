package pook;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

import javax.swing.JOptionPane;



public class Pokedatnis {
	public static int rX, rY, MapX = 15, MapY = 15;
	public static char[][] WorldMap;
	public static char Enemy = '!', Stone = '.', Symbol = '*', Event = '?';
	public static char Player = '@';
	public static Scanner scan = new Scanner(System.in);
	
	// ========== main ========== //
	public static void main(String[] args) {
		ArrayList<Pokemons> pObj = new ArrayList<>();		 // ArrayList for the pokemons
		ArrayList<HP_Item> pHPItem = new ArrayList<>();		 // ArrayList for the medical items
		ArrayList<DMG_Booster> pDMGItem = new ArrayList<>(); // ArrayList for the damage items
		ArrayList<DMG_Booster> PokeBall = new ArrayList<>(); // ArrayList for the damage items
		int credits = 1500;
		MapGenerating();
		mapPrint(WorldMap);
		rCTRL();
	}// main

	
	
	//================= MapGenerating =================// Generates a map
		public static void MapGenerating() {
			int n = 0;
			int fMapX = MapX;
			
			String[] size = {"Micro (" + fMapX + "x" + fMapX + ")", "Small (" + fMapX*2 + "x" + fMapX*2 + ")", "Medium (" + fMapX*3 + "x" + fMapX*3 + ")", "Big (" + fMapX*6 + "x" + fMapX*6 + ")"};  
		    String choice = (String) JOptionPane.showInputDialog(null, "Chose world's size","World Size",JOptionPane.QUESTION_MESSAGE,null, size, size[2]);
		    
		    if(choice == null) {
		    	JOptionPane.showMessageDialog(null, "Bye!");
	            System.exit(0);
		    }//if choice == null
	 	
		    switch(choice) {
		       case "Micro (15x15)":   n = 1; break;
		       case "Small (30x30)":   n = 2; break;
		       case "Medium (45x45)":  n = 3; break;
		       case "Big (90x90)": 	   n = 4; break;
		     }// switch "choice"
		   
		Random rand = new Random();
		MapX *= n;
		MapY *= n;
	    WorldMap = new char[MapX][MapY];
	    
	    
	    rX = MapX/2;
	    rY = MapY/2;
	    
		int planetNum = 0;
		
		WorldMap[rX][rY] = Player;
		
		// Fills up the map with an elements 
		for(int i = 0; i < MapX; i++) {
			for(int j = 0; j < MapY; j++){
				
				if (i == rX && j == rY) {
				    WorldMap[i][j] = ' ';
				} else {
				    int r1 = rand.nextInt(75) + 1;
	 
				    if (r1 >= 5) {
				        WorldMap[i][j] = ' ';
				    } else {
				        char obj = GenerateObject(r1);
				        WorldMap[i][j] = obj;
				    }// else
				}// else
			  }// j	 	
			}// i
		shuffle(WorldMap);
		}//MapGenerating
	
	
	
	
	
	//================= mapPrint =================// Prints the map
		public static void mapPrint(char[][] arr) {
			System.out.println("\n".repeat(WorldMap.length));		
			System.out.println("--".repeat(WorldMap.length));
			
			 for (int i = 0; i < arr.length; i++) {
			        for (int j = 0; j < arr[i].length; j++) {
			            if (i == rX && j == rY) {
			                System.out.print(Player + " ");
			            } else {
			                System.out.print(arr[i][j] + " ");
			               
			            }
			        }// j < fog[i].length
			        System.out.print("|\n");
			    }// i < fog.length
		    System.out.println("--".repeat(WorldMap.length));	
		}//mapPrint
	
		
		
		
		//================= GenerateObject =================// Chooses random symbols to put into the map
		private static char GenerateObject(int r) {
			char character = ' ';

			switch(r) { 
			case 1: character = Enemy; break; 	// 25%
			case 2: character = Stone; break; 	// 25%
			case 3: character = Event; break; 	// 25%	
			case 4: character = Symbol; break; 	// 25%
			}// switch "r"
				
			return character;
		}// GenerateObject
		
		
		
		//================= Shuffle =================// Shuffles the world map
		 public static void shuffle(char[][] map) {
		        Random random = new Random();

		        int rows = map.length;
		        int cols = map[0].length;

		        
		        for (int i = rows * cols - 1; i > 0; i--) {

		            int j = random.nextInt(i + 1);
		            
		            int row1 = i / cols;
		            int col1 = i % cols;

		            int row2 = j / cols;
		            int col2 = j % cols;
	      
		            char temp = map[row1][col1];
		            map[row1][col1] = map[row2][col2];
		            map[row2][col2] = temp;
		        }// i
		    }// shuffle
		 
		 
		 
		 
		 
		 
		 
		//================= rCTRL =================// Allows player to move
			public static void rCTRL() {
				String wasd;
				String ctrl;
				Random rand = new Random();
				//Random rand = new Random();
			
					do {
					System.out.print("WASD = movement\nx - stop/menu");
				wasd = VirknesParbaude();
				
				
				boolean moved = false;

				switch (wasd) {
				    case "w":
				        if (rX > 0) {
				            rX--;
				            
				            moved = true;
				            int x = rand.nextInt(15) + 1;
				            event(x);
				        }// if
				        break;

				    case "a":
				        if (rY > 0) {
				            rY--;
				      
				            moved = true;
				            int x = rand.nextInt(15) + 1;
				            event(x);
				        }// if
				        break;

				    case "s":
				        if (rX < MapX - 1) {
				            rX++;
				          
				            moved = true;
				            int x = rand.nextInt(15) + 1;
				            event(x);
				        }// if
				        break;

				    case "d":
				        if (rY < MapY - 1) {
				            rY++;
				          
				            moved = true;
				            int x = rand.nextInt(15) + 1;
				            event(x);
				        }// if
				        break;

				    case "x":
				    	moved = false;
				        
				        break;

				    default:
				        System.out.println("Incorrect input");
				}// switch

				
				mapPrint(WorldMap);
				
				}while(wasd != "x"); // do{}while
					
				
					mapPrint(WorldMap);
					
			}//rCTRL
		 
		 
//================= VirknesParbaude =================// Checks the input
	public static String VirknesParbaude() {
		System.out.println();
		String dati = scan.next();
			    if (!dati.matches("^[a-zA-Z0-9]*$")) {
			           System.out.println("invalid input");
			    }
			return dati;
	 }//VirknesParbaude
	
	
	
	
	
	
	
	// ========== event ========== // Generates a random event if you're lucky enough
		private static void event(int x) {
			if(x == 1) {
				Random rand = new Random();
				x = rand.nextInt(8) + 1;
				
				switch(x) {
				case 1:
					String asteroid;
					String[] option = {"Fly through the field", "Try to avoid the asteroids"};
					asteroid = (String) JOptionPane.showInputDialog(null, "You got in an asteroid field!", "Warning", JOptionPane.WARNING_MESSAGE, null, option, option[0]);
					
					if(asteroid.equals("Fly through the field")) {
						int x1 = rand.nextInt(3);
						switch(x1) {
						default: JOptionPane.showMessageDialog(null, "Success!"); break;
						case 1: JOptionPane.showMessageDialog(null, "Fail! The engine was damaged!","Failure!", JOptionPane.PLAIN_MESSAGE); break;
						}// switch "x1"
					} else {
						int x1 = rand.nextInt(3);
						switch(x1) {
						default: JOptionPane.showMessageDialog(null, "You succesfully passed the asteroids!"); break;
						case 1: JOptionPane.showMessageDialog(null, "Fail! The chosen route wasn't short!","Failure!", JOptionPane.PLAIN_MESSAGE); break;
						}// switch "x1"
					}// if...else
					break;
				case 2:
					//Космический мусор
					break;
				case 3:
					//Заброшенный грузовой контейнер
					break;
				case 4:
					//Торговое судно передаёт координаты и просит о помощи.
					break;
				
				}// switch "x"
			}// if
		}// event
	
	
	
	
	
		 
}// class