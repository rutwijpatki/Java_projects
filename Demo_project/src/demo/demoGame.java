package demo;

import java.util.Random;
import java.util.Scanner;

public class demoGame {
	public static void main(String[] args) {
		Random random = new Random();
		int randomNumber = random.nextInt(50);
		try (Scanner scanner = new Scanner(System.in)) {
			while(true) {
				 System.out.println("Enter your guess number");
				 if(!scanner.hasNextInt()) {
					 System.out.println("Please enter valid number");
					 scanner.next();
					 continue;
				 }
				 int userGuess = scanner.nextInt();
				 if(userGuess > randomNumber) {
					 System.out.println("Lower the number");
				 }
				 else if(userGuess < randomNumber) {
					 System.out.println("Higher the number");
				 }
				 
				 else {
					 System.out.println("Number matched");
				 }
			 }
		}
	}

}
