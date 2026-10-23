/**
 * Defines the logic of the Cryptogram game and the command logic. Creation of
 * the encrypted quote, storage of user progress in a ArrayMap and a encryption
 * key ArrayMap.
 * 
 * @author Daniel Shapiro
 * @version 3.0
 */

package model;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class CryptogramModel {

	/**
	 * ArrayMap; Key: true alpha letter, Value: encrypted value.
	 */
	private ArrayMap<Character, Character> encryptedArrMap;
	
	/**
	 * ArrayMap; Key: encrypted letter, Value: what the user thinks.
	 */
	private ArrayMap<Character, Character> decryptionArrMap;
	
	/**
	 * Game's encrypted quote the user needs to decrypt that is in all CAPs.
	 */
	private String encryptedStr;
	
	/**
	 * The game's quote that is not encrypted. That is all upper case.
	 */
	private String quote;
	
	/**
	 * ArrayMap; Key: Unique letter in the alphabet, Value: How many times that
	 * letter shows up in the encrypted quote.
	 */
	private ArrayMap<Character, Integer> freqArrMap;
	
    
	/**
	 * Constructor of the CryptogramModel class.
	 * 
	 * <p>Defines the fields of the class by calling helper methods within the
	 * class.</p>
	 * 
	 * @param randomSeed A integer that is the seed for the random object. It
	 * helps to make testing consistent and if the seed is 0 then the seed is
	 * not set.
	 */
	public CryptogramModel(int randomSeed) { 
		
		// Set up random and get the quoteList
		Random rand = new Random();
		
		// Can set see or not, 0 means no seed
		if (randomSeed != 0) {
			rand.setSeed(randomSeed);
		}
		
		ArrayList<String> quoteList = getListOfQuotes();
		
		// Chooses a single quote from 0 the length of the list
		String pickedQuote = quoteList.get(rand.nextInt(quoteList.size()));
		this.quote = pickedQuote.toUpperCase(); // Make the quote in all CAPs
		this.encryptedArrMap = createEncryHMap(rand); // create encryp. HMap
		
		// create the encryp. String
		this.encryptedStr = createGameStr(this.encryptedArrMap, this.quote);
		this.decryptionArrMap = createDecryHMap(); //create default decryp. HMap
		this.freqArrMap = getEncrypFreq();
	}
	/**
	 * Creates a {@code ArrayList<String>} to hold all the quotes from the text
	 * file.
	 * 
	 * <p>Loops through the file line by line and adds the quote to the
	 * {@code ArrayList<String>} when the line is not blank.</p>
	 * 
	 * @return A {@code ArrayList<String>} that holds all of the quote from the
	 * text file, line by line.
	 * 
	 * @throws A FileNotFoundException when the text file 'quotes.txt' is not
	 * found.
	 */
	private ArrayList<String> getListOfQuotes() {
		
		// List to hold all quotes from the text file
		ArrayList<String> allQuotesList = new ArrayList<String>();
		
		// Read the quotes from the text file
		try {
			File fileObj = new File("quotes.txt");
			Scanner fileScanner = new Scanner(fileObj);
			
			// Put the quotes into an ArrayList
			while (fileScanner.hasNextLine()) {
				
				// Get the line from file and strip the whitespace
				String line = fileScanner.nextLine().strip();
				
				// If the line is not blank
				if (!line.equals("")) {
					allQuotesList.add(line);
				}
			}		
			fileScanner.close();
		} 
		
		catch (FileNotFoundException e) {
			System.out.println("ERROR. 'quotes.txt' file was not found.");
		}
		return allQuotesList;
	}
	
	/**
	 * Creates a decryption ArrayMap to hold the user's guesses. 
	 * 
	 * <p>Loops through the whole alphabet. The key is a alphabetical Character
	 * and that represents the encrypted letter and by default upon construction
	 * the value is a '_'. The key is only a alphabetical letter this is
	 * encrypted. The value will hold the user's guess at the decryption.
	 * The encryptedStr field must be created before calling this method.</p>
	 * 
	 * @return A {@code ArrayMap<Character, Character>}, the key's the encrypted
	 * letter and the value is a '_'.
	 */
	private ArrayMap<Character, Character> createDecryHMap() {
		String alpha = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		
		// Key: True alpha value, Value: based on the parameter
		ArrayMap<Character, Character> arrayMap = new ArrayMap<>();
		
		// Loop - Over the alphabet. The Alphabet (normal order) is the key
		for (int i = 0; i < alpha.length(); i++) {
			Character encryChar = alpha.charAt(i);
		
			// Make sure to only make a key that can be arrayMap
			if (this.encryptedStr.contains(String.valueOf(encryChar))) {
				arrayMap.put(alpha.charAt(i), '_');
			}
		}
		return arrayMap; 
	}
	
	/**
	 * Creates the Encrypted ArrayMap. 
	 * 
	 * <p>Creates an {@code ArrayList<Character>}, alphaList using 
	 * {@link #createAlphabetArrList()}. Method shuffles the alphaList and keeps
	 * doing so until every key is not mapped to itself as a value.</p>
	 * 
	 * @param rand A Random Object to ensure the same seed.
	 * 
	 * @return A {@code ArrayMap<Character, Character>} key is the true
	 * alphabetical letter and the value is the encrypted letter. No letter can
	 * be mapped to itself.
	 */ 
	private ArrayMap<Character, Character> createEncryHMap(Random rand) {
		
		// Key: True alpha value, Value: based on the parameter
		ArrayMap<Character, Character> encryptedArrMap = new ArrayMap<>();
				
		// Create list of alpha char's
		ArrayList<Character> keyList = createAlphabetArrList();
		ArrayList<Character> valueList = createAlphabetArrList();
		
		// First shuffle of the value List
		Collections.shuffle(valueList, rand);
		
		// Loop over the length of the alphabet
		for (int i = 0; i < 26; ++i) {
			
			// Get the key and values
			Character currKey = keyList.get(i);
			Character currVal = valueList.get(i);
			
			// If key value match, shuffle and reset the checking
			if (currKey.equals(currVal)) {
				Collections.shuffle(valueList, rand);
				i = -1; // then +1 for ++i
			}
		}
		
		// Loop over and put into the ArrayMap
		for (int i = 0; i < 26; ++i) {
			encryptedArrMap.put(keyList.get(i), valueList.get(i));
		}
		
		return encryptedArrMap;
	}
	
	/**
	 * Makes an {@code ArrayList<Character>} containing every letter in the
	 * alphabet.
	 * 
	 * @return A {@code ArrayList<Character>} that contains all unique letters
	 * from the alphabet.
	 */
	private ArrayList<Character> createAlphabetArrList() {
		
		String alpha = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		ArrayList<Character> alphaArrList = new ArrayList<>();
		
		for (int i = 0; i < 26; i++) {
			alphaArrList.add(alpha.charAt(i));
		}
		return alphaArrList;
	}
	
	/**
	 * Creates a String based on the parameters either for decrypting the quote
	 * or getting the user's current progress.
	 * 
	 * <p>If loopOverStr parameter is the quote and the hMap parameter is the
	 * encrypted version then it is building the encrypted quote. 
	 * If hMap parameter is the decrypted version and the loopOverStr
	 * parameter is the encrypted quote then it is building the users guess
	 * String. If the guess is not complete the gaps are filled with '_'.
	 * The String does not remove or change non-alphabetical letters.</p>
	 * 
	 * @param hMap A {@code ArrayMap<Character, Character>} either the
	 * encryption or decryption ArrayMap.
	 * @param loopOverStr A String that is either the quote or encrypted quote.
	 * 
	 * @return A String that is either the user's progress in the game or the
	 * encrypted quote.
	 */
	private String createGameStr(ArrayMap<Character, Character> hMap, 
														String loopOverStr) {
		String gameStr = "";
		
		// Loop over the quote Character by Character
		for (int i = 0; i < loopOverStr.length(); i++) {
			
			// Get the current quote character
			Character currStrChar = loopOverStr.charAt(i);
			
			// If the current Character is a letter
			if (Character.isAlphabetic(currStrChar)) {
				
				// Get the Character we want to add to the String
				Character hMapVal = hMap.get(currStrChar);
				gameStr += hMapVal;
			}
			
			// means it is a not a Letter so do not change it.
			else {
				gameStr += currStrChar;
			}
		}
		return gameStr;
	}
	
	/**
	 * 
	 * Put's in the user's guess for the decryption. 
	 * 
	 * <p>If replacementChar parameter is in use in decryptionArrMap as a value
	 * then a message states so and the method ends. If replacementChar is not
	 * in use it will put encryptedChar and replacementChar parameter pairs into
	 * the ArrayMap. If encryptedChar's value is non-default ('_') the value
	 * will be changed to replacementChar.</p>
	 * 
	 * @param encryptedChar The encrypted char, key for the decryptionHMap
	 * field.
	 * 
	 * @param replacementChar The replacement char the user thinks decrypts the
	 * character.
	 * 
	 * @return A boolean, true that the replacement was executed. False that it
	 * was not executed. 
	 */
	public boolean setReplacement(char encryptedChar, char replacementChar) {
		
		// Convert the char to Character
		Character charKey = Character.valueOf(encryptedChar);
		Character charValue = Character.valueOf(replacementChar);
		
		// Uppercase the Characters
		charKey = Character.toUpperCase(charKey);
		charValue = Character.toUpperCase(charValue);
		
		// If the value is already in use you can not use it
		if (this.decryptionArrMap.containsValue(charValue)) {
			return false;
		}
		
		// Update the users decryption ArrayMap with Capital Characters
		// Key: encryptedChar, Value: replacementChar
		this.decryptionArrMap.put(charKey, charValue);	
		return true;
	}
	
	/**
	 * Makes a String of the User's current progress in the game.
	 * 
	 * <p>Calls the {@link #createGameStr(ArrayMap<Character, Character> arrMap, 
     * String loopOverStr)} method using the decryptionArrMap field and the
     * encryptedStr field to help build the users progress in the game.</p> 
     * 
	 * @return A String, of the user's current progress in the game. If the have
	 * not guess a character a '_' is put in.
	 */
	public String getDecryptedString() {
		return createGameStr(this.decryptionArrMap, this.encryptedStr);
	}
	
	/**
	 * Getter for the encryptedStr field.
	 * 
	 * @return A String, the encryptedStr field that is in all CAPs.
	 */
	public String getEncryptedString() {
		return this.encryptedStr;
	}
	
	/**
	 * Getter for the quote field.
	 * 
	 * @return A String, the quote field that is in all CAPs.
	 */
	public String getAnswer() {
		return this.quote;
	}
	
	
	// -- Command Logic -- 
	
	
	/**
	 * Creates a ArrayMap of all the letters in the alphabet as keys and the
	 * value is the frequency of the letter in the encrypted String.
	 * 
	 * <p>Loops through and creates a {@code ArrayMap<Character, Integer>} with
	 * every letter in the alphabet as key's and default values of 0. Next the
	 * encrypted String is looped through and updating only the alphabetical
	 * values in the encrypted String based on the number of times the letter
	 * was seen.</p>
	 * 
	 * @return A {@code ArrayMap<Character, Integer>}, the key's are all the
	 * letters in the alphabet and the value is a Integer of the number of times
	 * the letter is seen in the encrypted String.
	 */
	private ArrayMap<Character, Integer> getEncrypFreq() {
		
		ArrayMap<Character, Integer> freqArrMap = new ArrayMap<>();
		String alpha = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		
		// Create default ArrayMap with values for 0
		for (int i = 0; i < 26; i++) {
			freqArrMap.put(alpha.charAt(i), 0);
		}
		
		// Loop through the encrypted String
		for (int j = 0; j < this.encryptedStr.length(); j++) {
			
			// Get current String Character
			Character currChar = this.encryptedStr.charAt(j);
			
			// Only count alphabetical characters
			if (Character.isAlphabetic(currChar)) {
				
				// Get current Integer Value in ArrayMap
				Integer currVal = freqArrMap.get(currChar);
				
				// Update the value for the key (char) in the ArrayMap by one
				freqArrMap.put(currChar, currVal+1);	
			}
		}	
		return freqArrMap;
	}
	
	/**
	 * Creates the letter frequency of the encrypted quote String.
	 * 
	 * <p>Loops through the keySet of the frequency ArrayMap and makes the key
	 * value pairs follow this format: Letter:number. There are 7 pairs on each
	 * line. There is a pairCount that increments by one to count the pairs on
	 * each line.</p>
	 * 
	 * @return A String that pairs the key value pairs from the freqHmap field
	 * in the format Letter:number. There are 7 pairs on each line.
	 */
	public String getEncryptedFreqStr() {
		String freqStr = "";
		int pairCount = 0;
	
		// Loop over the keySet of the freqHMap
		for (Character letter : this.freqArrMap.keySet()) {
			
			Integer currVal = this.freqArrMap.get(letter); // Get the value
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
	
	/**
	 * Retrieves a pair of characters in the format [encrypted char, true char]
	 * for the hint command.
	 * 
	 * <p>If the decryption ArrayMap does have a value that contains a '_' then
	 * the {@link #getPairNonCompleteUserGuess()} is called. If the ArrayMap
	 * does not have a '_' as a value then the
	 * {@link getPairCompleteUserGuess()} is called.</p>
	 * 
	 * @return A {@code Character[]} that holds the pair:
	 * [encrypted char, true char].
	 */
	public Character[] getHintPair() {
		
		// First check if there are still '_' to find a value
		if (this.decryptionArrMap.containsValue('_')) {
			return getPairNonCompleteUserGuess();
			
		}
		
		// If user guess slots are all full, there is a wrong answer
		else {
			return getPairCompleteUserGuess();
		}
	}
	
	/**
	 * Retrieves a pair of characters for the hint command when the user has not
	 * used every option yet, helper method.
	 * 
	 * <p>Loops through the decryption ArrayMap to find where a '_' occurs and
	 * then checks to make sure that the true value that should take that space
	 * is not in use. If it is the method finds another '_'. If the true value
	 * for the space is not in use then the method breaks out of the method and
	 * returns a pair [encrypted, true] character format. Method is only called
	 * when it is known that a value contains a '_'.</p>
	 * 
	 * @return A {@code Character[]} that holds the pair:
	 * [encrypted char, true char].
	 */
	private Character[] getPairNonCompleteUserGuess() {
		
		Character encValNeedChange = null;
		Character trueVal = null;
		
		// Loop through the decryption ArrayMap keySet
		for (Character key : this.decryptionArrMap.keySet()) {
			
			// If the key's value is '_' then save the key
			if (this.decryptionArrMap.get(key).equals('_')) {
				
				encValNeedChange = key; // key is encryp val we need to change
				
				// Find index that the encryptedVal shows up using encryptedStr
				int encryValIndex = this.encryptedStr.indexOf(encValNeedChange);
				
				// Using the index from encryp quote get the true value
				trueVal = this.quote.charAt(encryValIndex);
				
				// Check to see if the value is in use or not
				if (this.decryptionArrMap.containsValue(trueVal)) {
					continue; // If so move on and find another '_'
				}
				
				break; // trueVal not in use so break out of loop
			}
		}
		
		// Put pairs into Character array and return
		Character[] pair = new Character[2];
		pair[0] = encValNeedChange; pair[1] = trueVal;
		
		return pair;
	}
	
	/**
	 * Retrieves a pair of characters for the hint command when the user has
	 * filled in every space by has some wrong answer(s), helper method.
	 * 
	 * <p>Loops through the actual quote and the user's current progress on
	 * decryption. If a character in the quote does not match a character in the
	 * user's progress then the true value is stored and the encrypted version
	 * is optioned to create the pair: [encrypted char, true char].</p>
	 * 
	 * @return A {@code Character[]} that holds the pair:
	 * [encrypted char, true char]..
	 */
	private Character[] getPairCompleteUserGuess() {
		
		Character encrpValNeedChange = null;
		Character trueVal = null;
		String userProgressStr = getDecryptedString();
		
		// Loop through quote & user progress, pick first occur of wrong choice
		for (int i = 0; i < this.quote.length(); i++) {
			
			// Get true answer and what the user guess was
			char trueAnswer = this.quote.charAt(i);
			char userGuess = userProgressStr.charAt(i);
			
			if (trueAnswer != userGuess) {
				// Using index get encrypted character
				encrpValNeedChange = this.encryptedStr.charAt(i); 
				trueVal = trueAnswer;  // store the true value
				break;
			}
		}
		
		// Put pairs into Character array and return
		Character[] pair = new Character[2];
		pair[0] = encrpValNeedChange; pair[1] = trueVal;
		return pair;
	}
	
	
	// -- Wrapping of text Logic --
	
	/**
	 * Creates a String containing the encrypted and decrypted quote that has a
	 * 80 character limit per line (text wrapping).
	 * 
	 * <p>Uses the {@link #lineWrapper(String text)} method on both the
	 * encrypted quote and decrypted user progress Strings to make an
	 * {@code ArrayList<String>} that each element is a line with 80 characters
	 * max. Then the method loops and makes a String with the user progress on
	 * top and the encrypted quote on the bottom. Since the user progress
	 * default value is a '_' the {@link hidDefaultValue(String text)} method
	 * is called to make the user progress String more presentable.</p>
	 * 
	 * @return A String that includes the encrypted quote on top of the
	 * decrypted user progress String that includes text wrapping at the
	 * 80 character limit.
	 */
	public String gameViewStr() {
		
		String gameStr = ""; // String to present progress and encryption
		
		// Get the userStr and the encryQuote
		String userProgStr = getDecryptedString();
		String encrypQuote = this.encryptedStr;
	
		// List to hold the <= 80 char lines for encryp and decryp
		ArrayList<String> encrypArrList = lineWrapper(encrypQuote);
		ArrayList<String> userProgArrList = lineWrapper(userProgStr);
		
		for (int i = 0; i < encrypArrList.size(); i++) {
			
			String encrypLine = encrypArrList.get(i);
			String progLine = userProgArrList.get(i);
			
			// Add the lines together in a String
			gameStr += hidDefaultValue(progLine) + "\n";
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
	private String hidDefaultValue(String text) {
		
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
	
	/**
	 * Splits a String at whitespace, loops through and make sure the
	 * String is not more than 80 characters a line. 
	 * 
	 * <p>Splits the text parameter at whitespace. Loops through the the split
	 * text chunks. A clone of the currentLine is made which is then added onto
	 * and tested to see if an added chunk will fit within the {@code <=} 80
	 * character limit. If the added chunk with the line is exactly 80
	 * characters it is added to the {@code ArrayList<String>}. If the added
	 * chunk with the line is greater than 80 characters it adds the line
	 * without the chunk added to the list and makes the chunk the starting
	 * part of the next line.</p>
	 * 
	 * @param text A String either the encrypted Quote or the decrypted Quote.
	 * @return An {@code ArrayList<String>} where each element in the list is
	 * a separate line that is {@code <=} 80 characters long.
	 */
	private ArrayList<String> lineWrapper(String text) {
		
		// List to hold the <= 80 char lines
		ArrayList<String> textList = new ArrayList<>();
		
		// Split the userProgStr by white space
		String[] userProgSplit = text.strip().split(" ");
		String userLine = ""; // Var to hold what is in the line
		
		// Loop through the text split by white space
		for (int i = 0; i < userProgSplit.length; i++) {
			
			String currUserLine = userLine;
			
			// If the line is < 80 add next chunk
			if (currUserLine.length() < 80) {
				currUserLine += userProgSplit[i]; 	// Add in the next chunk
				
			}
			
			// If after already adding in the chunk it is 80 char add to list
			if (currUserLine.length() == 80) {
				textList.add(currUserLine); // Add the updated line
				userLine = ""; // start new line empty
				continue;
			}

			// If it is above do not add in the chunk we just did
			if (currUserLine.length() > 80) {
				textList.add(userLine); // Add in the line unchanged
				userLine = userProgSplit[i] + " "; // put chunk to next line
				continue;
			}
			
			// Commit and make userLine is the updated line
			userLine = currUserLine + " ";
		}
		
		// On the way out if loop didn't add line add it to the list
		if (userLine.length() > 0) {
			textList.add(userLine);
		}
		return textList;
	}
}