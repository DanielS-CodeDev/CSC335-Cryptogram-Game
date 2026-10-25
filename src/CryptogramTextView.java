/**
 * Program file for displaying the game and using user interaction through
 * the terminal. File uses {@link CryptogramController} to help validate and run
 * commands and logic for the Cryptogram game. The game runs with a set of
 * commands to play the game Replace, Freq, Hint, Exit and Help.
 * 
 *  @author Daniel Shapiro
 *  @version 3.0
 */

import java.util.Scanner;
import controller.CryptogramController;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

public class CryptogramTextView {
	
	/**
	 * Enumerated type to hold types of commands for the game which is used for
	 * switch statements.
	 */
	enum CommandTypes {REPLACE, FREQ, HINT, EXIT, HELP}
	
	/**
	 * Instance of the CryptogramController.
	 */
	private CryptogramController cryptoControl;
	
	/**
	 * Constructor of the UserController class.
	 * 
	 * <p>Defines the fields of the class.</p>
	 * 
	 * @param cryptoController A CryptogramController to help define a field.
	 */
	public CryptogramTextView(CryptogramController cryptoController) {
		this.cryptoControl = cryptoController;
		
	}
	
	/**
	 * Game loop for the text version of the game.
	 * 
	 * <p>Loops until user correctly decrypts the encrypted String. Uses the
	 * {@link #userInput(Scanner inputScanner)} method to process input. User is
	 * prompted to enter specific commands to solve the encrypted quote.</p>
	 * 
	 */
	public void gameLoop() {
		
		// Print the initial status at the start of the game
		System.out.println("\n\n" + this.gameViewStr()); 
		
		// Create Scanner object
		Scanner inputScanner = new Scanner(System.in);
		
		// Loop until the game is over
		while (!this.cryptoControl.isGameOver()) {
			
			this.userInput(inputScanner); // Process User Input
			System.out.println("\n\n" + this.gameViewStr());
		}
		
		inputScanner.close(); // Close the inputScanner
		System.out.println("\nYou got it!"); // Game finished message
	}
	
	
	
	// -- Input and User Display -- 
	
	/**
	 * Prompts the user to type a command.
	 * 
	 * <p>Prompts the user to type a command which is then processed through
	 * the {@link #processCommands(String typedCommand)} method.
	 * 
	 * @param inputScanner A Scanner object to read input from the terminal.
	 */
	private void userInput(Scanner inputScanner) {
		
		// Prompt user and get input
		System.out.println("Enter a command (type help to see commands): ");
		String userInput = inputScanner.nextLine().toUpperCase();
		
		processCommands(userInput); // Process what the user typed
	}
	
	/**
	 * Creates a String containing the encrypted and decrypted quote that has a
	 * 80 character limit per line (text wrapping).
	 * 
	 * <p>Uses the
	 * {@link controller.CryptogramController#lineWrapper(String, int)} method
	 * on both the encrypted quote and decrypted user progress Strings to make
	 * an {@code ArrayList<String>} that each element is a line with 80
	 * characters max. Then the method loops and makes a String with the user
	 * progress on top and the encrypted quote on the bottom. Since the user
	 * progress default value is a '_' the {@link #hideDefaultValues(String)}
	 * method is called to make the user progress String more presentable.</p>
	 * 
	 * @return A String that includes the encrypted quote on top of the
	 * decrypted user progress String that includes text wrapping at the
	 * 80 character limit.
	 */
	public String gameViewStr() {
		
		String gameStr = ""; // String to present progress and encryption
		
		// Get the userStr and the encryQuote
		String userProgStr = this.cryptoControl.getUsersProgress();
		String encrypQuote = this.cryptoControl.getEncryptedQuote();
	
		// List to hold the <= 80 char lines for encryp and decryp
		ArrayList<String> encrypArrList = 
							this.cryptoControl.performLineWrap(encrypQuote, 80);
		ArrayList<String> userProgArrList = 
							this.cryptoControl.performLineWrap(userProgStr, 80);
		
		for (int i = 0; i < encrypArrList.size(); i++) {
			
			String progLine = userProgArrList.get(i);
			String encrypLine = encrypArrList.get(i);
			
			// Add the lines together in a String
			gameStr += this.hideDefaultValues(progLine) + "\n";
			gameStr += encrypLine + "\n\n";
		}
		return gameStr;
	}
	
