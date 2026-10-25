/**
 * Program file for displaying the game and using user interaction through
 * A GUI using JavaFx. File uses {@link CryptogramController} to help validate
 * and run commands and logic for the Cryptogram game. The game has text fields
 * to make guesses, hint button, encrypted letter frequency tab and a new puzzle
 * button.
 * 
 *  @author Daniel Shapiro
 *  @version 1.0
 */

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;

import model.CryptogramModel;
import controller.CryptogramController;

@SuppressWarnings("deprecation") // Suppresses Observer/ Observable warning
public class CryptogramGUIView extends Application implements Observer {
	
	/**
	 * A CryptogramModel instance.
	 */
	private CryptogramModel cryptoModel;
	
	/**
	 * A CryptogramController instance.
	 */
	private CryptogramController cryptoControl;
	
	/**
	 * A HashMap: Key is a Character and the value is an ArrayList of
	 * TextField objects that all share the same encrypted letter label below
	 * them.
	 */
	private HashMap<Character, ArrayList<TextField>> textfieldHMap;

	/**
	 * Creates the scene and sets it and shows the stage.
	 * 
	 * <p>Calls the {@link #createScene(Stage)} method to create the scene and the
	 * method then sets it and shows the stage.</p>
	 */
	@Override
	public void start(Stage programStage) {
		
		Scene scene = createScene(programStage); // Create the scene
		programStage.setScene(scene); // Set scene to stage
		programStage.show(); // Show stage
		
	}
	
	/**
	 * Create's the Scene object for the GUI stage.
	 * 
	 * <p>Calls the {@link #createMC()} method to create the 
	 * {@link CryptogramModel} and {@link CryptogramController}. Next the
	 * window is created with all the components. Method uses
	 * {@link #createTextFieldMap()} to create a HashMap of the encrypted
	 * letters as keys and the value is a list of TextField objects that share
	 * the same encrypted letter. {@link #fillGameBoard(String, GridPane)} and
	 * {@link #createRightPanel()} are used to create the visuals on the
	 * window. The top layer is a BorderPane, set left is a GridPane of VBox's
	 * with TextFields and Labels. Set Right on the BorderPane is a Vbox
	 * containing there respective components. This method is called in the
	 * {@link #start(Stage)} method and the {@link #createNewPuzzleButton()}
	 * methods. </p>
	 * 
	 * @param programStage A Stage object for the GUI that is setup.
	 * @return A Scene object with all of the GUI components in it.
	 */
	private Scene createScene(Stage programStage) {
		
		this.createMC(); // Create the model and the controller classes
		
		// -- Create Window --
		
		programStage.setTitle("Cryptograms"); // Set the window title
		BorderPane borderLayout = new BorderPane(); // layout with borderpane
		
		// 900 pixels wide and 400 pixels tall
		Scene scene = new Scene(borderLayout, 900, 400);
		
		// Create Grid pane that will hold text boxes and encrypted letters
		GridPane gameGrid = new GridPane(); 
		
		// Create the HashMap to store like text fields with same encry letter
		this.textfieldHMap = this.createTextFieldMap();
		
		// Get the encrypted quote
		String encrypQuote = this.cryptoControl.getEncryptedQuote();

		// Fill in the grid pane with VBoxs
		this.fillGameBoard(encrypQuote, gameGrid);
		
		// Add the gird pane to the borderLayout (left)
		borderLayout.setCenter(gameGrid);
		
		// Create the right panel
		VBox rightPanel = createRightPanel();
		
		// Inset the right panel (top, right, bottom, left) by 5 pixels
		BorderPane.setMargin(rightPanel, new Insets(0, 5, 0, 0));
		
		// Add the gird pane to the borderLayout (right)
		borderLayout.setRight(rightPanel);
				
		return scene;
	}
	
	/**
	 * Creates the {@link CryptogramController} and the
	 * {@link CryptogramModel} classes.
	 */
	private void createMC() {
		// If the file does not exist do not start the program
		if (!this.createCryptoModel(0, "quotes.txt")) {
			return;
		}
		
		// Add this instance to cryptogram controller observer list
		this.cryptoModel.addObserver(this);
		
		// Create the controller
		this.cryptoControl = new CryptogramController(this.cryptoModel);
	}
	
