/**
 *  Program file defines the game controlling logic and input validation for the
 *  cryptogram solver game. This program is for the View classes to interact
 *  with model as well. 
 * 
 *  @author Daniel Shapiro
 *  @version 4.0
 */

package controller;
import java.util.ArrayList;
import java.util.Map;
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
	 * Performs the player decryption without checking if the replacementLetter
	 * is already in use.
	 * 
	 * <p>Calls {@link model.CryptogramModel#setReplacement(char encryptedChar,
	 * char replacementChar)} method to possibly add or update the user's
	 * decrypted ArrayMap. Method assumes the proper checks have been done:
	 * is single alphabetical letter and replacementLetter is not already in
	 * use.</p>
	 * 
	 * @param letterToReplace A char that is the encrypted letter the user wants
	 * to decrypt.
	 * @param replacementLetter A char that the user thinks is the decrypted
	 * letter.
	 */
	public void makeReplacement(char letterToReplace, char replacementLetter) { 
		
		// Last check to make sure the letters are capitalized for replacement
		char toReplaceCap = 
						String.valueOf(letterToReplace).toUpperCase().charAt(0);
		
		char replacementLetterCap = 
					String.valueOf(replacementLetter).toUpperCase().charAt(0);
		
		// Add to or update the decrypted ArrayMap for the User Guess
		this.cryptoModelObj.setReplacement(toReplaceCap, replacementLetterCap);
	}
	
	/**
	 * Gets the encrypted quote that is in all CAPs.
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
	
	/**
	 * Checks to see if input is currently in use somewhere else in the user's
	 * progress.
	 * 
	 * @param input A character that is checked against the user's progress.
	 * @return A boolean, true if the input character is not in use so the input
	 * is allowed to be used. False if the input is currently in use so the
	 * input is not allowed to be used.
	 */
	private boolean allowedToUse(char input) {
		
		String inputStr = String.valueOf(input); // Convert input to String
		
		// See if the input Str is in the user's progress String
		if (this.getUsersProgress().contains(inputStr)) {
			return false;
		}
		return true;
	}
	
	
	
	// -- Commands -- 
	
	/**
	 * Executes the replace command using the
	 * {@link model.CryptogramModel#setReplacement(char, char)} method.
	 * 
	 * <p>Convert's the parameters from Strings into char's to then be passed to
	 * {@link model.CryptogramModel#setReplacement(char, char)} method.</p>
	 * 
	 * @param letterToReplace String that the user wants to decrypt.
	 * @param replacementLetter String that the user's guess to decrypt.
	 * 
	 * @return A boolean, true that the replacement happened and false that it
	 * did not.
	 */
	public boolean replaceCommand(String letterToReplace, 
													String replacementLetter) {
		
		// Change the Strings into capital char's
		char letterReplaceChar = letterToReplace.toUpperCase().charAt(0);
		char replacementLetterChar = replacementLetter.toUpperCase().charAt(0);
		
		if (!this.allowedToUse(replacementLetterChar)) {
			return false;
		}
		
		// Return bool if makeReplacement was successful or not
		this.cryptoModelObj.setReplacement(letterReplaceChar, 
												replacementLetterChar);
		return true;
	}
	
	/**
	 * Checks if the encrypted letter and user guess are both single characters.
	 * 
	 * <p>Is used to check the replacement command input.</p>
	 * 
	 * @param encrypLetter A String which is the encrypted letter.
	 * @param userGuess A String which is the user's guess at decryption.
	 * @return A boolean. True if both inputs are length 1. False if at least
	 * one input is not length 1.
	 */
	public boolean isSingleChar(String encrypLetter, String userGuess) {
		
		String[] inputArr = new String[2];
		inputArr[0] = encrypLetter; inputArr[1] = userGuess;
		
		// Loop through the String[]
		for (int i = 0; i < inputArr.length; i++) {
		
			if (inputArr[i].length() != 1) {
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
	 * @param encrypChar A character which is the encrypted letter.
	 * @param userGuessChar A character which is the user's guess at decryption.
	 * @return A boolean, true if the characters in input are alphabetical
	 * letters. False if at least one of then is not an alphabetical letter.
	 */
	public boolean isLetter(char encrypChar, char userGuessChar) {
		
		char[] inputArr = new char[2];
		inputArr[0] = encrypChar; inputArr[1] = userGuessChar;
		
		// Loops through input char by char
		for (int i = 0; i < inputArr.length; i++) {
			
			if (!(Character.isAlphabetic(inputArr[i]))) {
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
	 * Retrieves a Map of all the letters in the alphabet as keys and the
	 * value is the frequency of the letter in the encrypted String.
	 * 
	 * <p>Calls the {@link model.CryptogramModel#getEncrypFreq()} method
	 * to retrieve the ArrayMap that contains all the alphabetical letters as
	 * keys and the value is the number of times the encrypted letter
	 * appears.</p>
	 * 
	 * @return An ArrayMap of all the letters in the alphabet as keys and the
	 * value is the frequency of the letter in the encrypted String.
	 */
	public Map<Character, Integer> retrieveEncrypFreq() {
		return this.cryptoModelObj.getEncrypFreq();
	}
	
	/**
	 * Executes the Hint Command.
	 * 
	 * <p>Executes the command by calling the
	 * {@link model.CryptogramModel#getHintPair()} method and then using the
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
		
		// Check to see if the true letter is misused somewhere else
		if (!allowedToUse(pair[1])) {
			return pair[1];
		}
		
		this.makeReplacement(pair[0], pair[1]); // Make the replacement
		return ' '; // means the the replacement was successful
	}

	
	
	// -- Wrapping text -- 
	
	/**
	 * Calls the {@link model.CryptogramModel#lineWrapper(String, int)} method
	 * to have the inputed text is wrapped to the nearest word at a max of
	 * wrapMax characters.
	 * 
	 * @param text A String that will manipulated to make it wrap
	 * @param wrapMax An integer that holds the max length of characters for a
	 * single line.
	 * @return An {@code ArrayList<String>} where each element is a line that
	 * the text is wrapped to the nearest word at a max of wrapMax characters.
	 */
	public ArrayList<String> performLineWrap(String text, int wrapMax) {
		return this.cryptoModelObj.lineWrapper(text, wrapMax);
	}
}