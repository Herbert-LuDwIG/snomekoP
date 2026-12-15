package pook;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

import javax.swing.JOptionPane;


public class Pokedatnis {
	public static int rX, rY, MapX = 15, MapY = 15;
	public static char[][] WorldMap;
	public static char Enemy = '!', Stone = '.', Store = '#', Event = '?', Bush = '&';
	public static char Player = 'P';
	public static Scanner scan = new Scanner(System.in);
	public static DecimalFormat df1 = new DecimalFormat( "#.##" );
	public static Random rand = new Random();
	public ArrayList<Pokemons> 	       pObj = new ArrayList<>(); // ArrayList for a pokemons
	public ArrayList<Pokemons>		  pTeam = new ArrayList<>(); // Array to make a team
	public ArrayList<HP_Item> 	 	pHPItem = new ArrayList<>(); // ArrayList for a medical items
	public ArrayList<HP_Item>     pRevivers = new ArrayList<>(); // ArrayList for a revivers
	public ArrayList<DMG_Booster>  pDMGItem = new ArrayList<>(); // ArrayList for a damage items
	public ArrayList<PokeBalls>    PokeBall = new ArrayList<>(); // ArrayList for a pokeballs
	public static int credits = 1500;
	// ========== main ========== //
	public void main(String[] args) {
		/*
		HP_Item berrie = new Berries("Green Berrie", 5); 
		berrie.healSound();
		

		HP_Item rejuvenator = new Reviver("Rejuvenator", 100, 1.2, 1.1);
		pRevivers.add(rejuvenator);
		

		pokemon.injured(30, "Electrical");
		pokemon.showInfo();
		pokemon.injured(30, "Electrical");
		pokemon.showInfo();
		int x = 0;
		while(x < 4) {
		pObj.add(makeAPokemon());
		x++;
		}
		
		pObj.add(makeAPokemon());
		pObj.get(1).setLVLPoints(10000);
		pokemon.showInfo();
		pokemon.setLVLPoints(122222);
		pokemon.lvlUp(pokemon);
		System.out.println(pokemon.getAbilities()[1][1]);
		pokemon.showInfo();
		String[][] str = null;
		String[] str2 = null;
		*/
		
	pHPItem.add(new Berries("Small Potion", 20)); 
	pHPItem.add(new Berries("Great Potion", 50)); 
	pHPItem.add(new Berries("Master Potion", 100)); 
	// revivers
	pRevivers.add(new Reviver("Reviver", 100)); 
	pRevivers.add(new Reviver("Rejuvenator", 100, 1.2, 1.1));
	// damage boosters
	pDMGItem.add(new Damage_Item_Simple("X Attack", 1.2, "Universal")); 
	pDMGItem.add(new Damage_Special("Champ Crown", 1.5, 1.3, "Universal")); 
	pDMGItem.add(new Damage_Special("Thunder Shard", 1.2, "Electrical"));  
	pDMGItem.add(new Damage_Special("Tsunami", 1.3, "Water")); 
	pDMGItem.add(new Damage_Special("Fire Tornado", 1.2, "Fire")); 
	pDMGItem.add(new Damage_Special("Poisoned Spike", 1.1, "Grass")); 
	pDMGItem.add(new Damage_Special("Earth Mover", 1.1, 1.1, "Grass")); 
		
		
		MapGenerating();
		PokeBall.add(new PokeBalls(255, "masterball", "Pokeball Master"));
		PokeBall.add(new PokeBalls(2, "greatball", "Pokeball Ultra"));
		PokeBall.add(new PokeBalls(1, "pokeball", "Pokeball"));
		mapPrint(WorldMap);
		Pokemons Startpokemon = makeAPokemon();
		pObj.add(Startpokemon);
		pTeam.add(Startpokemon);
		JOptionPane.showMessageDialog(null, "You got " + pObj.getFirst().getName() + " as your 1st pokemon!\nCheck out \"My team\"!");
		ShowInfo();	
		
		
		
//		pokemon.lvlUp(pokemon);
//		pokemon.setLVLPoints(8000);
//		System.out.println(pokemon.getLVLPoints());
//		pokemon.lvlUp(pokemon);
//		pokemon.showInfo();
//		pokemon.evolve(pokemon);
//		pokemon.showInfo();
		//pokemon.evolve(pokemon);
		//pokemon.showInfo();
	
	}// main

	
	
	//================= MapGenerating =================// Generates a map
		public static void MapGenerating() {
			int n = 0;
			int fMapX = MapX;
			String micro  = "Micro (" + fMapX + "x" + fMapX + ")", 
				   small  = "Small (" + fMapX*2 + "x" + fMapX*2 + ")",
				   medium = "Medium (" + fMapX*3 + "x" + fMapX*3 + ")",
				   big    =	"Big (" + fMapX*4 + "x" + fMapX*4 + ")";
			
			String[] size = {micro, small, medium, big};  
		    String choice = (String) JOptionPane.showInputDialog(null, "Chose world's size","World Size",JOptionPane.QUESTION_MESSAGE,null, size, size[2]);
		    
		    if(choice == null) {
		    	JOptionPane.showMessageDialog(null, "Bye!");
	            System.exit(0);
		    }//if choice == null
		    if(choice == micro) {
		    	n = 1;
		    }// if choice == micro
		    if(choice == small) {
		    	n = 2;
		    }// if choice == small
		    if(choice == medium) {
		    	n = 3;
		    }// if choice == medium
		    if(choice == big) {
		    	n = 4;
		    }// if choice == big
		      
		MapX *= n;
		MapY *= n;
	    WorldMap = new char[MapX][MapY];
	    
	    
	    rX = MapX/2;
	    rY = MapY/2;
		
		WorldMap[rX][rY] = Player;
		
		// Fills up the map with an elements 
		for(int i = 0; i < MapX; i++) {
			for(int j = 0; j < MapY; j++){
				
				if (i == rX && j == rY) {
				    WorldMap[i][j] = ' ';
				} else {
				    int r1 = rand.nextInt(75) + 1;
	 
				    if (r1 >= 6) {
				        WorldMap[i][j] = ' ';
				    } else {
				        char obj = GenerateObject(r1);
				        WorldMap[i][j] = obj;
				    }// else
				}// else
			  }// j	 	
			}// i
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
			case 1: character = Enemy; break; 	// 20%
			case 2: character = Stone; break; 	// 20%
			case 3: character = Event; break; 	// 20%	
			case 4: character = Store; break; 	// 20%
			case 5: character = Bush; break; 	// 20%
			}// switch "r"
				