	/**
	 * Receives update from Observable {@link CryptogramModel} when a encrypted
	 * string and a user guess has been put in.
	 * 
	 * <p>First checks to make sure that arg is not null and that it is a List
	 * of Characters before casting. If either of those two cases are true
	 * then a warning pop message is sent. If arg is a List of Characters, the
	 * method replaces all encrypted character text fields with the user
	 * input character. The encrypted character is index 0 and user input
	 * character is index 1 of the List of Characters.</p>
	 * 
	 * @param o A Observable object which is {@link CryptogramModel}.
	 * @param arg A Object that is tested to see if it is a List of Characters.
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void update(Observable o, Object arg) {
		
		// Check to see if arg is a List of Characters
		if ((arg == null) || (!checkUpdateType(arg))) {
			// Create the pop up message
			Alert improperInputPopUp =  createPopUp(AlertType.ERROR, 
									"RECEIVED INCORRECT INPUT FROM OBSERVABLE",
									"Received improper data for replacement. "
									+ "GUI can not update. Restart Game.");
			improperInputPopUp.showAndWait(); // show and wait for user
		}
		
		// Cast arg to a List of Characters
		List<Character> argList = (List<Character>) arg;
		
		Character encrypChar = argList.get(0);
		Character userChar = argList.get(1);
		
		// If the userChar is default with '_' switch it to ' '
		if (userChar == '_') {
			userChar = ' ';
		}
		
		// Get the ArrayList of text fields for the encrypted character
		ArrayList<TextField> txtfieldList = this.textfieldHMap.get(encrypChar);
		
		// Loop and get each Text field and set the text to the userChar
		for (int i = 0; i < txtfieldList.size(); ++i) {
			TextField currTxtField = txtfieldList.get(i);
			currTxtField.setText(String.valueOf(userChar));
		}
		
		checkIfGameWon();
	}
	
	/**
	 * Checks that arg that is passed from observable is a List of characters
	 * that is length 2.
	 * 
	 * <p>Method is used in {@link #update(Observable, Object)}.</p>
	 * 
	 * @param arg Object that is being checked if it is a List of characters.
	 * @return A boolean, true that arg is a List of characters. False 
	 * otherwise.
	 */
	private boolean checkUpdateType(Object arg) {
		
		// Make sure that arg is an instanceof list
		if (!(arg instanceof List)) {
			return false;
		}	
		
		// Cast it to a list but of unknown element type
		List<?> argList = (List<?>) arg;
		
		if (argList.size() != 2) {
			return false;
		}
		
		// Loop over to make sure that each element runtime type is a character
		for (Object element : argList) {	
			if (!(element instanceof Character)) {
				return false;
			}
		}
		return true;
	}
	
	/**
	 * Checks to see if the game is over and if so then the game board is
	 * locked and a celebration message is sent.
	 * 
	 * <p>Uses the {@link controller.CryptogramController#isGameOver()} method
	 * to check if the game is over. If it is then a pop up is created using
	 * {@link #createPopUp(AlertType, String, String)} to say that the user won.
	 * Also the {@link #lockTextFieldMap()} method is called to make sure the
	 * user can no longer edit the text fields.</p>
	 */
	private void checkIfGameWon() {
		
		if (this.cryptoControl.isGameOver()) {
			// Create the pop up message
			Alert fnfAlert = createPopUp(AlertType.INFORMATION, "Message",
																"You won!");
			this.lockTextFieldMap(); // lock the txt fields
			fnfAlert.showAndWait(); // show and wait for user
		}
	}
	
	/**
	 * Tries to create the {@link CryptogramModel} class and if the file does
	 * not exist a pop up occurs stating the file does not exist.
	 * 
	 * @param seed An integer of the random seed for the Random method in
	 * {@link CryptogramModel}.
	 * @param filename A String for the file that will be opened.
	 * @return A boolean, true that CryptogramModel was successfully created.
	 * False when there was a FileNotFoundException and {@link CryptogramModel}
	 * could not be created.
	 */
	private boolean createCryptoModel(int seed, String filename) {
		
		try {
			this.cryptoModel = new CryptogramModel(seed, filename);
		}
		
		catch(FileNotFoundException e) {
			
			// Create the pop up message
			Alert fnfAlert = createPopUp(AlertType.ERROR, 
									"ERROR: File Not Found",
							"'" + filename + "' does not exist.");
			
			fnfAlert.showAndWait(); // show and wait for user
			return false;
		}
		return true;
	}
	
