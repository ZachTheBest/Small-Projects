import java.util.*;
import java.io.*;
import java.awt.*;

public class Board{
	private int boardX;
	private int boardY;
	private int lengthLine;
	private int widthLine;
	public Color board[][];
	
	public Board() {
		lengthLine = 200;
		widthLine = 40;
		board = new Color[7][6];
		boardX = 25;
		boardY = 25;
		
		for(int i = 0; i < 7; i++) {
			for(int j = 0; j < 6; j++) {
				board[i][j] = Color.WHITE;
			}
		}
	}
	
	public void placeToken(int x, int y, Color color, Graphics g) {
		board[x][y] = color;
		Token a = new Token((x+1)*80, (y+1)*80, color);
		a.draw(g);
	}
	
	public boolean horizontalWin(int x, Color color) {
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
	
	public boolean verticalWin(int y, Color color) {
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
	
	public boolean diagonalTlBrWin(int x, int y, Color color) {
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
	
	public boolean diagonalBlTrWin(int x, int y, Color color) {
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
	
	
	
	public boolean checkWin(int x, int y, Color color) {
		//Horizontal
		if(horizontalWin(x, color)) {
			return true;
		}
		
		//Vertical
		if(verticalWin(y, color)) {
			return true;
		}
		
		//Diagonal from top left to bottom right
		if(diagonalTlBrWin(x, y, color)) {
			return true;
		}
		
		//Diagonal from bottom left to top right
		if(diagonalBlTrWin(x, y, color)) {
			return true;
		}
		
		return false;
	}
}