/**
 * Main project file for the Cryptogram solver game. Reads command line
 * arguments to determine how the game will be displayed. If the argument is
 * "-text" then the game will be presented in the terminal in text form. If
 * the command was "-window" then the game will be presented with GUI. If no
 * command is presented then by default the GUI will be displayed. The game
 * picks a quote from 'quotes.txt' and encrypted it. The user must decrypted the
 * quote. They can use hints to help them solve the puzzle.
 * 
 *  @author Daniel Shapiro
 *  @version 3.0
 */

import model.CryptogramModel;
import java.io.FileNotFoundException;
import controller.CryptogramController;
import javafx.application.Application;

public class Cryptogram {
	
	/**
	 * Executes the program. 
	 * 
	 * <p>Creates a {@link model.CryptogramModel} instance and a
	 * {@link controller.CryptogramController} instance and then calls the 
	 * {@link controller.CryptogramController#gameLoop()} method.</p>
	 * 
	 * @param args A {@code String[]} takes in input from the command line
	 * arguments.
	 */
	public static void main(String[] args) {
		
		// Read in cmd line argument "-text"
		if ( (args.length > 0) && (args[0].equals("-text")) ) {
		
			CryptogramModel cryptoModelObj = null; // predefine model obj
			
			try {
				cryptoModelObj = new CryptogramModel(0, "quotes.txt");
			}
			
			catch (FileNotFoundException e) {
				System.out.println("File: 'quotes.txt' is not found.");
				return;
			}
			
			CryptogramController cryptoControlObj = new 
										CryptogramController(cryptoModelObj);
			
			// Create the text view 
			CryptogramTextView crypTxtViewObj = 
									new CryptogramTextView(cryptoControlObj);
			
			crypTxtViewObj.gameLoop();
		}
		
		else {
			// If cmd was "-window" or if no command entered launch the GUI
			Application.launch(CryptogramGUIView.class, args);
		}
	}
}