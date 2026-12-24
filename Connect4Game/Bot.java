import java.util.*;
import java.io.*;
import java.awt.*;

public class Bot {
	public static Color color = Color.BLACK;
	public static int chooseColumn() {
		int column = (int)(Math.random()*7);
		return column;
	}
	
	public static int smartAI(Board b, Player p) {
		Color[][] bBoard = new Color[7][6];
		
		for(int i = 0; i < 7; i++) {
			for(int j = 0; j < 6; j++) {
				bBoard[i][j] = b.board[i][j]; //Might cause trouble
			}
		}
		
		//Check for bot win
		for(int i = 0; i < 7; i++) {
			//Change color of token
	    	int counter = 0;
	    	while(bBoard[i][counter].equals(Color.WHITE)) {
	    		if(counter == 5) {
	    			counter++;
	    			break;
	    		}
	    		counter++;
	    	}
	    	if(counter == 0) {
	    		continue;
	    	}
	    	bBoard[i][counter-1] = color;
	    	
	    	if(checkWin(i, counter-1, color, bBoard)) {
	    		return i;
	    	}
	    	bBoard[i][counter-1] = Color.WHITE;
		}
		
		//Check for p win
		
		for(int i = 0; i < 7; i++) {
			//Change color of token
	    	int counter = 0;
	    	while(bBoard[i][counter].equals(Color.WHITE)) {
	    		if(counter == 5) {
	    			counter++;
	    			break;
	    		}
	    		counter++;
	    	}
	    	if(counter == 0) {
	    		continue;
	    	}
	    	bBoard[i][counter-1] = p.color;
	    	
	    	if(checkWin(i, counter-1, p.color, bBoard)) {
	    		return i;
	    	}
	    	bBoard[i][counter-1] = Color.WHITE;
		}
		
		//Choose random Column
		return chooseColumn();
	}
	
	
	//Pretty inefficient - repeated in Board
	public static boolean horizontalWin(int x, Color color, Color[][] board) {
		int counter = 0;
		for(int i = 0; i < 6; i++) {
			if(board[x][i].equals(color)) {
				counter++;
			}else {
				counter = 0;
			}
			if(counter == 4) {
				return true;
			}
		}
		return false;
	}
	
	public static boolean verticalWin(int y, Color color, Color[][] board) {
		int counter = 0;
		for(int i = 0; i < 7; i++) {
			if(board[i][y].equals(color)) {
				counter++;
			}else {
				counter = 0;
			}
			if(counter == 4) {
				return true;
			}
		}
		return false;
	}
	
	public static boolean diagonalTlBrWin(int x, int y, Color color, Color[][] board) {
		int pX = x;
		int pY = y;
		int counter = 0;
		
		//Find the position that is the farthest top left while being in the diagonal with x
		while(pX > 0 && pY > 0) {
			pX--;
			pY--;
		}
		
		
		while(pX < 7 && pY < 6) {
			if(board[pX][pY].equals(color)) {
				counter++;
			}else {
				counter = 0;
			}
			if(counter == 4) {
				return true;
			}
			pX++;
			pY++;
		}
		return false;
	}
	
	public static boolean diagonalBlTrWin(int x, int y, Color color, Color[][] board) {
		int pX = x;
		int pY = y;
		int counter = 0;
		
		//Find the position that is the farthest top left while being in the diagonal with x
		while(pX < 6 && pY > 0) {
			pX++;
			pY--;
		}
		
		
		while(pX >= 0 && pY < 6) {
			if(board[pX][pY].equals(color)) {
				counter++;
			}else {
				counter = 0;
			}
			if(counter == 4) {
				return true;
			}
			pX--;
			pY++;
		}
		return false;
	}
	
	
	
	public static boolean checkWin(int x, int y, Color color, Color[][] board) {
		//Horizontal
		if(horizontalWin(x, color, board)) {
			return true;
		}
		
		//Vertical
		if(verticalWin(y, color, board)) {
			return true;
		}
		
		//Diagonal from top left to bottom right
		if(diagonalTlBrWin(x, y, color, board)) {
			return true;
		}
		
		//Diagonal from bottom left to top right
		if(diagonalBlTrWin(x, y, color, board)) {
			return true;
		}
		
		return false;
	}
}
