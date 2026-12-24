import java.util.*;
import java.util.Random;
class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Random random = new Random();
		String[] pirateShip = new String[6];
		pirateShip[0] = "      _~";
		pirateShip[1] = "   -~ )_)_~";
		pirateShip[2] = "   )_))_))_)";
		pirateShip[3] = "   _!__!__!_";
		pirateShip[4] = "   \\_______/";
		pirateShip[5] = "~~~~~~~~~~~~~~~~";

		String[] ourShip = new String[15];
		ourShip[0] = "                              __  o";
		ourShip[1] = "                            /  |/";
		ourShip[2] = "                          _/___|___________";
		ourShip[3] = "                         /  _______      __\\";
		ourShip[4] = "_____                   /  /_o_||__|    |";
		ourShip[5] = "\\_\\_\\__________________/_____           |";
		ourShip[6] = "      \\                      \\__________|____________";
		ourShip[7] = "       \\     ||                                      |";
		ourShip[8] = "        \\  +_||_+       () () ()                  ___|";
		ourShip[9] = "         \\                                        |";
		ourShip[10] = "          \\     _  ,,          _                 /";
		ourShip[11] = "^^^^^^^^^^ \\_.='' )''  '-._____,' ';____________/__^^^^^^";
		ourShip[12] = "   ^^^^  ^^^^                                   \\__|==%";
		int enemies = (int)Math.floor(Math.random()*(15-5+1)+5);
		int damage = (int)Math.floor(Math.random()*(6-3+1)+5);
		int shipLootg = random.nextInt(30);
		int shipLoots = random.nextInt(30);
		int health = 100;
		int damagedPay = (100 - health)/2;
		int guns = 3;
		int gold = 50;
		int silver = 50;
		int wood = 0;
		int rubber = 0;
		boolean GGun = random.nextBoolean();
		boolean gotAttack = random.nextBoolean();
		boolean hit = random.nextBoolean();
		boolean escape = random.nextBoolean();
		boolean eAttack = random.nextBoolean();
		boolean eRun = false;
		int CWoodCost = random.nextInt(1, 30);
		int CRubberCost = random.nextInt(1, 30);
		int BWoodCost = random.nextInt(1, 30);
		int BRubberCost = random.nextInt(1, 30);
		int SWoodCost = random.nextInt(1, 30);
		int SRubberCost = random.nextInt(1, 30);
		String place = "California";
		System.out.println("Welcome to the Pirate Game!");
		System.out.println("Type in the name of your character: ");
		String name = scanner.next();
		System.out.println("Hi " + name + "!");
		while (true){
			while(enemies < 5){
				enemies = (int)Math.floor(Math.random()*(15-5+1)+5);
			}
			System.out.println("Do you want to see your status(yes or no)?");
			String status = scanner.next();
			if(status.equals("yes")){
				System.out.println("You have " + guns + " guns. You have " + gold + " gold and "  + silver + " silver. You have " + health + " health." + " You have " + wood + " wood and " + rubber + " rubber.");
			}
			if(gold+silver >= 500){
				System.out.println("Do you want to retire(yes or no)?");
				String retire = scanner.next();
				if(retire.equals("yes")){
					break;
				}
			}
			System.out.println("Do you want to travel(yes or no)?");
			System.out.println("You are right now in " + place);
			String travel = scanner.next();
			if(travel.equals("yes")){
				if(place.equals("California")){
					System.out.println("Where do you want to travel to? (Spain or Bejing)");
					place = scanner.next();
					while(!(place.equals("Spain")) && !(place.equals("Bejing"))){
						System.out.println("Try Again.");
						System.out.println("Where do you want to travel to? (Spain or Bejing)");
						place = scanner.next();
					}
				}
				else if(place.equals("Bejing")){
					System.out.println("Where do you want to travel to? (Spain or California)");
					place = scanner.next();
					while(!(place.equals("Spain")) && !(place.equals("California"))){
						System.out.println("Try Again.");
						System.out.println("Where do you want to travel to? (Spain or California)");
						place = scanner.next();
					}
				}else{
					System.out.println("Where do you want to travel to? (California or Bejing)");
					place = scanner.next();
					while(!(place.equals("California")) && !(place.equals("Bejing"))){
						System.out.println("Try Again.");
						System.out.println("Where do you want to travel to? (California or Bejing)");
						place = scanner.next();
					}
				}

				CWoodCost = random.nextInt(1, 30);
				CRubberCost = random.nextInt(1, 30);
				BWoodCost = random.nextInt(1, 30);
				BRubberCost = random.nextInt(1, 30);
				SWoodCost = random.nextInt(1, 30);
				SRubberCost = random.nextInt(1, 30);
				if(gotAttack == true){
					System.out.println("Oh no, pirates are chasing you!");
					for(int i = 0; i < ourShip.length -2; i++){
						System.out.println(ourShip[i]);
					}
					for(int j = 0; j < enemies; j++){
						for(int i = 0; i < pirateShip.length; i++){
							System.out.println(pirateShip[i]);
						}
					}
					while(health > 0 || enemies > 0){
						System.out.println("Do you want to run or fight? There are " + enemies + " pirate ships trying to kill you.");
						String choice = scanner.next();
						if(choice.equals("run")){
							if(escape == true){
								System.out.println("You have escaped!");
								escape = random.nextBoolean();
								break;
							}else{
								System.out.println("You are caught!");
								if(eAttack == true){
									health = health - (enemies*damage);
								}
								eAttack = random.nextBoolean();
								damage = (int)Math.floor(Math.random()*(15-5+1)+5);
								if(health <= 0){
									break;
								}
								System.out.println("You have " + health + " health.");

							}
							escape = random.nextBoolean();
						}
						else if(choice.equals("fight")){
							for(int i = 0; i < guns;i++){
								if(hit == true){
									enemies--;
									System.out.println("You hit the enemy's ship and sank it!");
									System.out.println(enemies +" remain.");
								}else{
									System.out.println("You have missed.");
									System.out.println(enemies +" remain.");
								}
								hit = random.nextBoolean();
								if(enemies == 0){
									System.out.println("You killed all the pirates!");
									System.out.println("You have gained " + shipLootg + " gold and " + shipLoots + " silver!");
									gold = gold + shipLootg;
									silver = silver + shipLoots;
									shipLootg = random.nextInt(30);
									shipLoots = random.nextInt(30);
									break;
								}
							}
							if(enemies == 0){
								break;
							}
							if(enemies == (int)Math.floor(Math.random()*(3-1+1)+1) && eRun == true){
								System.out.println("The pirates have escaped.");
								System.out.println("You have gained " + shipLootg + " gold and " + shipLoots + " silver!");
								gold = gold + shipLootg;
								silver = silver + shipLoots;
								shipLootg = random.nextInt(30);
								shipLoots = random.nextInt(30);
								break;
							}
							if(eAttack == true){
								health = health - (enemies*damage);
							}
							if(health <= 0){
								break;
							}
							System.out.println("You have " + health + " health left.");
							eAttack = random.nextBoolean();
							eRun = random.nextBoolean();

						}
					}
					if(health <= 0){
						System.out.println("You died.");
						break;
					}
					System.out.println("You are now in " + place);
					gotAttack = random.nextBoolean();

				}else{
					gotAttack = random.nextBoolean();
				}
			}
			if(place.equals("California")){
					if(GGun == true){
						System.out.println("Do you want to buy a gun for 15 gold(yes or no)?");
						String gunG = scanner.next();
						if(gunG.equals("yes") && gold >= 15){
							gold = gold - 15;
							guns = guns + 1;
						}
						else if(gunG.equals("yes") && gold < 15){
							System.out.println("You do not have enought money!");
						}
						GGun = random.nextBoolean();
					}
					damagedPay = (100 - health)/2;
					if(health < 100){
						System.out.println("Do you want to heal to 100 health for " + damagedPay + " gold(yes or no)?");
						String heal = scanner.next();
						if(heal.equals("yes")){
							if(gold >= damagedPay){
								health = 100;
								gold -= damagedPay;
								System.out.println("Your health is now 100.");
							}else{
								System.out.println("You do not have enough gold.");
							}
						}
					}
					System.out.println("Do you want to buy or sell(buy or sell)?");
					String option = scanner.next();
					if(option.equals("buy")){
						System.out.println("Do you want to buy wood which is " + CWoodCost + " gold or rubber which is " + CRubberCost + " silver(wood or rubber)?");
						String option2 = scanner.next();
						if(option2.equals("wood")){
							System.out.println("How much wood would you like to buy?");
							int option3 = scanner.nextInt();
							if(option3*CWoodCost <= gold){
								wood = wood + option3;
								gold = gold - (option3*CWoodCost);
							}else{
								while(option3*CWoodCost > gold){
									System.out.println("You do not have enough gold.");
									System.out.println("How much wood would you like to buy?");
									option3 = scanner.nextInt();
								}
								wood = wood + option3;
								gold = gold - (option3*CWoodCost);
							}
						}
						if(option2.equals("rubber")){
							System.out.println("How much rubber would you like to buy?");
							int option4 = scanner.nextInt();
							if(option4*CRubberCost <= silver){
								rubber = rubber + option4;
								silver = silver - (option4*CRubberCost);
							}else{
								while(!(option4*CRubberCost <= silver)){
									System.out.println("You do not have enough silver.");
									System.out.println("How much rubber would you like to buy?");
									option4 = scanner.nextInt();
								}
								rubber = rubber + option4;
								silver = silver - (option4*CRubberCost);
							}
						}
					}
					if(option.equals("sell")){
						System.out.println("Do you want to sell wood at the price of " + CWoodCost + " gold or rubber at the price of " + CRubberCost + " silver(wood or rubber)?");
						String option5 = scanner.next();
						if(option5.equals("wood")){
							System.out.println("How much wood would you like to sell?");
							int option6 = scanner.nextInt();
							if(option6 <= wood){
								wood = wood - option6;
								gold = gold + (option6*CWoodCost);
							}else{
								while(option6 > wood){
									System.out.println("You do not have enough wood.");
									System.out.println("How much wood would you like to sell?");
									option6 = scanner.nextInt();
								}
								wood = wood - option6;
								gold = gold + (option6*CWoodCost);
							}
						}
						if(option5.equals("rubber")){
							System.out.println("How much rubber would you like to sell?");
							int option7 = scanner.nextInt();
							if(option7 <= rubber){
								rubber = rubber - option7;
								silver = silver + (option7*CRubberCost);
							}else{
								while(option7 > rubber){
									System.out.println("You do not have enough rubber.");
									System.out.println("How much rubber would you like to sell?");
									option7 = scanner.nextInt();
								}
								rubber = rubber - option7;
								silver = silver + (option7*CRubberCost);
							}
						}
					}
				}else if(place.equals("Bejing")){
					if(GGun == true){
						System.out.println("Do you want to buy a gun for 15 gold(yes or no)?");
						String gunG = scanner.next();
						if(gunG.equals("yes") && gold >= 15){
							gold = gold - 15;
							guns = guns + 1;
						}
						else if(gunG.equals("yes") && gold < 15){
							System.out.println("You do not have enought money!");
						}
						GGun = random.nextBoolean();
					}
					damagedPay = (100 - health)/2;
					if(health < 100){
						System.out.println("Do you want to heal to 100 health for " + damagedPay + " gold(yes or no)?");
						String heal = scanner.next();
						if(heal.equals("yes")){
							if(gold >= damagedPay){
								health = 100;
								gold -= damagedPay;
								System.out.println("Your health is now 100.");
							}else{
								System.out.println("You do not have enough gold.");
							}
						}
					}
					System.out.println("Do you want to buy or sell(buy or sell)?");
					String option = scanner.next();
					if(option.equals("buy")){
						System.out.println("Do you want to buy wood which is " + BWoodCost + " gold or rubber which is " + BRubberCost + " silver(wood or rubber)?");
						String option2 = scanner.next();
						if(option2.equals("wood")){
							System.out.println("How much wood would you like to buy?");
							int option3 = scanner.nextInt();
							if(option3*BWoodCost <= gold){
								wood = wood + option3;
								gold = gold - (option3*BWoodCost);
							}else{
								while(!(option3*BWoodCost <= gold)){
									System.out.println("You do not have enough gold.");
									System.out.println("How much wood would you like to buy?");
									option3 = scanner.nextInt();
								}
								wood = wood + option3;
								gold = gold - (option3*BWoodCost);
							}
						}
						if(option2.equals("rubber")){
							System.out.println("How much rubber would you like to buy?");
							int option4 = scanner.nextInt();
							if(option4*BRubberCost <= silver){
								rubber = rubber + option4;
								silver = silver - (option4*BRubberCost);
							}else{
								while(!(option4*BRubberCost <= silver)){
									System.out.println("You do not have enough silver.");
									System.out.println("How much rubber would you like to buy?");
									option4 = scanner.nextInt();
								}
								rubber = rubber + option4;
								silver = silver - (option4*BRubberCost);
							}
						}
					}
					if(option.equals("sell")){
						System.out.println("Do you want to sell wood at the price of " + BWoodCost + " gold or rubber at the price of " + BRubberCost + " silver(wood or rubber)?");
						String option5 = scanner.next();
						if(option5.equals("wood")){
							System.out.println("How much wood would you like to sell?");
							int option6 = scanner.nextInt();
							if(option6 <= wood){
								wood = wood - option6;
								gold = gold + (option6*BWoodCost);
							}else{
								while(option6 > wood){
									System.out.println("You do not have enough wood.");
									System.out.println("How much wood would you like to sell?");
									option6 = scanner.nextInt();
								}
								wood = wood - option6;
								gold = gold + (option6*BWoodCost);
							}
						}
						if(option5.equals("rubber")){
							System.out.println("How much rubber would you like to sell?");
							int option7 = scanner.nextInt();
							if(option7 <= rubber){
								rubber = rubber - option7;
								silver = silver + (option7*BRubberCost);
							}else{
								while(option7 > rubber){
									System.out.println("You do not have enough rubber.");
									System.out.println("How much rubber would you like to sell?");
									option7 = scanner.nextInt();
								}
								rubber = rubber - option7;
								silver = silver + (option7*BRubberCost);
							}
						}
					}
				}else{
					if(GGun == true){
						System.out.println("Do you want to buy a gun for 15 gold(yes or no)?");
						String gunG = scanner.next();
						if(gunG.equals("yes") && gold >= 15){
							gold = gold - 15;
							guns = guns + 1;
						}
						else if(gunG.equals("yes") && gold < 15){
							System.out.println("You do not have enought money!");
						}
						GGun = random.nextBoolean();
					}
					damagedPay = (100 - health)/2;
					if(health < 100){
						System.out.println("Do you want to heal to 100 health for " + damagedPay + " gold(yes or no)?");
						String heal = scanner.next();
						if(heal.equals("yes")){
							if(gold >= damagedPay){
								health = 100;
								gold -= damagedPay;
								System.out.println("Your health is now 100.");
							}else{
								System.out.println("You do not have enough gold.");
							}
						}
					}
					System.out.println("Do you want to buy or sell(buy or sell)?");
					String option = scanner.next();
					if(option.equals("buy")){
						System.out.println("Do you want to buy wood which is " + SWoodCost + " gold or rubber which is " + SRubberCost + " silver(wood or rubber)?");
						String option2 = scanner.next();
						if(option2.equals("wood")){
							System.out.println("How much wood would you like to buy?");
							int option3 = scanner.nextInt();
							if(option3*SWoodCost <= gold){
								wood = wood + option3;
								gold = gold - (option3*SWoodCost);
							}else{
								while(!(option3*SWoodCost <= gold)){
									System.out.println("You do not have enough gold.");
									System.out.println("How much wood would you like to buy?");
									option3 = scanner.nextInt();
								}
								wood = wood + option3;
								gold = gold - (option3*SWoodCost);
							}
						}
						if(option2.equals("rubber")){
							System.out.println("How much rubber would you like to buy?");
							int option4 = scanner.nextInt();
							if(option4*SRubberCost <= silver){
								rubber = rubber + option4;
								silver = silver - (option4*SRubberCost);
							}else{
								while(!(option4*SRubberCost <= silver)){
									System.out.println("You do not have enough silver.");
									System.out.println("How much rubber would you like to buy?");
									option4 = scanner.nextInt();
								}
								rubber = rubber + option4;
								silver = silver - (option4*SRubberCost);
							}
						}
					}
					if(option.equals("sell")){
						System.out.println("Do you want to sell wood at the price of " + SWoodCost + " gold or rubber at the price of " + SRubberCost + " silver(wood or rubber)?");
						String option5 = scanner.next();
						if(option5.equals("wood")){
							System.out.println("How much wood would you like to sell?");
							int option6 = scanner.nextInt();
							if(option6 <= wood){
								wood = wood - option6;
								gold = gold + (option6*SWoodCost);
							}else{
								while(option6 > wood){
									System.out.println("You do not have enough wood.");
									System.out.println("How much wood would you like to sell?");
									option6 = scanner.nextInt();
								}
								wood = wood - option6;
								gold = gold + (option6*SWoodCost);
							}
						}
						if(option5.equals("rubber")){
							System.out.println("How much rubber would you like to sell?");
							int option7 = scanner.nextInt();
							if(option7 <= rubber){
								rubber = rubber - option7;
								silver = silver + (option7*SRubberCost);
							}else{
								while(option7 > rubber){
									System.out.println("You do not have enough rubber.");
									System.out.println("How much rubber would you like to sell?");
									option7 = scanner.nextInt();
								}
								rubber = rubber - option7;
								silver = silver + (option7*SRubberCost);
							}
						}
					}
				}
		}
		System.out.println("Thank you for playing Pirates!\n Have a great day!");
	}
} 