	/**
	 * Creates an Alert object setting the type, title and message.
	 * 
	 * @param type A AlertType enum for the type of Alert object.
	 * @param title A String, title of the Alert object.
	 * @param msg A String, the content message of the Alert object.
	 * @return An Alert object with all 3 parameters setting in place.
	 */
	private Alert createPopUp(AlertType type, String title, String msg) {
		
		Alert popUp = new Alert(type);
		popUp.setTitle(title); // Set the title top of window
		popUp.setContentText(msg); // Set message
		return popUp;
	}
	
	/**
	 * Creates a Mapping where the key is a encrypted character in all CAPs and
	 * the value is the corresponding text field that is above the encrypted
	 * letter.
	 * 
	 * @return A {@code HashMap<Character, ArrayList<TextField>>} where the key
	 * is a  Character that is the encrypted letter and the value is a
	 * {@code ArrayList<TextField>} that all share the same encrypted letter.
	 */
	private HashMap<Character, ArrayList<TextField>> createTextFieldMap() {
		
		// HashMap: Key encryp char, value list text field that share that key
		HashMap<Character, ArrayList<TextField>> hMap = new HashMap<>();
		
		// Get the encryptedQuote
		String encrypStr = this.cryptoControl.getEncryptedQuote();
		
		// loop through the Encrypted String
		for (int i = 0; i < encrypStr.length(); ++i) {
			Character currChar = encrypStr.charAt(i); // curr char
			
			// Skip none alphabetical characters
			if (!Character.isAlphabetic(currChar)) {
				continue;
			}
			
			if (!hMap.keySet().contains(currChar)) {
				
				// Create the ArrayList for the text fields
				ArrayList<TextField> fieldList = new ArrayList<>();
				
				// Put the Key, value pair in the Hash Map
				hMap.put(currChar, fieldList);
			}
		}
		return hMap;
	}
	
	/**
	 * Loops through the textfeldHMap field and locks ever text field on the
	 * game board.
	 */
	private void lockTextFieldMap() {
		
		// Loop through and get each txtFieldList
		for (ArrayList<TextField> txtFieldList : this.textfieldHMap.values()) {
			
			// Loop through the individual txtFieldList
			for (int i = 0; i < txtFieldList.size(); ++i) {
				
				// Get the text field and disable it
				TextField indivTxtField = txtFieldList.get(i);
				indivTxtField.setDisable(true);
			}
		}
	}
	
	
	
	// -- Create the game board --
	
	/**
	 * Fills in the GridPane (gameGrid) by adding a VBox with a text field and
	 * a label for each character in the encrypted quote.
	 * 
	 * <p>Method gets the line wrap for 30 characters then it loops line by line
	 * and then character by character to create the VBox. The method calls the
	 * {@link #createEncrypTextVBox(char)} method to create the VBox for the
	 * character. Adding to the grid pane you add with column first and then
	 * row. The column is the character in the line and the row is the specific
	 * line.</p>
	 * 
	 * @param encrypQuote A String that holds a quote that is encrypted.
	 * @param grameGrid A GridPane that is being add to with VBoxs.
	 */
	private void fillGameBoard(String encrypQuote, GridPane gameGrid) {
		
		// Each line is at a max of 30 characters
		ArrayList<String> encrypQuoteWrapList = 
							this.cryptoControl.performLineWrap(encrypQuote, 30);
		
		// Looping line by line
		for (int i = 0; i < encrypQuoteWrapList.size(); ++i) {
			
			String currLine = encrypQuoteWrapList.get(i); // current line
			
			// Loop character by character in the line
			for (int j = 0; j < currLine.length(); ++j) {
				
				char currChar = currLine.charAt(j); // Get the current Character
				
				// Create the VBox for the current character
				VBox charVBox = createEncrypTextVBox(currChar);
				
				// Add VBox to gridpane, (col, row)
				gameGrid.add(charVBox, j, i);
			}
		}
	}
	
