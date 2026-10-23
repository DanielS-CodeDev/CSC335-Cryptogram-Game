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

import java.io.FileNotFoundException;

import controller.CryptogramController;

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
		
		CryptogramModel cryptoModelObj = null; // predefine model obj
		
		try {
			// Create both Crypto Objects to set up the game
			cryptoModelObj = new CryptogramModel(0, "quotes.txt");
		}
		
		catch (FileNotFoundException e) {
			System.out.println("File: 'quotes.txt' is not found.");
			System.exit(0);
		}
		
		CryptogramController cryptoControlObj = new CryptogramController(
																cryptoModelObj);
		// Read in cmd line argument "-text"
		if (args[0].equals("-text")) {
			
			// Need to create the text view object here
			CryptogramTextView cryptoTextViewObj = 
									new CryptogramTextView(cryptoControlObj);
			cryptoTextViewObj.gameLoop();
		}
		
		
		// Read in cmd line argument "-window"
		
		
		
		// Default to "-window" in no command entered
		
		
		// Will remove what's below and add in a reader form the command line
		
		// Call the game loop method to start game Loop
		//gameLoop(cryptoControlObj);
		//System.out.println("\nYou got it!"); // Game finished message
	}
}