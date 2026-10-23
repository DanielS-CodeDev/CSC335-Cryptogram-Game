/**
 *  Program file defines the game controlling logic of the cryptogram solver 
 *  game as well as the activation methods for the user commands. 
 * 
 *  @author Daniel Shapiro
 *  @version 3.0
 */

package controller;
import model.CryptogramModel;

public class CryptogramController {
	
	/**
	 * Instance of the CryptogramModel Class.
	 */
	private CryptogramModel cryptoModelObj;
	
	/**
	 * Constructor of the CryptogramController class.
	 * 
	 * @param model A CryptogramModel class instance used to set the
	 * cryptoModelObj field.
	 */
	public CryptogramController(CryptogramModel model) {
		this.cryptoModelObj = model; // create the CryptogramModel Object
	} 
	
	/**
	 * Determines if the Cryptogram Game is over or not.
	 * 
	 * <p>Uses the {@link model.CryptogramModel#getAnswer()} method and the
	 * {@link model.CryptogramModel#getDecryptedString()} method to
	 * determine if the game is over or not by equaling them together.</p>
	 * 
	 * @return A boolean, true if the game is over. False it is not.
	 */
	public boolean isGameOver() {
		String quote = this.cryptoModelObj.getAnswer();
		String userInputStr = this.cryptoModelObj.getDecryptedString();
		return quote.equals(userInputStr);
	}
	
	/**
	 * Performs the player decryption.
	 * 
	 * Calls the {@link model.CryptogramModel#setReplacement(char encryptedChar,
	 * char replacementChar)} method to possibly add or update the user's
	 * decrypted ArrayMap.</p>
	 * 
	 * @param letterToReplace A char that is the encrypted letter the user wants
	 * to decrypt.
	 * @param replacementLetter A char that the user thinks is the decrypted
	 * letter.
	 * 
	 * @return A boolean, true that the replacement occurred, false that it did
	 * not.
	 */
	public boolean makeReplacement(char letterToReplace, 
													char replacementLetter) { 
		
		// Add to or update the decrypted ArrayMap for the User Guess
		return this.cryptoModelObj.setReplacement(letterToReplace, 
															replacementLetter);
	}
	
	/**
	 * Gets the encrypted quote.
	 * 
	 * <p>Calls the {@link model.CryptogramModel#getEncryptedString()} method
	 * to retrieve the String.</p>
	 * 
	 * @return A String, the encrypted quote.
	 */
	public String getEncryptedQuote() { 
		return this.cryptoModelObj.getEncryptedString();
	}
	
	/**
	 * Get's the user's current progress decrypted String. 
	 * 
	 * <p>If the String encryption is not fully solved then the missing spots
	 * will have a '_'. Calls the
	 * {@link model.CryptogramModel#getDecryptedString()} method to retrieve
	 * the String.</p>
	 * 
	 * @return A String, the decrypted user progress String.
	 */
	public String getUsersProgress() { 
		return this.cryptoModelObj.getDecryptedString();
	}
	
	
	// -- Commands -- 
	
	
	/**
	 * Executes the replace command using 
	 * {@link #makeReplacement(char letterToReplace, char replacementLetter)}
	 * method.
	 * 
	 * <p>Convert's the parameters from Strings into char's to then be passed to
	 * {@link #makeReplacement(char letterToReplace, char replacementLetter)}
	 * method.</p>
	 * 
	 * @param letterToReplace String that the user wants to decrypt.
	 * @param replacementLetter String that the user's guess to decrypt.
	 * 
	 * @return A boolean, true that the replacement happened and false that it
	 * did not.
	 */
	public boolean replaceCommand(String letterToReplace, 
													String replacementLetter) {
		
		// Change the Strings into char's
		char letterReplaceChar = letterToReplace.charAt(0);
		char replacementLetterChar = replacementLetter.charAt(0);
		
		// Return bool if makeReplacement was successful or not
		return this.makeReplacement(letterReplaceChar, replacementLetterChar);
	}
	
