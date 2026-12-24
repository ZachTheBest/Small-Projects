import java.util.*;
import java.io.*;
import java.awt.*;

public class Player {
	public Color color;
	public Player(Color color) {
		this.color = color;
	}
	
	public int chooseColumn(Scanner scanner) {
		int choice = -1;
		do {
			System.out.println("What column from the left do you want to place your token in?");
			try {
				choice = scanner.nextInt()-1;
			} catch(InputMismatchException e) {
        		System.out.println("Please input a number.");
        		scanner.next();
        	}
		} while(choice < 0 || choice > 6);
		
		
		return choice;
	}
}