	/**
	 * Creates the VBox for the gameboard grid with the current character.
	 * 
	 * <p>Calls the {@link #createGameBoardTextField(char)} to create the text
	 * field and also add it to the textFieldHMap. This method creates the text
	 * field label vertical pair for one character. This method is called in the
	 * {@link #fillGameBoard(String, GridPane)} method.</p>
	 * 
	 * @param currChar A character either a encrypted letter or a special
	 * character.
	 * @return A VBox object that contains a text field object on top of a
	 * label for the currChar.
	 */
	private VBox createEncrypTextVBox(char currChar) {
		
		// Create the textfield and add it to the Hash Map
		TextField textBox = createGameBoardTextField(currChar);
		
		// Create the encrypted label
		Label encrypCharLabel = new Label(String.valueOf(currChar));
		
		// Create VBox and center components to the middle of the VBox
		VBox charVBox = new VBox();
		charVBox.setAlignment(Pos.CENTER);
		
		// Get container internal list and add the two components
		charVBox.getChildren().addAll(textBox, encrypCharLabel);
		
		return charVBox;
	}
	
	/**
	 * Creates the text field for the VBox for a specific encrypted character.
	 * 
	 * <p>If the currChar is not a alphabetical letter then the text field text
	 * is set to that character and the text field interaction is turned 
	 * off. Method is used in the {@link #createEncrypTextVBox(char)}
	 * method.</p>
	 * 
	 * @param currChar A character either a encrypted letter or a special
	 * character.
	 * @return A TextField object that is set up with center text and if the
	 * currChar is a special character the text is set and the TextField object
	 * interaction is disabled.
	 */
	private TextField createGameBoardTextField(char currChar) {
		
		TextField textBox = new TextField(); // Create textbox
		textBox.setAlignment(Pos.CENTER); // set text alignment to center
		
		// Make the column count 1 (char wide) for the text box
		textBox.setPrefColumnCount(1);
		
		if (Character.isLetter(currChar)) {
			
			// Add the text box to the textFieldHMap
			ArrayList<TextField> txtFieldList =this.textfieldHMap.get(currChar);
			txtFieldList.add(textBox);
			
			// Set what the textbox does on an key press
			textBox.setOnKeyTyped((event) -> {
				
				String inputChar = event.getCharacter(); // get char
				textBox.setText(""); // Set text to "" before validation
				this.processKeyPress(String.valueOf(currChar), inputChar);
				});
		}
		
		// When currChar is not a letter set the text and disable to box
		else {
			textBox.setText(String.valueOf(currChar));
			textBox.setDisable(true);
		}
		
		return textBox;
	}
	
	/**
	 * Processes the encrypted String and user guess for the event when a key
	 * is pressed for a text field.
	 * 
	 * <p>{@link #inputValidation(String, String)} checks to make sure that the
	 * encrypted String and the user guess is a single alphabetical character
	 * and the encryptedString is an option to decrypt if not then that
	 * encrypted letter answer is replaced with a blank. After all the checking
	 * the method does make replacement but if the user's guess if already in
	 * use then the {@link createPopUp(AlertType, String, String)} method is
	 * called to let the user know meaning no replacement occured. Replacement
	 * is made by calling
	 * {@link controller.CryptogramController#replaceCommand(String, String)}.
	 * </p>
	 * 
	 * @param encrypStr A String that is encrypted
	 * @param userGuess A String that is the user's guess at decrypting the
	 * encrypted String.
	 */
	private void processKeyPress(String encrypStr, String userGuess) {
		
		// Capitalize both inputs
		String encrypStrCap = encrypStr.toUpperCase();
		String userGuessCap = userGuess.toUpperCase();
		
		// Validate input, single alphabetical character and encryp is option
		if (!inputValidation(encrypStrCap, userGuessCap)) {
			
			// If not valid input turn off all characters for that encryp letter
			this.cryptoControl.makeReplacement(encrypStrCap.charAt(0), '_');
			return;
		}
		
		// Make the replacement
		boolean didReplace = this.cryptoControl.replaceCommand(
				encrypStrCap, userGuessCap);
		
		// Create the pop up message when user guess is already in use
		if (!didReplace) {
			Alert notOptionAlert =  createPopUp(AlertType.INFORMATION, 
									"CAN NOT MAKE REPLACEMENT",
								"'" + userGuessCap + "' is already in use.");
			
			// Set replacement to be default
			this.cryptoControl.makeReplacement(encrypStrCap.charAt(0), '_');
			notOptionAlert.showAndWait(); // show and wait for user
		}
	}
	