	/**
	 * Checks if input {@code String[]} contains Strings that are length 1.
	 * 
	 * <p>Is used to check the replacement command input.</p>
	 * 
	 * @param input A {@code String[]} that holds Strings that will be checked.
	 * @return A boolean. True if every String in {@code String[]} is length 1.
	 * False if at least one String is not length 1.
	 */
	public boolean isSingleChar(String[] input) {
		
		// Loop through the String[]
		for (int i = 0; i < input.length; i++) {
		
			if (input[i].length() != 1) {
				return false; // At least one input is not length 1
			}
		}
		return true; // Each input is length 1
	}
	
	/**
	 * Checks if the input is an alphabetical letter.
	 * 
	 * <p>Is used to check the replacement command input.</p>
	 * 
	 * @param input A {@code char[]} that holds characters used as input.
	 * @return A boolean, true if the characters in input are alphabetical
	 * letters. False if at least one of then is not an alphabetical letter.
	 */
	public boolean isLetter(char[] input) {
		
		// Loops through input char by char
		for (int i = 0; i < input.length; i++) {
			
			if (!(Character.isAlphabetic(input[i]))) {
				return false; // Character is not a letter
			}
		}
		return true; // both characters in 'input' are letters
	}
	
	/**
	 * Checks if the user input of the encrypted letter they want to replace is
	 * an option to replace or not.
	 * 
	 * <p>Is used to check the replacement command input. Method will work best
	 * when the input is an upper case single letter so for the method to work
	 * correctly it assumes that the parameter is a single letter that is
	 * capitalized.</p>
	 * 
	 * @param inputLetter A String that is the encrypted letter a user wants to
	 * replace.
	 * @return A boolean, true that the inputLetter is in the encrypted quote
	 * and false if it is not.
	 */
	public boolean isReplacementOption(String encrypInput) {
		return getEncryptedQuote().contains(encrypInput);
	}
	
	/**
	 * Executes the frequency command which prints out the letter and the number
	 * (frequency) of letters in the encrypted quote.
	 * 
	 * <p>Calls the {@link model.CryptogramModel#getEncryptedFreqStr()} method
	 * to retrieve the String that is then printed. There are 7 pairs on
	 * each line</p>
	 */
	public void freqCommand() {
		System.out.println(this.cryptoModelObj.getEncryptedFreqStr());
	}
	
	/**
	 * Executes the Hint Command.
	 * 
	 * <p>Executes the command by calling the
	 * {@link  model.CryptogramModel#getHintPair()} method and then using the
	 * {@link #makeReplacement(char letterToReplace, char replacementLetter)}
	 * method.
	 * 
	 * @return A character, ' ' when the replacement was successful and a non
	 * ' ' character when replacement was not successful. The non space
	 * character is returned for when the character is misused as input.
	 */
	public char hintCommand() {
		
		// Get the pair: [encrypted, true] characters
		Character[] pair = this.cryptoModelObj.getHintPair();
		boolean isReplace = this.makeReplacement(pair[0], pair[1]);
		
		if (isReplace) {
			return ' '; // means the the replacement was successful
		}
		return pair[1]; // means that pair[1] the replacementChar is used wrong
	}
	
	/**
	 * Executes the Exit Command.
	 * 
	 * <p>Calls System.exit() to kill the program early. The exit status is 0,
	 * this excludes potential problems with user input.</p>
	 */
	public void exitCommand() {
		System.out.println("Game Ended Early.");
		System.exit(0); // Status 0, no error excluding input
	}
	
	/**
	 * Executes the Help Command.
	 * 
	 * <p>Creates a String that states all of the commands and what they do
	 * and then it is printed out to the terminal</p>
	 */
	public void helpCommand1() {
		
		String helpStr = """
				List of commands:
				  - REPLACE:
				      - replace X by Y, replace letter X by letter Y
				      - X = Y, alternate way of doing the same command
				  - FREQ:
				      - freq
				      - Displays the letter frequencies in the encrypted
				        quote
				  - HINT:
				      - hint
				      - Display's one correct mapping that has not yet
				        been guessed
				  - EXIT:
				      - exit
				      - Ends the game early
				""";
		System.out.println(helpStr);
	}
	
	
	// -- Wrapping text Print -- 
	
	/**
	 * Prints the game progress to the terminal.
	 * 
	 * <p>Uses the {@link model.CryptogramModel#gameViewStr()} to make sure the
	 * text is wrapped at 80 characters.</p>
	 * 
	 */
	public void printGameView() {
		System.out.println("\n\n" + this.cryptoModelObj.gameViewStr());
	}
}