	/**
	 * Creates a presentable decrypted String that replaces the default '_' with
	 * ' ', helper method.
	 * 
	 * <p>Only loops over the String is a '_' is present. If a '_' is not
	 * present then the String is not changed.</p>
	 * 
	 * @param text A String most likely the decrypted String with '_' in it.
	 * @return A String, without the default '_' replaces with ' '.
	 */
	private String hideDefaultValues(String text) {
		
		// If '_' is in String replace it, if not do nothing
		if (text.contains("_")) {
		
			String hiddenDefStr = ""; // String without default val '_'
			
			for (int i = 0; i < text.length(); i++) {
				char currChar = text.charAt(i); // Get the character
				
				// If '_' make the string have a ' '
				if (currChar == '_') {
					hiddenDefStr += " ";
				}
				
				else {
					hiddenDefStr += currChar;
				}
			}
			return hiddenDefStr; // Return the String changed
		}
		
		return text; // Return the String unchanged
	}
	
	
	
	// -- Commands --
	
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
	 * @return A boolean flag to signal if the command was processed correctly
	 * or not. True that the command was processed successfully else false.
	 */
	public boolean processCommands(String typedCommand) {
		
		// Strip the command and split the command by a space
		String[] userCmd = typedCommand.toUpperCase().strip().split(" ");
		ArrayList<String> userCmdList = new ArrayList<>(Arrays.asList(userCmd));

		// If true set alt replace way ('X = Y') to ('replace X by Y') way
		if ((userCmdList.size() == 3) && userCmdList.get(1).equals("=")) {
			userCmdList = setAltRepCmd(userCmdList);
		}
		
		try {
			switch (CommandTypes.valueOf(userCmdList.get(0))) {
			
				case REPLACE:
					return processRepCmd(userCmdList);
					
				case FREQ:
					this.processFreqCommand();
					return true;
					
				case HINT:
					return this.processHintCmd();
					
				case EXIT:
					this.exitCommand();
					return true;
					
				case HELP:
					this.helpCommand();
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
	 * Calls the hint commands 
	 * {@link  controller.CryptogramController#hintCommand()} and displays a
	 * message if the hint could not go through.
	 * 
	 * <p>{@link  controller.CryptogramController#hintCommand()} returns a char
	 * and if the char is not a ' ' that means that the char was incorrectly
	 * used somewhere else in the code. So a message needs to be printed. If ' '
	 * was returned then the hint went through and updated a value or filled in
	 * a space</p>
	 * 
	 * @return A boolean, true if the hint command replaced or filled in a
	 * character. False when it wants to fill in a character with another that
	 * is already in use improperly. 
	 */
	private boolean processHintCmd() {
		
		// ' ' means replace was success, other char is that it is incorrect use
		char inUseChar = this.cryptoControl.hintCommand();
		
		if (inUseChar != ' ') {
			System.out.println("'" + inUseChar + "' is incorrectly used."); 
			return false;
		}
		
		return true;
	}
	
	/**
	 * Executes the Help Command.
	 * 
	 * <p>Creates a String that states all of the commands and what they do
	 * and then it is printed out to the terminal</p>
	 */
	private void helpCommand() {
		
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
	
	/**
	 * Executes the Exit Command.
	 * 
	 * <p>Calls System.exit() to kill the program early. The exit status is 0,
	 * this excludes potential problems with user input.</p>
	 */
	private void exitCommand() {
		System.out.println("Game Ended Early.");
		System.exit(0); // Status 0, no error excluding input
	}
	
	/**
	 * Prints out the frequency of letters from the encrypted quote String.
	 * 
	 * <p>Calls the 
	 * {@link controller.CryptogramController#retrieveEncrypFreq()} method to
	 * retrieve the Mapping of Characters to Integers. Next the method calls
	 * the {@link #getEncryptedFreqStr(Map<Character, Integer>)} to format the
	 * String with 7 pairs on each line which then this method can print it.</p>
	 */
	private void processFreqCommand() {
		// Get the Freq map
		Map<Character, Integer> freqMap = 
						this.cryptoControl.retrieveEncrypFreq();
		
		// Get the encrypted frequency String
		String freqStr =  this.getEncryptedFreqStr(freqMap);
		
		System.out.println(freqStr);// Print out the String
	}
	
	/**
	 * Creates the letter frequency of the encrypted quote String.
	 * 
	 * <p>Loops through the keySet of the frequency ArrayMap and makes the key
	 * value pairs follow this format: Letter:number. There are 7 pairs on each
	 * line. There is a pairCount that increments by one to count the pairs on
	 * each line.</p>
	 * 
	 * @param freqMap is a Map with Character keys of each letter of the
	 * alphabet and the Integer value, the number of times the letter occurs
	 * in the encrypted String.
	 * @return A String that pairs the key value pairs from the freqMap in the
	 * format Letter:number. There are 7 pairs on each line.
	 */
	private String getEncryptedFreqStr(Map<Character, Integer> freqMap) {
		String freqStr = "";
		int pairCount = 0;
	
		// Loop over the keySet of the freqHMap
		for (Character letter : freqMap.keySet()) {
			
			Integer currVal = freqMap.get(letter); // Get the value
			freqStr += letter + ":" + currVal; // Add key, value pair to str
			
			// If pairCount < 6 add a space
			if (pairCount < 6) {
				
				freqStr += " ";
				pairCount += 1;
			}
			
			// else set new line (on 7th pair)
			else {
				freqStr += "\n";
				pairCount = 0;
			}
		}
		return freqStr;
	}
	
	
	
	// -- Replace command -- 
	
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
			
			// Get the encrypted letter and the user's replacement
			String[] userLetters = {userCmdList.get(1), userCmdList.get(3)};
			
			// Validate the input, single alphabetical letters
			if (!checkReplaceInput(userLetters)) {
				return false;
			}
			
			// Get the user's encrypted letter they want to change out
			String encrypLetter = userCmdList.get(1);
			
			// Check if the letter the user wants to replace is even an option
			if (!this.cryptoControl.isReplacementOption(encrypLetter)) {
				System.out.println("'" + encrypLetter
											+ "' is not an option to decrypt.");
				return false;
			}
			
			// Get the user's guess at the decryption
			String guessLetter = userCmdList.get(3);

			// Make the replacement
			boolean didReplace = this.cryptoControl.replaceCommand(
											encrypLetter, guessLetter);
			
			if (!didReplace) {
				System.out.println("'" + guessLetter + "' is already in use.");
				return false;
			}
			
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
	 * it. Methods calls
	 * {@link CryptogramController#isSingleChar(String, String)} and
	 * {@link CryptogramController#isLetter(char, char)} to check the input.
	 * Method does print the corresponding error messages.</p>
	 * 
	 * @param input A {@codeString[]} that holds both replace command inputs.
	 * @return A boolean. True if input is valid. False if input is not valid.
	 */	
	private boolean checkReplaceInput(String[] input) {
		
		// Check to see if each String input is a single character
		if (!cryptoControl.isSingleChar(input[0], input[1])) {
			System.out.println("Only ENTER one letter.");
			return false; // means the input is invalid
		}
		
		// Convert String array to character array since isLetter takes char[]
		String joinedStrArr = String.join("", input);
		char[] inputCharArr = joinedStrArr.toCharArray();
		
		if (!cryptoControl.isLetter(inputCharArr[0], inputCharArr[1])) {
			System.out.println("Must ENTER a alphabetical letter.");
			return false; // means the input is invalid
		}
		
		return true; // Means input is valid
	}
}