	/**
	 * Validates input for the game board by checking if the input is a single
	 * character, a letter and if the encrypted string is an option to
	 * decrypted.
	 * 
	 * <p>Method is called within the {@link #processKeyPress(String, String)}
	 * method.</p>
	 * 
	 * @param encrypStr A String that is encrypted.
	 * @param userGuess A String that is the user's guess at decrypting the
	 * encrypted String.
	 * @return A boolean, true if both Strings pass validation, false otherwise.
	 */
	private boolean inputValidation(String encrypStr, String userGuess) {
		
		// Make sure input is a single character
		if (!this.cryptoControl.isSingleChar(encrypStr, userGuess)) {
			return false;
		}	
		
		// Get encrypted and user as single characters
		char encryChar = encrypStr.charAt(0);
		char userChar = userGuess.charAt(0);
			
		// Make sure that input is a letter
		if (!this.cryptoControl.isLetter(encryChar, userChar)) {
			return false;	
		}
		
		// Make sure the encryptedStr is an option to decrypt
		if (!this.cryptoControl.isReplacementOption(encrypStr)) {
			return false;
		}
		
		return true;
	}
	
	
	
	// -- Create the Right Panel -- 
	
	/**
	 * Creates the panel on the right side of the window that includes the
	 * New Puzzle Button, Hint Button and the Show Freq tab.
	 * 
	 * <p>All of the components are stored in a VBox. Method creates the New
	 * Puzzle button using the {@link #createNewPuzzleButton()} method. It
	 * creates the hint button using {@link #createHintButton()} method. Lastly,
	 * it creates the freqTab that holds the encrypted letter frequency and
	 * the check box that toggles on and off the visibility. Both of those
	 * components are created using the {@link #createFreqCheckBox(HBox)} and
	 * {@link #createFreqColumns()} methods. The freqTab of pairs is set on
	 * default to have no visibility.</p>
	 * 
	 * @return A Vbox object that holds two Buttons a CheckBox and a Vbox for
	 * the right hand side of the window.
	 */
	private VBox createRightPanel() {
		
		// Create VBox for right panel
		VBox rightPanel = new VBox();
		
		// Create New Puzzle Button
		Button newPuzzButton = this.createNewPuzzleButton();
	
		// Create the hint button
		Button hintButton = this.createHintButton();
		
		// Create the frequency letters tab
		HBox freqTab = this.createFreqColumns();
		freqTab.setVisible(false); // default visibility
		
		// Create freq check box
		CheckBox freqCheckBox = this.createFreqCheckBox(freqTab);
		
		// Get container internal list and add the two components
		rightPanel.getChildren().addAll(newPuzzButton, hintButton, 
											freqCheckBox, freqTab);

		return rightPanel;
	}
	
	/**
	 * Creates the new puzzle button with the event handler that resets the
	 * game board by calling {@link #createScene(Stage)} when pressed.
	 * 
	 * @return A Button object with 'New Puzzle' label and a event handler that
	 * when the button is pressed it resets the stage.
	 */
	private Button createNewPuzzleButton() {
		Button newPuzzButton = new Button("New Puzzle");
		
		// Set the event handler
		newPuzzButton.setOnAction((event) -> {
			
			// Get the scene and stage from the current visible node
			Scene programScene = (Scene) newPuzzButton.getScene();
			Stage programStage = (Stage) programScene.getWindow();
			
			// Create a new scene and set it
			programStage.setScene(this.createScene(programStage));
			});
		return newPuzzButton;
	}
	
