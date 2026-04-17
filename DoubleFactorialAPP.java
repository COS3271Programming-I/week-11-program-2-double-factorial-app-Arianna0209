package week11;

import java.util.InputMismatchException;
import java.util.Scanner;

public class DoubleFactorialAPP {
	
	// This program calculates the double factorials of numbers the user enters.
	
	static Scanner userinput = new Scanner(System.in);

	// Method for trapping InputMismatchException error on integers:
	static int intTry(String message) {
		int response;
		while (true) {
			try {
				System.out.print(message);
				response = userinput.nextInt();
				userinput.nextLine();
				return response;
			} 
			catch (InputMismatchException e) {
				System.out.println("Please enter a valid integer number (no decimal point).");
				userinput.nextLine();
				continue;
			}
		}
	}
	
	// Method for ensuring that an entered integer is between a certain range:
	static int intTryRange(String message, int start, int end) {
		int validNumber;
		while (true) {
			validNumber = intTry(message);
			if (validNumber >= start && validNumber <= end) {
				return validNumber;
			}
			else {
				System.out.format("Please enter a number between %d and %d.\n", start, end);
				continue;
			}
		}
	}
	
	// Method for ensuring that a user can only answer "yes" or "no" to a yes or no question:
	static String yesOrNo(String message) {
		String response;
		while (true) {
			System.out.print(message);
			response = userinput.nextLine();
			response = response.toLowerCase();
			if (response.equals("yes") || response.equals("no")) {
				return response;
			}
			else {
				System.out.println("Please enter \"yes\" or \"no\".");
				continue;
			}
			
		}
	}
	
	// Method to calculate double factorials:
	static int doubleFactorialCalculator (int number) {
		// If the number is equal to 1 or 2 it should be returned, since subtracting 2 later will equal 0 or -1
		if (number == 1) {
			return 1;
		}
		else if (number == 2) {
			return 2;
		}
		
		// 2 is subtracted instead of 1 to allow the skipped numbers in double factorials.
		// The original number keeps getting 2 subtracted from it until a 1 or 2 are reached,
		// and all of these numbers along the way are multiplied by each other.
		return doubleFactorialCalculator(number-2) * number;
	}
	
	
	public static void main (String[] args) {
		// Tell the user what the program does:
		System.out.println("This program will calculate the double factorial of any positive integer you enter"
				+ "\nthat is less than 20.");
		
		// Make a loop so that the user can do as many numbers as they'd like:
		String anotherNum = "yes";
		while (anotherNum.equals("yes")) {
			
			// Ask the user to enter an integer:
			int chosenNum = intTryRange("\nEnter a number to calculate the double factorial of: ", 1, 19);
			
			// Calculate the double factorial:
			int factorialOfNum = doubleFactorialCalculator(chosenNum);
			
			// Print the answer:
			System.out.println("\nThe double factorial of " + chosenNum + " is " + factorialOfNum + ".");
			
			// Ask the user if they'd like to do another number:
			anotherNum = yesOrNo("\nWould you like to calculate another double factorial? Enter \"yes\" or \"no\": ");
		}
		
		// When the user breaks the loop, the program will end:
		System.out.println("\nProgram ended.");
	}
	
	
}