			return character;
		}// GenerateObject
		
		
		
		 
		 
		 
		 
		//================= rCTRL =================// Allows player to move
		public void rCTRL() {
			String wasd;
			
			do {
			System.out.print("WASD = movement | x - menu"
						+ "\nStore - # | Enemy - ! | ? - Radnom event | & - Bush");
			wasd = VirknesParbaude();
			
			switch (wasd.toLowerCase()) {
			    case "w": if (rX > 0)        {rX--; event(WorldMap[rX][rY]);} break;
			    case "a": if (rY > 0)        {rY--; event(WorldMap[rX][rY]);} break;
			    case "s": if (rX < MapX - 1) {rX++; event(WorldMap[rX][rY]);} break;
			    case "d": if (rY < MapY - 1) {rY++; event(WorldMap[rX][rY]);} break;
			    case "x": ShowInfo(); break;
			    default:  System.out.println("Incorrect input");
			}// switch
			mapPrint(WorldMap);
			}while(!wasd.equals("x")); // do{}while					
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
	
	
	
	// ========== event ========== // Initialize a various methods
	private void event(char symbl) {	
		switch(symbl) {
		case ' ': break;
		case '#': store(); 		 break;
		case '&': bushNomNom();  break;
		case '!': fight();		 break;
		case '?': randomEvent(); break; // if x == 50	
		}// switch "symbl"
	}// event
		
	
	// ========== fight ========== // Starts the battle between the pokemons 
	public void fight() {
		String[] options = {"Fight", "Avoid"};
		Pokemons enemy = makeAPokemon();
		int answer = JOptionPane.showOptionDialog(null,enemy.getName() + " is attacking you!\n----------------", "Fight!",JOptionPane.DEFAULT_OPTION, JOptionPane.WARNING_MESSAGE,enemy.getImage(), options, options[0]);
		boolean Alive = false;	// to check if there's any alive pokemon or reviver
		boolean caught = false;	// if enemy was cought via pokeball
		
		
		if(answer == -1) {
			answer = 1;
		}// if answer == -1
		
		switch(answer) {
		// ---------------------------------------------------------------------------------------------- // case 0
		case 0: 
			if(pTeam.isEmpty()) {
				JOptionPane.showMessageDialog(null, "You need atleast one pokemon in the team to fight!");
				break;
			}
			
			// can fight if someone is standing or can be revived
			for(int i = 0; i < pTeam.size(); i++) {
				if(pTeam.get(i).getHP() > 0 || !pRevivers.isEmpty()) {
					Alive = true;
				}// if
			}// i < pTeam.size()
			
			enemy.setFight(true);
			enemy.showInfo();
			
			int num = 0;
			while(enemy.getHP() > 0 && Alive) {
				num = selectTeam();
				
				if (num == -1) {
				    JOptionPane.showMessageDialog(null, "No Pokemon was sent to fight");
				    break;
				}// if num == -1
				
				if(pTeam.get(num).getHP() > 0) {
					pTeam.get(num).setFight(true);
				}// if hp > 0
				
				boolean attacked = false; //
				// ------------------------------------------------------------------- // Your turn	
				while(!attacked && !caught) {
					String[] methodList = {"Attack", "Heal", "Boost", "Revive", "Catch the enemy pokemon", "Back"};
					String hpShow = "|";
					for(int i = 1; i <= 10; i++) {
						if(i * pTeam.get(num).getMaxHP() <= pTeam.get(num).getHP() * 10) {
							hpShow += "=";
						} else {
							hpShow += "-";
						}
					}// i < 10
					hpShow += "|";
					String method = (String) JOptionPane.showInputDialog(
				            null,
				            pTeam.get(num).getName() + " hp ===> " + pTeam.get(num).getHP() + "/" + pTeam.get(num).getMaxHP() + "\n" + hpShow,
				            "Random Easter egg",
				            JOptionPane.QUESTION_MESSAGE,
				            pTeam.get(num).getImage(),
				            methodList,
				            methodList[0]);
					
					if (method == null || method.equals("Back")) // returns to the team selection
						break;
					
					switch (method) {
						// -------------------------------------------------------------------------------------------------------------------------------------------- // Attack
						case "Attack":	
							if(pTeam.get(num).getHP() > 0) {
								int numDMG;
								ArrayList<String> Attacks = new ArrayList<>();
								
								for (int i = 0; i < 3; i++) {
									Attacks.add(pTeam.get(num).getAbilities()[i][0] + " " + pTeam.get(num).getAbilities()[i][1] + "(" + pTeam.get(num).getAbilitiesType()[i] + ")");	 // Ability damage (type)
								}// i < 3
								
								String answerDMG = (String) JOptionPane.showInputDialog(
										null,
										"What Pokemon will attack with?",
										"Select a Pokemon's attack",
										JOptionPane.QUESTION_MESSAGE, null, Attacks.toArray(), Attacks.get(0));
								
								if (answerDMG == null) {
									break;
								}// cancer button
								
								numDMG = Attacks.indexOf(answerDMG);
								JOptionPane.showMessageDialog(null, pTeam.get(num).getName() + " attacks with " + pTeam.get(num).getAbilities()[numDMG][0], "ATTACK!", JOptionPane.INFORMATION_MESSAGE, pTeam.get(num).getImage());
								
								int yourDamage = Integer.parseInt(pTeam.get(num).getAbilities()[numDMG][1]);
								String yourDamageType = pTeam.get(num).getAbilitiesType()[numDMG];
								int enemyDef;
								
								if(yourDamageType.equals("Physical")) {
									enemyDef = enemy.getDEF();
								} else {
									enemyDef = enemy.getSpecialDEF();
								}// if
								
								enemy.injured(pTeam.get(num).attack(enemyDef, yourDamage), yourDamageType);
								attacked = true;
							} else {
								JOptionPane.showMessageDialog(null, pTeam.get(num).getName() + " has fallen!\nUse Reviver or Rejuvenator to bring him back!", "Oh no!", JOptionPane.ERROR_MESSAGE, pTeam.get(num).getImage());
							}// if hp > 0
							break;
						// -------------------------------------------------------------------------------------------------------------------------------------------- // Heal
						case "Heal":
							if(pTeam.get(num).getHP() <= 0) {
								JOptionPane.showMessageDialog(null, pTeam.get(num).getName() + " can not be healed!\nA reviver is needed!", "Oh no!", JOptionPane.ERROR_MESSAGE, pTeam.get(num).getImage());
							} else if(pHPItem.isEmpty()) {
								JOptionPane.showMessageDialog(null, "There's no any item to heal the " + pTeam.get(num).getName() + " with!", "Oh no!", JOptionPane.ERROR_MESSAGE);
							} else {
								int heal = selectHeal();
								if(heal == -1) break;
								
								pHPItem.get(heal).effect(pTeam.get(num));
								pHPItem.remove(heal);
							}// if...else if...else
							break;
						// -------------------------------------------------------------------------------------------------------------------------------------------- // Boost
						case "Boost":
							if(pTeam.get(num).getHP() <= 0) {
								JOptionPane.showMessageDialog(null, pTeam.get(num).getName() + " has fallen!\nUse Reviver or Rejuvenator to bring him back!", "Oh no!", JOptionPane.ERROR_MESSAGE, pTeam.get(num).getImage());
							} else if(pDMGItem.isEmpty()) {
								JOptionPane.showMessageDialog(null, "There's no any item to boost " + pTeam.get(num).getName() + "!", "Oh no!", JOptionPane.ERROR_MESSAGE);
							} else {
								int boost = selectDMG();
								if(boost == -1) break;
								
								if(pDMGItem.get(boost).getType().equals(pTeam.get(num).getType()) || pDMGItem.get(boost).getType().equals("Universal")) {
									pDMGItem.get(boost).effect(pTeam.get(num));
									pDMGItem.remove(boost);	
								} else {
									JOptionPane.showMessageDialog(null, pDMGItem.get(boost).getDMGName() + " can not be applied on " + pTeam.get(num).getName() + "!\n" + 
											pDMGItem.get(boost).getDMGName() + " (" + pDMGItem.get(boost).getType() + ") | " + pTeam.get(num).getName() + " (" + pTeam.get(num).getType() + ")",
											"Warning", JOptionPane.WARNING_MESSAGE);
								}// if item's effect is appliable on the pokemon
								
							}// if...else if...else
							break;
						// -------------------------------------------------------------------------------------------------------------------------------------------- // Revive
						case "Revive":
							if(pTeam.get(num).getHP() > 0) {
								JOptionPane.showMessageDialog(null, pTeam.get(num).getName() + " still standing!", "Oh no!", JOptionPane.ERROR_MESSAGE, pTeam.get(num).getImage());
							} else if(pRevivers.isEmpty()) {
								JOptionPane.showMessageDialog(null, "There's no any item to revive " + pTeam.get(num).getName() + "!", "Oh no!", JOptionPane.ERROR_MESSAGE);
							} else {
								int revive = selectRevive();
								if(revive == -1) break;
								
								pRevivers.get(revive).effect(pTeam.get(num));
								pRevivers.remove(revive);
								pTeam.get(num).setFight(true);
								pTeam.get(num).setImage(pTeam.get(num).getName() + "InFight");
							}// if...else if...else
							break;
						// -------------------------------------------------------------------------------------------------------------------------------------------- // Catch the enemy pokemon 
						case "Catch the enemy pokemon":
							if(PokeBall.isEmpty()) {
								JOptionPane.showMessageDialog(null, "There's no any pokeball with you!", "Oh no!", JOptionPane.ERROR_MESSAGE);
								break;
							}// if isEmpty()
							
							int numBall = selectPokeBall();
							if (numBall == -1) break;
							double y;
							int r = rand.nextInt(100) + 1;
							y = PokeBall.get(numBall).catchThePokemon(enemy, 1);
							
							if(r <= (y * 100)) {
								JOptionPane.showMessageDialog(null, enemy.getName() + " was catched!\nChances: " + (y * 100), "Oh yes!", JOptionPane.INFORMATION_MESSAGE);
								pObj.add(enemy);
								caught = true;
							} else {
								JOptionPane.showMessageDialog(null, "Catch wasn't successful!\nChances: " + df1.format((y * 100)), "Oh no!", JOptionPane.ERROR_MESSAGE);
							}// if catch was successful
							PokeBall.remove(numBall);
							break;
					}// switch "method"	
				}// while{} turn
				
				if(caught) break;			// fight is over
				if(!attacked) continue;		// choose again
				
				String hpShow2 = "|";
				for(int i = 1; i <= 10; i++) {
					if(i * enemy.getMaxHP() <= enemy.getHP() * 10) {
						hpShow2 += "=";
					} else {
						hpShow2 += "-";
					}
				}// i < 10
				hpShow2 += "|";
				JOptionPane.showMessageDialog(
			            null,
			            enemy.getName() + " hp ===> " + enemy.getHP() + "/" + enemy.getMaxHP() + "\n" + hpShow2,
			            "Random Easter egg",
			            JOptionPane.QUESTION_MESSAGE,
			            enemy.getImage());
				
				if(enemy.getHP() <= 0) break; // a fainted enemy can't attack
				
				int x = rand.nextInt(3);
				JOptionPane.showMessageDialog(null, enemy.getName() + " attacks with " + enemy.getAbilities()[x][0], "ATTACK!", JOptionPane.WARNING_MESSAGE, enemy.getImage());
				
				int enemyDamage = Integer.parseInt(enemy.getAbilities()[x][1]);
				String enemyDamageType = enemy.getAbilitiesType()[x];
				int def;
				
				if(enemyDamageType.equals("Physical")) {
					def = pTeam.get(num).getDEF();
				} else {
					def = pTeam.get(num).getSpecialDEF();
				}// if
				
				pTeam.get(num).injured(enemy.attack(def, enemyDamage), enemyDamageType);
				
				// set images depending on pokemon's health level
				if(pTeam.get(num).getHP() <= 0) {
					pTeam.get(num).setFight(false);
					JOptionPane.showMessageDialog(null, pTeam.get(num).getName() + " has fallen!", "Oh no!", JOptionPane.ERROR_MESSAGE);
				} else if(pTeam.get(num).getHP() <= (pTeam.get(num).getMaxHP() * 0.5)){// if hp <= 0
					pTeam.get(num).setImage("Despair" + pTeam.get(num).getName());
			    }
				
				Alive = false;
				for(int i = 0; i < pTeam.size(); i++) {
					if(pTeam.get(i).getHP() > 0 || !pRevivers.isEmpty()) {
						Alive = true;
					}// if
				}// i < pTeam.size()
			}// while enemy's hp > 0
			
			if(caught) {
				enemy.setFight(false);
			} else if(enemy.getHP() <= 0) {
				JOptionPane.showMessageDialog(null, enemy.getName() + " defeated!", "Yeah!", JOptionPane.INFORMATION_MESSAGE);
				
				int exp = rand.nextInt(20) + 10;	
				exp /= pTeam.size();
				JOptionPane.showMessageDialog(null, "Every pokemon in the team got " + exp + " experience points!");
				
				for(int i = 0; i < pTeam.size(); i++) {
					pTeam.get(i).setLVLPoints(exp);	
				}// i < pTeam.size()
				
				int x2 = rand.nextInt(1500) + 1000;
				credits += x2;
				JOptionPane.showMessageDialog(null, "Credits in a reward: " + x2);
			} else if(!Alive) {
				JOptionPane.showMessageDialog(null, "Your team was defeated!", "Oh no!", JOptionPane.ERROR_MESSAGE);
			}// if...else if...else if
			
			for(int i = 0; i < pTeam.size(); i++) {
				pTeam.get(i).setFight(false);
				if(pTeam.get(i).getHP() <= (pTeam.get(i).getMaxHP() * 0.5)) {
					pTeam.get(i).setImage("Despair" + pTeam.get(i).getName());
				}// if hp <= 50%
			}// i < pTeam.size()
			
			if(num != -1) {
				WorldMap[rX][rY] = ' ';
			}// if the player did not leave
			break;
			// ---------------------------------------------------------------------------------------------- // case 1
			case 1: JOptionPane.showMessageDialog(null, "You escaped the fight!"); break;
		}// switch "answer"
	}// fight	
	
	
	// ========== store ========== // Shows the store menu
	public void store() {
			String[][] products = new String[16][2];
			// product names
			products[0][0]  = "Small Potion";
			products[1][0]  = "Great Potion";
			products[2][0]  = "Master Potion";
			products[3][0]  = "Reviver";
			products[4][0]  = "Rejuvenator";
			products[5][0]  = "X Attack";
			products[6][0]  = "PokeBall";
			products[7][0]  = "PokeBall Ultra";
			products[8][0]  = "PokeBall Master";
			products[9][0]  = "Pokemon egg";
			products[10][0] = "Champ Crown";
			products[11][0] = "Thunder Shard";
			products[12][0] = "Tsunami";
			products[13][0] = "Fire Tornado";
			products[14][0] = "Poisoned Spike";
			products[15][0] = "Earth Mover";
			//product prices	
			products[0][1]  = "200";
			products[1][1]  = "450";
			products[2][1]  = "800";
			products[3][1]  = "1250";
			products[4][1]  = "2500";
			products[5][1]  = "700";
			products[6][1]  = "200";
			products[7][1]  = "500";
			products[8][1]  = "1000";
			products[9][1]  = "1000";
			products[10][1] = "3000";
			products[11][1] = "900";
			products[12][1] = "1200";
			products[13][1] = "900";
			products[14][1] = "500";
			products[15][1] = "500";
			
			String[][] items = new String[5][2];
			String purchase;
			int x;
			for(int i = 0; i < 5; i++) {
				x = rand.nextInt(products.length); 
				items[i][0] = products[x][0];
				items[i][1] = products[x][1];
			}// i < 5
			
			purchase = JOptionPane.showInputDialog(null, "=========== SHOP ===========\n" +
														 "[1] " + items[0][0] + " " + items[0][1] + " credits\n" +
														 "[2] " + items[1][0] + " " + items[1][1] + " credits\n" +
														 "[3] " + items[2][0] + " " + items[2][1] + " credits\n" +
														 "[4] " + items[3][0] + " " + items[3][1] + " credits\n" +
														 "[5] " + items[4][0] + " " + items[4][1] + " credits\n");
			
	 		if (purchase == null) {
	 		    return;
	 		}// cancer button
	 		
	 		
 			       if(purchase.equals("1") || purchase.equalsIgnoreCase(items[0][0])) {
 				PurchaseCheck(items[0][0], items[0][1]);
 			} else if(purchase.equals("2") || purchase.equalsIgnoreCase(items[1][0])) {
 				PurchaseCheck(items[1][0], items[1][1]);
 			} else if(purchase.equals("3") || purchase.equalsIgnoreCase(items[2][0])) {
 				PurchaseCheck(items[2][0], items[2][1]);
 			} else if(purchase.equals("4") || purchase.equalsIgnoreCase(items[3][0])) {
 				PurchaseCheck(items[3][0], items[3][1]);
 			} else if(purchase.equals("5") || purchase.equalsIgnoreCase(items[4][0])) {
 				PurchaseCheck(items[4][0], items[4][1]);
 			} else {
 				JOptionPane.showMessageDialog(null, "Incorrect input!");
 			}// if()...else if()...else if()...else if()...else if()...else	
	}// store
		
		
	// ========== PurchaseCheck ========== //
	public void PurchaseCheck(String name, String price){
		int cost = Integer.parseInt(price);
		
		if(credits < cost) {
			JOptionPane.showMessageDialog(null, "Not enough credits! You have " + credits + ", you need " + cost);
			return;
		}// if not enough credits
		while(true) {
			switch(name) {
				// healing items
				case "Small Potion":    pHPItem.add(new Berries(name, 20));  break;
				case "Great Potion":    pHPItem.add(new Berries(name, 50));  break;
				case "Master Potion":   pHPItem.add(new Berries(name, 100)); break;
				// revivers
				case "Reviver":         pRevivers.add(new Reviver(name, 100)); break;
				case "Rejuvenator":     pRevivers.add(new Reviver(name, 100, 1.2, 1.1)); break;
				// damage boosters
				case "X Attack":        pDMGItem.add(new Damage_Item_Simple(name, 1.2, "Universal")); break;
				case "Champ Crown":     pDMGItem.add(new Damage_Special(name, 1.5, 1.3, "Universal")); break;
				case "Thunder Shard":	pDMGItem.add(new Damage_Special(name, 1.2, "Electrical")); break; 
				case "Tsunami":			pDMGItem.add(new Damage_Special(name, 1.3, "Water")); break;
				case "Fire Tornado":	pDMGItem.add(new Damage_Special(name, 1.2, "Fire")); break;
				case "Poisoned Spike":	pDMGItem.add(new Damage_Special(name, 1.1, "Grass")); break;
				case "Earth Mover":     pDMGItem.add(new Damage_Special(name, 1.1, 1.1, "Grass")); break;
				// pokeballs
				case "PokeBall":        PokeBall.add(new PokeBalls(1, "pokeball", name));   break;
				case "PokeBall Ultra":  PokeBall.add(new PokeBalls(2, "greatball", name));   break;
				case "PokeBall Master": PokeBall.add(new PokeBalls(255, "masterball", name)); break;
				// Pokemon
				case "Pokemon egg":		pObj.add(makeAPokemon());
			}// switch "name"
		credits -= cost;
		JOptionPane.showMessageDialog(null, "You bought " + name + "!\nCredits left: " + credits);
		}
		
		
	}// PurchaseCheck
	
	
		
	// ========== bushNomNom ========== // Allows you to take a berries
	public  void bushNomNom() {
			String[] options = {"Yes", "Hell naaah"};
			
			int answer = JOptionPane.showOptionDialog(null, "Do you want to gather the berries from this bush?", "Bush",JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
			
			if(answer == -1) {
				answer = 1;
			}// if answer == -1
			
			switch(answer) {
			case 0: // if "Yes"
					int x = rand.nextInt(100) + 1;
					HP_Item berrie;
					DMG_Booster berrie2;
					
					if(x < 60) {
					 berrie = new Berries("Green Berrie", 5);          	    // 60%
					 JOptionPane.showMessageDialog(null, berrie.getMedName() + " was added to your inventory!");
					 pHPItem.add(berrie);
					} else if(x < 90) {
					 berrie = new Berries("Red Berrie", 7);   		  	    // 30%
					 JOptionPane.showMessageDialog(null, berrie.getMedName() + " was added to your inventory!");
					 pHPItem.add(berrie);
					} else {
					 berrie2 = new Damage_Item_Simple("Spicy Berrie", 1.1, "Universal"); // 10%
					 JOptionPane.showMessageDialog(null, berrie2.getDMGName() + " was added to your inventory!");
					 pDMGItem.add(berrie2);
					}// if...else if...else
					
					WorldMap[rX][rY] = ' ';
					break;
			case 1: //if "Hell naaah"
				    JOptionPane.showMessageDialog(null, "You decided to leave this bush alone");
			}// switch "answer"
	}// bushNomNom
	
	
	
	// ========== randomEvent ========== // Initialize a random event
	public void randomEvent() {
		String[] options = {"Search for items", "Leave"};
		int answer = JOptionPane.showOptionDialog(null, "You found the place that looks like it may give you something", "Fight!",JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
		
		switch(answer) {
		case 0:
			int x = rand.nextInt(2) + 1; 
			switch(x) {
			case 1: if((rand.nextInt(15) + 1) == 6 && !pObj.isEmpty()) {JOptionPane.showMessageDialog(null, "A magical item was found!");
														randomLVLUp();
														WorldMap[rX][rY] = ' ';
														break;
														
														} else {
															JOptionPane.showMessageDialog(null, "You looked up the place, but found nothing");
															WorldMap[rX][rY] = ' ';
															break;
														}// if lucky enough
			
			case 2:	if((rand.nextInt(15) + 1) == 7) {JOptionPane.showMessageDialog(null, "You found the pokemon egg!");
														pObj.add(makeAPokemon());
														pObj.getLast().showInfo();
														WorldMap[rX][rY] = ' ';
														break;
														} else {
															JOptionPane.showMessageDialog(null, "You looked up the place, but found nothing");
															WorldMap[rX][rY] = ' ';
															break;
														}// if lucky enough
			}// switch "x"
			break;
		case 1:
			JOptionPane.showMessageDialog(null, "You decided that it doesn't worth it");
			break;
		}
	
					
	}// randomEvent
	
	
	
	
	//================= ShowInfo =================// Opens the main menu
		public void ShowInfo() {	
	    String[] methodList2 = {
	        "W/A/S/D - Move",
	        "Inventory",
	        "My team",
	        "Pokemons",
	        "Quit"
	    };

	    while(true) {
	        String method2 = (String) JOptionPane.showInputDialog(
	            null,
	              "========================================\n"
	            + "						POKEMON GAME & STUFF\nCredits: " + credits + "\n"
	            + "========================================",
	            "Main Menu",
	            JOptionPane.QUESTION_MESSAGE,
	            null,
	            methodList2,
	            methodList2[0]
	        );

	        if (method2 == null || method2.equals("Quit")) {
	            JOptionPane.showMessageDialog(null, "Bye!");
	            System.exit(0);
	        }// if

	        switch (method2) {
	            case "W/A/S/D - Move":
	                rCTRL();
	                break;

	            case "Inventory":
	                inventory();
	                break;	  
	                
	            case "My team":  
	            	if(!pTeam.isEmpty()) {
		            	String str = "";
		            	for(int i = 0; i < pTeam.size(); i++) {
		            		str += pTeam.get(i).getName() + " " + pTeam.get(i).getHP() + "/" + pTeam.get(i).getMaxHP() + " (" + pTeam.get(i).getType() + ")\n";
		            		str += ("+").repeat(25);
		            		str += "\n";
		            	}// i < pTeam.size()
		            	JOptionPane.showMessageDialog(null, str, "My team", JOptionPane.INFORMATION_MESSAGE);
	            	} else {
	            		JOptionPane.showMessageDialog(null, "No pokemon was added to your team yet!", "Oh no!", JOptionPane.WARNING_MESSAGE);
	            	}// if there any pokemon in your team
	            	break;
				case "Pokemons":
				
				    if (!pObj.isEmpty()) {
				
				        int num = selectPokemon();
				        if (num == -1) 
				        	break;
				        String[] methodList = {
				            "Information",
				            "Heal",
				            "LVL Up",
				            "Evolve",
				            "Revive",
				            "Add to the team",
				            "Free"
				        };
				        while(true) {
				        String method = (String) JOptionPane.showInputDialog(
				            null,
				            "Choose an action",
				            "Choose method",
				            JOptionPane.QUESTION_MESSAGE,
				            null,
				            methodList,
				            methodList[0]
				        );
				
				        if (method == null) // cancer button
				            break;
				        
				
				        switch (method) {
				            case "Information":
				                pObj.get(num).showInfo();
				                break;				
				            case "Heal":
				            	if(!pHPItem.isEmpty()) {
				            	int heal = selectHeal();
				            	  if (heal == -1) break;
				                pHPItem.get(heal).effect(pObj.get(num));
				                pHPItem.remove(heal);
				                break;	
				            	}
				                JOptionPane.showMessageDialog(null, "No healing items!");
				            	break;
				            case "Revive":
				            	if(!pRevivers.isEmpty()) {
				            	int revive = selectRevive();
				            	if (revive == -1) break;
				                pRevivers.get(revive).effect(pObj.get(num));
				                pRevivers.remove(revive);
				            	}
				            	JOptionPane.showMessageDialog(null, "No revivers!");
				                break;	
				            case "LVL Up":
				            	pObj.get(num).lvlUp(pObj.get(num));
				                break;
				            case "Evolve":
				            	pObj.get(num).evolve(pObj.get(num));
				                break;
				            case "Add to the team":
				                Pokemons pokemonChoose = pObj.get(num);

				                if (pTeam.contains(pokemonChoose)) {
				                    JOptionPane.showMessageDialog(null, "The same pokemon can not be added twice!", "Oh no!", JOptionPane.WARNING_MESSAGE);
				                } else if (pTeam.size() >= 3) {
				                	int numTeam = selectTeam(); 
				                	if (numTeam == -1) break;
				                    pTeam.set(numTeam, pokemonChoose);
				                } else {
				                    pTeam.add(pokemonChoose);
				                    JOptionPane.showMessageDialog(null, pokemonChoose.getName() + " was added to the team! " + pTeam.size() + "/3", "Info", JOptionPane.INFORMATION_MESSAGE);
				                }// if player tries to add the same pokemon
				                break;  
				            case "Free":				
				            	 pObj.get(num).FreePokemon();
				            	 pTeam.remove(pObj.get(num));
				                 pObj.remove(num);
				                break;
				        }// switch "method"
				      }
				    } else {
				    	JOptionPane.showMessageDialog(null, "There's no any pokemon with you", "Oh no!", JOptionPane.ERROR_MESSAGE);
				    }// if !pObj.isEmpty()
				
				    break;


	            
	        }// switch "method2"
	    }// while()
	}// ShowInfo
	
	
		// ========== inventory =========== //
		public void inventory() {
			    String[] methodList2 = {
			        "Healing items",
			        "Revivers",
			        "Damage boosters",
			        "PokeBalls",
			        "Quit"
			    };

			    while(true) {
			        String method2 = (String) JOptionPane.showInputDialog(
			            null,
			              "========================================\n"
			            + "						INVENTORY\n"
			            + "========================================",
			            "Inventory",
			            JOptionPane.QUESTION_MESSAGE,
			            null,
			            methodList2,
			            methodList2[0]
			        );

			        if (method2 == null || method2.equals("Quit")) {
			            break;
			        }// if

			        switch (method2) {
			            case "Healing items":
			                HealArray();
			                break;

			            case "Revivers":
			                ReviveArray();
			                break;
			                
			            case "Damage boosters":
			                DMGArray();
			                break;	
			                
			            case "PokeBalls":
			            	PokeBallsArray();
			                break;
			        }// switch "method2"
			    }// while()
		}// inventory
	
	
		
		
		// ========== HealArray =========== //
		public void HealArray() {
			int green = 0, red = 0, potion = 0, mPotion = 0, gPotion = 0;

			for (int i = 0; i < pHPItem.size(); i++) {
			    switch (pHPItem.get(i).getMedName()) {
			        case "Green Berrie":  green++; 		 break;
			        case "Red Berrie":    red++;   		 break;
			        case "Small Potion":  potion++; 	 break;
			        case "Great Potion":  gPotion++;	 break;
			        case "Master Potion": mPotion++;     break;
			    }// switch "pHPItem.get(i).getMedName()"
			}// i < pHPItem.size();

			String str = "";
			if (green > 0) 		 str += "Green Berrie: " + green + "x (+5 HP)\n";
			if (red > 0) 		 str += "Red Berrie: " + red + "x (+7 HP)\n";
			if (potion > 0) 	 str += "Small Potion: " + potion + "x (+20 HP)\n";
			if (gPotion > 0) 	 str += "Great Potion: " + gPotion + "x (+50 HP)\n";
			if (mPotion > 0) 	 str += "Master Potion: " + mPotion + "x (+100 HP)\n";

		    if (str.isEmpty()) {
		    	JOptionPane.showMessageDialog(null, "¯\\_(ツ)_/¯");
		    } else {
		        JOptionPane.showMessageDialog(null, str, "Healing items", JOptionPane.INFORMATION_MESSAGE);
		    }// if.else
		}// HealArray
		
		
		// ========== ReviveArray =========== //
				public void ReviveArray() {
					int reviver = 0, rejuvenator = 0;

					for (int i = 0; i < pRevivers.size(); i++) {
					    switch (pRevivers.get(i).getMedName()) {
					        case "Reviver":   	  reviver++;     break;
					        case "Rejuvenator":   rejuvenator++; break;
					    }// switch "pHPItem.get(i).getMedName()"
					}// i < pHPItem.size();

					String str = "";
					if (reviver > 0) 	 str += "Reviver: " + reviver + "x (revives pokemon)\n";
					if (rejuvenator > 0) str += "Rejuvenator: " + rejuvenator + "x (revives pokemon +20% DMG, +10% DEF)\n";

				    if (str.isEmpty()) {
				    	JOptionPane.showMessageDialog(null, "¯\\_(ツ)_/¯");
				    } else {
				        JOptionPane.showMessageDialog(null, str, "Reviving items", JOptionPane.INFORMATION_MESSAGE);
				    }// if.else
				}// ReviveArray
		
		

		// ========== DMGArray =========== //
		public void DMGArray() {
		    int spicyBerrie = 0, xAttack = 0, champCrown = 0, thunderShard = 0, tsunami = 0, fireTornado = 0, poisonedSpike = 0, earthMover = 0;

		    for (int i = 0; i < pDMGItem.size(); i++) {

		        switch (pDMGItem.get(i).getDMGName()) {
		            case "Spicy Berrie":  spicyBerrie++;  	break;
		            case "X Attack":      xAttack++;      	break;
		            case "Champ Crown":   champCrown++;   	break;
		            case "Thunder Shard": thunderShard++; 	break;
		            case "Earth Mover":   earthMover++;   	break;
		            case "Fire Tornado":  fireTornado++;    break;
		            case "Poisoned Spike":poisonedSpike++;  break;
		            case "Tsunami": 	  tsunami++; 		break;
		        }// switch "pDMGItem.get(i).getDMGName()"

		    }// i < pDMGItem.size();

		    String str = "";
		    if (spicyBerrie > 0)   str += "Spicy Berrie: " + spicyBerrie + "x (+10% DMG)\n";
		    if (xAttack > 0) 	   str += "X Attack: " + xAttack + "x (+20% DMG)\n";
		    if (champCrown > 0)    str += "Champ Crown: " + champCrown + "x (+50% DMG +30% Elemental damage)\n";
		    if (thunderShard > 0)  str += "Thunder Shard: " + thunderShard + "x (+20% electric DMG)\n";
		    if (tsunami > 0)       str += "Tsunami: " + tsunami + "x (+30% water DMG)\n";
		    if (fireTornado > 0)   str += "Fire Tornado: " + fireTornado + "x (+20% fire DMG)\n";
		    if (poisonedSpike > 0) str += "Poisoned Spike: " + poisonedSpike + "x (+10% grass DMG)\n";
		    if (earthMover > 0)    str += "Earth Mover: " + earthMover + "x (+10% grass DMG +10% DMG)\n";
		    
		    if (str.isEmpty()) {
		        JOptionPane.showMessageDialog(null, "¯\\_(ツ)_/¯");
		    } else {
		        JOptionPane.showMessageDialog(null, str, "Damage boosters", JOptionPane.INFORMATION_MESSAGE);
		    }
		}// DMGArray
		
		// ========== PokeBallsArray =========== //
		public void PokeBallsArray() {
		    int ball = 0, ballGreat = 0, masterBall = 0;

		    for (int i = 0; i < PokeBall.size(); i++) {

		        switch (PokeBall.get(i).getBallName()) {
		            case "PokeBall":  		ball++;  		break;
		            case "PokeBall Ultra":  ballGreat++;  break;
		            case "PokeBall Master": masterBall++; break;
		        }// switch "pDMGItem.get(i).getDMGName()"

		    }// i < pDMGItem.size();

		    String str = "";
		    if (ball > 0)   	 str += "PokeBall: " + ball + "x (1x chances to catch a pokemon)\n";
		    if (ballGreat > 0) 	 str += "PokeBall Ultra: " + ballGreat + "x (2x chances to catch a pokemon)\n";
		    if (masterBall > 0)  str += "PokeBall Master: " + masterBall + "x (guaranteed pokemon catch)\n";
		    
		    if (str.isEmpty()) {
		        JOptionPane.showMessageDialog(null, "¯\\_(ツ)_/¯");
		    } else {
		        JOptionPane.showMessageDialog(null, str, "PokeBalls", JOptionPane.INFORMATION_MESSAGE);
		    }
		}// PokeBallsArray
		
		
		
		// ========== makeAPokemon ========== //
		public Pokemons makeAPokemon() {
			Pokemons object = null;
			String name;
			String way;
			int hp    = Pokedatnis.rand.nextInt(21) + 40;  
			int lvl   = 1;   
			int dmg   = Pokedatnis.rand.nextInt(21) + 40;  
			int spDMG = Pokedatnis.rand.nextInt(26) + 40;  
			int def   = Pokedatnis.rand.nextInt(5)  + 10;  
			int spDEF = Pokedatnis.rand.nextInt(10) + 20;  
			String[][] abilities;
			String[]   abilitiesType;
			String[] elecP = {"Pikachu", "Mareep", "Shinx", "Electrike"};
			String[] waterP= {"Squirtle", "Mudkip", "Magikarp", "Totodile"};
			String[] fireP = {"Charmander", "Cyndaquil", "Torchic", "Vulpix"};
			String[] grassP= {"Bulbasaur", "Treecko", "Rowlet", "Chikorita"};

			
			
			switch(rand.nextInt(4) + 1) {
			case 1:
				 name = elecP[rand.nextInt(elecP.length)];
				 way = name.toLowerCase();
				 abilities = abilitietArr(name, dmg, spDMG);
				 abilitiesType = abilitietTypeArr(way);
				 object = new ElectricP(hp, lvl, dmg, spDMG, def, spDEF, "Electrical", name, way, "Common", abilities, abilitiesType, "Grass", "Electrical");
				break;
			case 2:
				 name = fireP[rand.nextInt(fireP.length)];
				 way = name.toLowerCase();
				 abilities = abilitietArr(name, dmg, spDMG);
				 abilitiesType = abilitietTypeArr(way);
				 object = new FireP(hp, lvl, dmg, spDMG, def, spDEF, "Fire", name, way, "Common", abilities, abilitiesType, "Water", "Fire", "Grass");
				break;
			case 3:
				 name = grassP[rand.nextInt(grassP.length)];
				 way = name.toLowerCase();
				 abilities = abilitietArr(name, dmg, spDMG);
				 abilitiesType = abilitietTypeArr(way);
				 object = new GrassP(hp, lvl, dmg, spDMG, def, spDEF, "Grass", name, way, "Common", abilities, abilitiesType, "Fire", "Grass", "Electrical");
				break;
			case 4:
				 name = waterP[rand.nextInt(waterP.length)];
				 way = name.toLowerCase();
				 abilities = abilitietArr(name, dmg, spDMG);
				 abilitiesType = abilitietTypeArr(way);
				 object = new WaterP(hp, lvl, dmg, spDMG, def, spDEF, "Water", name, way, "Common", abilities, abilitiesType, "Grass", "Electrical", "Fire", "Water");
				break;
			}// switch "rand 1-4"
			
			return object;
		}// makeAPokemon
		
		// ========== abilitietArr ========== // { {ability, power}, ... }
				public String[][] abilitietArr(String name, int dmg, int spdmg) {
					String[][] arr = null;
					switch(name.toLowerCase()) {
					// Electrical
					case "pikachu":    arr = new String[][] { {"Quick Attack", Integer.toString(dmg)}, {"Electric Hit", Integer.toString(spdmg)}, {"Thunderbolt", Integer.toString((int) Math.ceil(spdmg * 2))} }; break;
					case "mareep":     arr = new String[][] { {"Tackle", Integer.toString(dmg)},       {"Static Shock", Integer.toString(spdmg)}, {"Thunder Wave", Integer.toString((int) Math.ceil(spdmg * 2))}}; break;
					case "shinx":      arr = new String[][] { {"Bite", Integer.toString(dmg)},         {"Spark", Integer.toString(spdmg)},        {"Thunder Fang", Integer.toString((int) Math.ceil(spdmg * 2))}}; break;
					case "electrike":  arr = new String[][] { {"Tackle", Integer.toString(dmg)},       {"Charge Beam", Integer.toString(spdmg)},  {"Discharge", Integer.toString((int) Math.ceil(spdmg * 2))}   }; break;
					// Water
					case "squirtle":   arr = new String[][] { {"Tackle", Integer.toString(dmg)},       {"Water Gun", Integer.toString(spdmg)},    {"Hydro Pump", Integer.toString((int) Math.ceil(spdmg * 2))}  }; break;
					case "mudkip":     arr = new String[][] { {"Tackle", Integer.toString(dmg)},       {"Water Gun", Integer.toString(spdmg)},    {"Surf", Integer.toString((int) Math.ceil(spdmg * 2))} 		}; break;
					case "magikarp":   arr = new String[][] { {"Tackle", Integer.toString(dmg)},       {"Flail", Integer.toString(spdmg)},        {"Bubble Beam", Integer.toString((int) Math.ceil(spdmg * 2))} }; break;
					case "totodile":   arr = new String[][] { {"Scratch", Integer.toString(dmg)},      {"Water Gun", Integer.toString(spdmg)},    {"Aqua Tail", Integer.toString((int) Math.ceil(spdmg * 2))}   }; break;
					// Fire
					case "charmander": arr = new String[][] { {"Scratch", Integer.toString(dmg)},      {"Ember", Integer.toString(spdmg)},        {"Flamethrower", Integer.toString((int) Math.ceil(spdmg * 2))}}; break;
					case "cyndaquil":  arr = new String[][] { {"Tackle", Integer.toString(dmg)},       {"Ember", Integer.toString(spdmg)},        {"Flame Wheel", Integer.toString((int) Math.ceil(spdmg * 2))} }; break;
					case "torchic":    arr = new String[][] { {"Peck", Integer.toString(dmg)},         {"Ember", Integer.toString(spdmg)},        {"Fire Blast", Integer.toString((int) Math.ceil(spdmg * 2))}  }; break;
					case "vulpix":     arr = new String[][] { {"Quick Attack", Integer.toString(dmg)}, {"Ember", Integer.toString(spdmg)},        {"Fire Spin", Integer.toString((int) Math.ceil(spdmg * 2))}   }; break;
					// Grass
					case "bulbasaur":  arr = new String[][] { {"Tackle", Integer.toString(dmg)},       {"Vine Whip", Integer.toString(spdmg)},    {"Solar Beam", Integer.toString((int) Math.ceil(spdmg * 2))}  }; break;
					case "treecko":    arr = new String[][] { {"Pound", Integer.toString(dmg)},        {"Absorb", Integer.toString(spdmg)},       {"Leaf Blade", Integer.toString((int) Math.ceil(spdmg * 2))}  }; break;
					case "rowlet":     arr = new String[][] { {"Peck", Integer.toString(dmg)},         {"Razor Leaf", Integer.toString(spdmg)},   {"Leaf Storm", Integer.toString((int) Math.ceil(spdmg * 2))}  }; break;
					case "chikorita":  arr = new String[][] { {"Tackle", Integer.toString(dmg)},       {"Razor Leaf", Integer.toString(spdmg)},   {"Petal Dance", Integer.toString((int) Math.ceil(spdmg * 2))} }; break;
					}// switch "name"
					return arr;
				}// abilitietArr

				// ========== abilitietTypeArr ========== // Same order as abilitietArr. "None" = physical damage
				public String[] abilitietTypeArr(String name) {
					switch(name.toLowerCase()) {
					// Electrical
					case "pikachu": case "mareep": case "shinx": case "electrike":
						return new String[] {"Physical", "Electrical", "Electrical"};

					// Water
					case "squirtle": case "mudkip": case "magikarp": case "totodile":
						return new String[] {"Physical", "Water", "Water"};

					// Fire
					case "charmander": case "cyndaquil": case "torchic": case "vulpix":
						return new String[] {"Physical", "Fire", "Fire"};

					// Grass
					case "bulbasaur": case "treecko": case "rowlet": case "chikorita":
						return new String[] {"Physical", "Grass", "Grass"};
					}// switch "name"
					return null;
				}// abilitietTypeArr
		
		// ========== radnomLVLUp ========== //
		public void randomLVLUp(){
			if(!pObj.isEmpty()) {
				int x = rand.nextInt(pObj.size());
				pObj.get(x).setLVL((pObj.get(x).getLVL() + 1));
				JOptionPane.showMessageDialog(null, pObj.get(x).getName() + "'s level was increased by 1!");
			}//
		}// radnomLVLUp
		
		// ========== selectPokemon ========== //
		public int selectPokemon() {
			 if (!pObj.isEmpty()) {
			int num;
			ArrayList<String> SMTH = new ArrayList<>();
			
	        for (int i = 0; i < pObj.size(); i++) {
	            SMTH.add(pObj.get(i).getName() + " " + pObj.get(i).getHP() + "/" + pObj.get(i).getMaxHP() + " (" + pObj.get(i).getType() + ")");
	        }
	
	        String answer = (String) JOptionPane.showInputDialog(
	        	    null,
	        	    "Which Pokemon will you select?",
	        	    "Select a Pokemon",
	        	    JOptionPane.QUESTION_MESSAGE,
	        	    null,
	        	    SMTH.toArray(),
	        	    SMTH.get(0)
	        	);
	
	        if (answer == null) {
	           return -1;
	        }
	
	        return num = SMTH.indexOf(answer);
		}// if !is.Empty()
			 return 0;
		}// selectPokemon
		
		
		
		// ========== selectPokeBall ========== //
		public int selectPokeBall() {
			 if (!PokeBall.isEmpty()) {
			int num;
			ArrayList<String> SMTH = new ArrayList<>();
			
	        for (int i = 0; i < PokeBall.size(); i++) {
	            SMTH.add(PokeBall.get(i).getBallName() + " " + PokeBall.get(i).getChances() + "x chances for a successful catch");
	        }
	
	        String answer = (String) JOptionPane.showInputDialog(
	        	    null,
	        	    "Which PokeBall will you select?",
	        	    "Select a PokeBall",
	        	    JOptionPane.QUESTION_MESSAGE,
	        	    null,
	        	    SMTH.toArray(),
	        	    SMTH.get(0)
	        	);
	
	        if (answer == null) {
	           return -1;
	        }
	
	        return num = SMTH.indexOf(answer);
		}// if !is.Empty()
			 return 0;
		}// selectPokeBall
		
		
		
		// ========== selectTeam ========== //
		public int selectTeam() {
			 if (!pTeam.isEmpty()) {
			int num;
			ArrayList<String> SMTH = new ArrayList<>();
			
	        for (int i = 0; i < pTeam.size(); i++) {
	            SMTH.add(pTeam.get(i).getName() + " " + pTeam.get(i).getHP() + "/" + pTeam.get(i).getMaxHP() + " (" + pTeam.get(i).getType() + ")");
	        }
	
	        String answer = (String) JOptionPane.showInputDialog(
	        	    null,
	        	    "Which Pokemon will you select?",
	        	    "Select a Pokemon",
	        	    JOptionPane.QUESTION_MESSAGE,
	        	    null,
	        	    SMTH.toArray(),
	        	    SMTH.get(0)
	        	);
	
	        if (answer == null) {
	           return -1;
	        }
	
	        return num = SMTH.indexOf(answer);
		}// if !is.Empty()
			 return 0;
		}// selectTeam
		
		// ========== selectHeal ========== //
		public int selectHeal() {
			 if (!pHPItem.isEmpty()) {
			int num;
			ArrayList<String> SMTH = new ArrayList<>();
			
	        for (int i = 0; i < pHPItem.size(); i++) {
	            SMTH.add(pHPItem.get(i).getMedName() + " (+" + pHPItem.get(i).getEffect(pHPItem.get(i)) + " HP)");
	        }
	
	        String answer = (String) JOptionPane.showInputDialog(
	        	    null,
	        	    "Which heal item will you select?",
	        	    "Select a healing item",
	        	    JOptionPane.QUESTION_MESSAGE,
	        	    null,
	        	    SMTH.toArray(),
	        	    SMTH.get(0)
	        	);
	
	        if (answer == null) {
	           return -1;
	        }
	
	        return num = SMTH.indexOf(answer);
		}// if !is.Empty()
			 return 0;
		}// selectHeal
		
		
		// ========== selectRevive ========== //
		public int selectRevive() {
			 if (!pRevivers.isEmpty()) {
			int num;
			ArrayList<String> SMTH = new ArrayList<>();
			
	        for (int i = 0; i < pRevivers.size(); i++) {
	            SMTH.add(pRevivers.get(i).getMedName() + " (+" + pRevivers.get(i).getEffect(pRevivers.get(i)) + ")");
	        }
	
	        String answer = (String) JOptionPane.showInputDialog(
	        	    null,
	        	    "Which reviver will you select?",
	        	    "Select a reviver",
	        	    JOptionPane.QUESTION_MESSAGE,
	        	    null,
	        	    SMTH.toArray(),
	        	    SMTH.get(0)
	        	);
	
	        if (answer == null) {
	           return -1;
	        }
	
	        return num = SMTH.indexOf(answer);
		}// if !is.Empty()
			 return 0;
		}// selectRevive	
		
		
		// ========== selectRevive ========== //
		public int selectDMG() {
			 if (!pDMGItem.isEmpty()) {
			int num;
			ArrayList<String> SMTH = new ArrayList<>();
			
	        for (int i = 0; i < pDMGItem.size(); i++) {
	            SMTH.add(pDMGItem.get(i).getDMGName() + " (+" + pDMGItem.get(i).getBonus() + "DMG " + pDMGItem.get(i).getType() + ")");
	        }
	
	        String answer = (String) JOptionPane.showInputDialog(
	        	    null,
	        	    "Which damage booster will you select?",
	        	    "Select a damage booster",
	        	    JOptionPane.QUESTION_MESSAGE,
	        	    null,
	        	    SMTH.toArray(),
	        	    SMTH.get(0)
	        	);
	
	        if (answer == null) {
	           return -1;
	        }
	
	        return num = SMTH.indexOf(answer);
		}// if !is.Empty()
			 return 0;
		}// selectRevive
}// class