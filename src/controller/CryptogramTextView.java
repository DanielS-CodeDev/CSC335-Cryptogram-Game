/**
 * Program file processes user input from the terminal. This file handles
 * input validation for the commands. 
 * 
 *  @author Daniel Shapiro
 *  @version 2.0
 */

package controller;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;

public class CryptogramTextView {
	
	/**
	 * Enumerated type to hold types of commands for the game which is used for
	 * switch statements.
	 */
	enum CommandTypes {REPLACE, FREQ, HINT, EXIT, HELP}
	
	/**
	 * Instance of the CryptogramController.
	 */
	private CryptogramController cryptoController;
	
	/**
	 * The encrypted quote the user needs to decrypt which is used to determine
	 * if a user has the option to decrypt the letter they want.
	 */
	private String encryQuote;
	
	/**
	 * Constructor of the UserController class.
	 * 
	 * <p>Defines the fields of the class.</p>
	 * 
	 * @param cryptoController A CryptogramController to help define a field.
	 * @param encryptedQuote A String that holds the encrypted Quote.
	 */
	public CryptogramTextView(CryptogramController cryptoController, 
														String encryptedQuote) {
		this.cryptoController = cryptoController;
		this.encryQuote = encryptedQuote;
	}
	
	/**
	 * Prompts the user to type a command.
	 * 
	 * <p>Prompts the user to type a command which is then processed through
	 * the {@link #processCommands(String typedCommand)} method.
	 * 
	 * @param inputScanner A Scanner object to read input from the terminal.
	 */
	public void userInput(Scanner inputScanner) {
		
		// Prompt user and get input
		System.out.println("Enter a command (type help to see commands): ");
		String userInput = inputScanner.nextLine().toUpperCase();
		
		processCommands(userInput); // Process what the user typed
	}
	
	/**
	 * Processes the user's typed commands.
	 * 
	 * <p>Splits the user's typed commands by white space and put's it into an
	 * ArrayList. It checks all the commands using switch statements. Before the
	 * switch statements it checks if the replace command was written in the
	 * 'X = Y' format. If so then it converts the command into
	 * 'replace X by Y' format. Throughout this method it checks if spelling is
	 * correct and for the replace command if it was proper input using
	 * {@link #processRepCmd(ArrayList<String> userCmdList)} method.</p>
	 * 
	 * @param typedCommand A String of what the user typed into the
	 * terminal.
	 * 
	 * @return A boolean, true that a command was processed successfully, false
	 * it was not.
	 */
	public boolean processCommands(String typedCommand) {
		
		// Split the command by white space
		String[] userCmd = typedCommand.toUpperCase().strip().split(" ");
		ArrayList<String> userCmdList = new ArrayList<>(Arrays.asList(userCmd));

		// If true set alt relpace cmd to normal way cmd
		if ((userCmdList.size() == 3) && userCmdList.get(1).equals("=")) {
			userCmdList = setAltRepCmd(userCmdList);
		}
		
		try {
			switch (CommandTypes.valueOf(userCmdList.get(0))) {
			
				case REPLACE:
					return processRepCmd(userCmdList);
					
				case FREQ:
					this.cryptoController.freqCommand();
					return true;
					
				case HINT:
					this.cryptoController.hintCommand();
					return true;
					
				case EXIT:
					this.cryptoController.exitCommand();
					return true;
					
				case HELP:
					this.cryptoController.helpCommand();
					return true;
					
				default:
					return false; // for the compiler as a fail safe
			}
		}
		
		// If not a command (fails to be a CommandTypes ENUM)
		catch (IllegalArgumentException e) {
			System.out.println("That is not a command.");
			return false;
		}
	}
	
	/**
	 * Used to change the alternate replace method way 'X = Y' into the
	 * 'replace X by Y' format.
	 * 
	 * <p>Clears the userCmdList and recreates it in the 'replace X by Y'
	 * format.</p>
	 * 
	 * @param userCmdList A {@code ArrayList<String>} holds the user's typed in
	 * command separated by whitespace.
	 * 
	 * @return A {@code ArrayList<String>} as the 'replace X by Y' format.
	 */
	private ArrayList<String> setAltRepCmd(ArrayList<String> userCmdList) {
		
		// Get X and Y from the proper index (X = Y)
		String replaceLetter = userCmdList.get(0);
		String guessedLetter = userCmdList.get(2);
		
		// Clear and put command into original replace format
		userCmdList.clear();
		userCmdList.add("REPLACE"); userCmdList.add(replaceLetter);
		userCmdList.add("BY"); userCmdList.add(guessedLetter);
		
		return userCmdList;
	}
	
	/**
	 * Checks if user in was in proper replace command format, if so then the
	 * replace command is executed.
	 * 
	 * <p>First checks if the 3rd chunk is BY and that there are 4 chunks to the
	 * command. Then the input of the letters is checked using the 
	 * {@link #checkReplaceInput(String[] input)} method and also if what the
	 * user wants to replace is an option to decrypt. If so then the
	 * replace command is executed. Method assumes that all Strings in
	 * the {@code ArrayList<String>} is all CAPs.</p>
	 * 
	 * @param userCmdList A {@code ArrayList<String>} which is the command the
	 * user typed in separated by white space.
	 * 
	 * @return A boolean, true that a command was processed successfully, false
	 * it was not.
	 */
	private boolean processRepCmd(ArrayList<String> userCmdList) {
		
		// Check if 3rd word is "BY" and length of command is 4 chunks
		if ((userCmdList.size() == 4) && userCmdList.get(2).equals("BY")) {
			
			String[] userLetters = {userCmdList.get(1), userCmdList.get(3)};
			
			// If user input is not correct return
			if (!checkReplaceInput(userLetters)) {
				return false;
			}
			
			// Check if the letter the user wants to replace is even an option
			if (!this.encryQuote.contains(userCmdList.get(1))) {
				System.out.println("'" + userCmdList.get(1)
											+ "' is not an option to decrypt.");
				return false;
			}

			// Make the replacement
			this.cryptoController.replaceCommand(userCmdList.get(1), 
													userCmdList.get(3));
			return true;
		}
		
		else {
			System.out.println("That is not a command.");
			return false;
		}
	}

	/**
	 * Checks to see if the input for the replace command is just a single
	 * alphabetical letter.
	 * 
	 * <p>Method assumes that the {@code String[]} has at least one element in
	 * it. Methods calls {@link CryptogramController#isSingleChar()} and
	 * {@link CryptogramController#isLetter()} to check the input. Method does
	 * print the corresponding error messages.</p>
	 * 
	 * @param input A {@codeString[]} that holds both replace command inputs.
	 * @return A boolean. True if input is valid. False if input is not valid.
	 */	
	private boolean checkReplaceInput(String[] input) {
		
		// Check to see if each String input is a single character
		if (!cryptoController.isSingleChar(input)) {
			System.out.println("Only ENTER one letter.");
			return false; // means the input is invalid
		}
		
		// Convert String array to character array since isLetter takes char[]
		String joinedStrArr = String.join("", input);
		char[] inputCharArr = joinedStrArr.toCharArray();
		
		if (!cryptoController.isLetter(inputCharArr)) {
			System.out.println("Must ENTER a alphabetical letter.");
			return false; // means the input is invalid
		}
		
		return true; // Means input is valid
	}
	
	
}