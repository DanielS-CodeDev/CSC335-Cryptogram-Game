/**
 * Main project file for the Cryptogram solver game. The game picks a quote from
 * a text file and then encrypts it and the user has to figure out how to
 * decrypted the quote through a set of commands. File handles game loop and
 * user input. 
 * 
 *  @author Daniel Shapiro
 *  @version 2.0
 */

import model.CryptogramModel;
import controller.CryptogramController;
import controller.CryptogramTextView;
import java.util.Scanner;

public class Cryptogram {
	
	/**
	 * Executes the program. 
	 * 
	 * <p>Creates a {@link model.CryptogramModel} instance and a
	 * {@link controller.CryptogramController} instance and then calls the 
	 * {@link #gameLoop(CryptogramController controller)} method.</p>
	 * 
	 * @param args A {@code String[]} takes in input from the command line
	 * arguments.
	 */
	public static void main(String[] args) {

		// Create both Crypto Objects to set up the game
		CryptogramModel cryptoModelObj = new CryptogramModel(0);
		CryptogramController cryptoControlObj = new CryptogramController(
																cryptoModelObj);
		
		// Call the game loop method to start game Loop
		gameLoop(cryptoControlObj);
		System.out.println("\nYou got it!"); // Game finished message
	}
	
	/**
	 * Game loop.
	 * 
	 * <p>Loops until user correctly decrypts the encrypted String. Uses the
	 * {@link controller.CryptogramTextView#userInput(Scanner inputScanner)} method
	 * to process input. User is  prompted to enter specific commands to solve
	 * the encrypted Quote.</p>
	 * 
	 * @param crypControl A {@link controller.CryptogramController} class
	 * instance used to get specific methods from the class.
	 */
	public static void gameLoop(CryptogramController crypControl) {
		
		// Get and then Print out the encrypted quote to start
		String encryptedQuote = crypControl.getEncryptedQuote();
		CryptogramTextView userControlObj = new CryptogramTextView(crypControl, 
																encryptedQuote);
		
		// Print the initial status at the start of the game
		crypControl.printGameView();
		
		// Create Scanner object
		Scanner inputScanner = new Scanner(System.in);
		
		// Loop until the game is over
		while (!crypControl.isGameOver()) {
			
			// Process User Input
			userControlObj.userInput(inputScanner);
			
			// Print game progress
			crypControl.printGameView();
			
		}
		inputScanner.close(); // Close the inputScanner
	}
}