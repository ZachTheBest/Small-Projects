/*Other things I can add to my project
 * Option for 2 players Done
 * Letting players choose their color Done
 * Adding better graphics
 * */





import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.Timer;

//This is where the game is going to run
public class Game extends JPanel implements ActionListener {
	public static String winner = ""; //String that is going to be printed containing the winner
	private static Board b = new Board(); //The Board class that is able to check win and has the Color board
	
	//Drawing each frame so the board can change
    public void drawFrame(Graphics g, int frameNumber, int width, int height) {
    	
    	//Creating board and updating it
		for(int i = 0; i < 7; i++) {
			for(int j = 0; j < 6; j++) {
				b.placeToken(i, j, b.board[i][j], g);
			}
		}
    }

    
    public static void main(String[] args) {
    	Scanner scanner = new Scanner(System.in);
    	
        System.out.println("Welcome to Connect 4 Game");
        
        //Introduction to game
        System.out.println("This is a game played on a 7 by 6 slot board. You take turns dropping checkers into the slots/columns.\n"
        		+ "Aim to make a horizontal, vertical, or diagonal line of 4 checkers of your color.\n"
        		+ "Use your checkers to block your opponent's lines of 4.\n");
        
        //Whether the user wants to do one player or two player
        int choice = 0;
        do {
        	System.out.println("One player or Two players(1 or 2)?");
        	try {
        		choice = scanner.nextInt();
        	} catch(InputMismatchException e) {
        		System.out.println("Please input a number.");
        		scanner.next();
        	}
        } while(choice != 1 && choice != 2);
        
        
        
        //Drawing the window
        JFrame window = new JFrame("Connect 4 Game");
        
        //Creating the game
        Game drawingArea = new Game();
        
        //Setting the background and what is going to be on the window
        drawingArea.setBackground(Color.BLUE);
        window.setContentPane(drawingArea);
        
        //Sets the dimensions of the window
        drawingArea.setPreferredSize(new Dimension(700,600));
        
        //Sets the location and other factors
        window.pack();
        window.setLocation(100,50);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(true);
        
        //Timer for how fast the drawFrame should be run
        Timer frameTimer = new Timer(10,drawingArea);
        
        //Let the window be visible to the user and start the timer
        window.setVisible(true);
        frameTimer.start();
        
        
        //Checks if the user wants to do 1 or 2 player
        if(choice == 1) {
        	//One player
        	
        	Player p = new Player(drawingArea.getColor(scanner, drawingArea));
        	
        	do {
        		//Starts the round
            	drawingArea.roundP1(scanner, p);
            	
            	//Checks if the board is full
            	if(drawingArea.fullBoard()) {
            		break;
            	}
            	
            	//Breaks if the winner is chosen
            } while(winner.equals(""));
        } else {
        	//2 Player
        	
        	//Creates the two players and asks for the color
        	System.out.println("Player 1: ");
        	Player p1 = new Player(drawingArea.getColor(scanner, drawingArea));
        	System.out.println("Player 2: ");
        	Player p2 = new Player(drawingArea.getColor(scanner, drawingArea));
        	
        	do {
        		//Starts the round
            	drawingArea.roundP2(scanner, p1, p2);
            	
            	//Checks if the board is full
            	if(drawingArea.fullBoard()) {
            		break;
            	}
            	
            } while(winner.equals(""));
        }
        
        System.out.println(winner);
        
        
        
        TextArea textArea = new TextArea(winner);
        
        textArea.setBounds(200, 200, 200, 100);
        
        window.add(textArea);
        window.setLayout(null);
        window.setVisible(true);
        
    }
    
    private void roundP1(Scanner scanner, Player p) {
    	//Player's Move
    	
    	//Get user input
    	int playerColumn = 0;
    	do {
    		playerColumn = p.chooseColumn(scanner);
    		
    		if(playerColumn >= 0 && playerColumn <= 6 && b.board[playerColumn][0].equals(Color.WHITE)) {
    			break;
    		}
    		System.out.println("There are no spots left in this column or it is not a column.");
    	} while(true);
    	
    	//Change color of token
    	int counter = 0;
    	while(b.board[playerColumn][counter].equals(Color.WHITE)) {
    		if(counter == 5) {
    			counter++;
    			break;
    		}
    		counter++;
    	}
    	b.board[playerColumn][counter-1] = p.color;
    	
    	if(b.checkWin(playerColumn, counter-1, p.color)) {
    		winner = "Player Wins";
    		return;
    	}
    	
    	//Impossible for it to have no more moves because there are 42 spots in total so assuming that they go all the way to the end, they will each have 21 moves
    	
    	//Bot's Move
    	int botColumn = 0;
    	do {
    		//Bot makes decision
    		botColumn = Bot.smartAI(b, p);
    		
    		if(b.board[botColumn][0].equals(Color.WHITE)) {
    			break;
    		}
    	} while(true);
    	
    	//Change color of token
    	counter = 0;
    	while(b.board[botColumn][counter].equals(Color.WHITE)) {
    		if(counter == 5) {
    			counter++;
    			break;
    		}
    		counter++;
    	}
    	b.board[botColumn][counter-1] = Bot.color;
    	
    	if(b.checkWin(botColumn, counter-1, Bot.color)) {
    		winner = "Bot Wins";
    		return;
    	}
    }
    