	/**
	 * Creates the hint button with the event handler that calls the
	 * {@link controller.CryptogramController#hintCommand()} method.
	 * 
	 * <p>If the return of {@link controller.CryptogramController#hintCommand()}
	 * method is not a ' ' character that means the outputed character was
	 * misused so {@link #createPopUp} is called to state that a letter is
	 * misused. The hint button can only work if the game is not over, knowing
	 * through {@link controller.CryptogramController#isGameOver()} method.</p>
	 * 
	 * @return A Button object with 'Hint' label and a event handler that when
	 * the button is pressed it calls the
	 * {@link controller.CryptogramController#hintCommand()} method and/or
	 * creates a pop up with {@link #createPopUp} if a input is misused.
	 */
	private Button createHintButton() {
		Button hintButton = new Button("Hint");
		
		// Set the event handler
		hintButton.setOnAction((event) -> {
			
			// If the game is over do not all a hint
			if (this.cryptoControl.isGameOver()) {
				return;
			}
			
			char inUseChar = this.cryptoControl.hintCommand(); // Call Hint cmd
			
			// If not ' ' means char for hint is misused, send pop up
			if (inUseChar != ' ') {
				// Create the pop up message
				Alert improperInputPopUp = createPopUp(AlertType.INFORMATION, 
							"HINT", "'" + inUseChar + "' is incorrectly used.");
				improperInputPopUp.showAndWait(); // show and wait for user
			}
			
		});
		return hintButton;
	}
	
	/**
	 * Creates the frequency check box with event handler that turns on and off
	 * the HBox freqTab.
	 * 
	 * @param freqTab A HBox object that has both 13 encrypted frequency letter
	 * pairs.
	 * @return A CheckBox Object with the 'Show Freq' label and a event handle
	 * that turns on and off the freqTab HBox.
	 */
	private CheckBox createFreqCheckBox(HBox freqTab) {
		CheckBox freqCheckBox = new CheckBox("Show Freq");
		
		// Set the event handler
		freqCheckBox.setOnAction((event) -> {
			
			// When the box is selected turn of the freqTab
			if (freqCheckBox.isSelected()) {
				freqTab.setVisible(true);
			}
			else {
				freqTab.setVisible(false);
			}
			
		});
		return freqCheckBox;
	}
	
	/**
	 * Creates a HBox that holds two 13 letter pair columns of encrypted letter
	 * frequency.
	 * 
	 * <p>Method calls {@link #createOneFreqColumn(int, int)} to create one 13
	 * pair of encrypted letter frequency Vbox.</p>
	 * 
	 * @return A HBox that contains two VBoxs with 13 letter pairs of encrypted
	 * letter frequency.
	 */
	private HBox createFreqColumns() {
		HBox freqTab = new HBox(25); // create the HBox
		
		// Create the two columns (13 pairs each)
		VBox freqCol1 = createOneFreqColumn(0, 13);
		VBox freqCol2 = createOneFreqColumn(13, 26);
		
		// Add the VBoxs to the HBox then return the HBox
		freqTab.getChildren().addAll(freqCol1, freqCol2);
		return freqTab;
	}
	
	/**
	 * Creates one encrypted letter frequency column that has 13 pairs.
	 * 
	 * <p>Loops over the alphabet using start and stop. Creates a label for
	 * each pair and gets a frequency HashMap from
	 * {@link controller.CryptogramController#retrieveEncrypFreq()} method.</p>
	 * 
	 * @param start A integer that is inclusive where to start looping in the
	 * alphabet (0 indexed).
	 * @param stop A integer that is exclusive where to stop looping in the
	 * alphabet (0 indexed).
	 * @return A VBox object that includes 13 encrypted letter frequency pair
	 * Label objects.
	 */
	private VBox createOneFreqColumn(int start, int stop) {
		String alpha = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		VBox freqCol = new VBox();
		
		// Get the encrypted letter frequency map
		Map<Character, Integer> freqHMap = 
										this.cryptoControl.retrieveEncrypFreq();
		
		for (int i = start; i < stop; ++i) {
			char currAlphaChar = alpha.charAt(i); // Get alpha letter
			
			// Create freq pair with a Label then add it to the VBox
			String msg = currAlphaChar + " " + freqHMap.get(currAlphaChar);
			Label pairLabel = new Label(msg);
			freqCol.getChildren().add(pairLabel);
		}
		return freqCol;
	}
}