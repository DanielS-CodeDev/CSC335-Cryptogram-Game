/**
 * Main project file for the Cryptogram solver game. Reads command line
 * arguments to determine how the game will be displayed. If the argument is
 * "-text" then the game will be presented in the terminal in text form. If
 * the command was "-window" then the game will be presented with GUI. If not
 * command is presented then by default the GUI will be displayed. The game
 * picks a quote from 'quotes.txt' and encrypted it. The user must guess the
 * decryption utilizing different commands.
 * 
 *  @author Daniel Shapiro
 *  @version 3.0
 */

import model.CryptogramModel;
import java.io.FileNotFoundException;
import controller.CryptogramController;
import controller.CryptogramGUIView;
import javafx.application.Application;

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
			return;
		}
		
		
		// If cmd was "-window" or if no command entered
		Application.launch(CryptogramGUIView.class, args);
		
		
	}
}