    private void roundP2(Scanner scanner, Player p1, Player p2) {
    	//Player One's Move
    	System.out.println("Player 1: ");
    	//Get user input
    	int player1Column = 0;
    	do {
    		player1Column = p1.chooseColumn(scanner);
    		
    		if(player1Column >= 0 && player1Column <= 6 && b.board[player1Column][0].equals(Color.WHITE)) {
    			break;
    		}
    		System.out.println("There are no spots left in this column or it is not a column.");
    	} while(true);
    	
    	//Change color of token
    	int counter = 0;
    	while(b.board[player1Column][counter].equals(Color.WHITE)) {
    		if(counter == 5) {
    			counter++;
    			break;
    		}
    		counter++;
    	}
    	b.board[player1Column][counter-1] = p1.color;
    	
    	if(b.checkWin(player1Column, counter-1, p1.color)) {
    		winner = "Player 1 Wins";
    		return;
    	}
    	
    	//Impossible for it to have no more moves because there are 42 spots in total so assuming that they go all the way to the end, they will each have 21 moves
    	
    	//Player Two's Move
    	System.out.println("Player 2: ");
    	//Get user input
    	int player2Column = 0;
    	do {
    		player2Column = p2.chooseColumn(scanner);
    		
    		if(player2Column >= 0 && player2Column <= 6 && b.board[player2Column][0].equals(Color.WHITE)) {
    			break;
    		}
    		System.out.println("There are no spots left in this column or it is not a column.");
    	} while(true);
    	
    	//Change color of token
    	counter = 0;
    	while(b.board[player2Column][counter].equals(Color.WHITE)) {
    		if(counter == 5) {
    			counter++;
    			break;
    		}
    		counter++;
    	}
    	b.board[player2Column][counter-1] = p2.color;
    	
    	if(b.checkWin(player2Column, counter-1, p2.color)) {
    		winner = "Player 2 Wins";
    		return;
    	}
    }
    
    public boolean checkColor(String c) {
    	return !c.equals("cyan") && !c.equals("gray") && !c.equals("green") && !c.equals("magenta") && !c.equals("orange") && !c.equals("pink") && !c.equals("red") && !c.equals("yellow");
    }
    
    public Color getColor(Scanner scanner, Game drawingArea) {
    	//Creating colors
    	String[] nameColor = new String[8];
        Color[] colors = new Color[8];
        nameColor[0] = "cyan";
        nameColor[1] = "gray";
        nameColor[2] = "green";
        nameColor[3] = "magenta";
        nameColor[4] = "orange";
        nameColor[5] = "pink";
        nameColor[6] = "red";
        nameColor[7] = "yellow";
        
        colors[0] = Color.CYAN;
        colors[1] = Color.GRAY;
        colors[2] = Color.GREEN;
        colors[3] = Color.MAGENTA;
        colors[4] = Color.ORANGE;
        colors[5] = Color.PINK;
        colors[6] = Color.RED;
        colors[7] = Color.YELLOW;
    	
    	
    	
    	
    	String c;
    	do {
    		System.out.println("What color token would you want?("
        			+ "CYAN, "
        			+ "GRAY, "
        			+ "GREEN, "
        			+ "MAGENTA, "
        			+ "ORANGE, "
        			+ "PINK, "
        			+ "RED, "
        			+ "YELLOW)");
    		c = scanner.next().toLowerCase();
    	} while(drawingArea.checkColor(c));
    	
    	for(int i = 0; i < 8; i++) {
    		if(c.equals(nameColor[i])) {
    			return colors[i];
    		}
    	}
    	return Color.RED;
    }

    public boolean fullBoard() {
    	boolean check = true;
    	for(int i = 0; i < 7; i++) {
    		for(int j = 0; j < 6; j++) {
    			if(b.board[i][j].equals(Color.WHITE)) {
    				check = false;
    			}
    		}
    		if(check == false) {
    			break;
    		}
    	}
    	if(check == true) {
    		winner = "It is a tie";
    	}
    	return check;
    }
    private int frameNum;
    
    public void actionPerformed(ActionEvent evt) {
        frameNum++;
        repaint();
    }
    
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawFrame(g, frameNum, getWidth(), getHeight());
    }

}
