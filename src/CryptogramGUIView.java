



import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;

import model.CryptogramModel;
import controller.CryptogramController;


public class CryptogramGUIView extends Application {
	
	/**
	 * A CryptogramModel instance.
	 */
	private CryptogramModel cryptoModel;
	
	/**
	 * A CryptogramController instance.
	 */
	private CryptogramController cryptoControl;
	
	@Override
	public void start(Stage programStage) {
		
		// If the file does not exist do not start the program
		if (!this.createCryptoModel(0, "quotes.txt")) {
			return;
		}
		
		// Create the controller
		this.cryptoControl = new CryptogramController(this.cryptoModel);
		
		// -- Create Window --
		
		programStage.setTitle("Cryptograms"); // Set the window title
		BorderPane borderLayout = new BorderPane(); // layout with borderpane
		
		// 900 pixels wide and 400 pixels tall
		Scene scene = new Scene(borderLayout, 900, 400);
		
		// Create Grid pane that will hold text boxes and encrypted letters
		GridPane gameGrid = new GridPane(); 
		
		// Create the HashMap to store like text fields with same encry letter
		HashMap<Character, ArrayList<TextField>> textfieldHMap = 
													this.createTextFieldMap();
		
		// Get the encrypted quote
		String encrypQuote = this.cryptoControl.getEncryptedQuote();

		// Fill in the grid pane with VBoxs
		fillGameBoard(encrypQuote, gameGrid, textfieldHMap);
		
		// Add the gird pane to the borderLayout
		borderLayout.setLeft(gameGrid);
		
		
		programStage.setScene(scene);
		programStage.show();
		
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
			
			// Create error pop up and configure it's text
			Alert fnfAlert = new Alert(AlertType.ERROR);
			fnfAlert.setTitle("ERROR: File Not Found");
			fnfAlert.setContentText("'" + filename + "' does not exist.");
			
			fnfAlert.showAndWait(); // show and wait for user
			return false;
		}
		return true;
	}
	
	/**
	 * Creates a Mapping where the key is a encrypted character in all CAPs and
	 * the value is the corresponding text field that is above the encrypted
	 * letter.
	 * 
	 * @return A HashMap<Character, ArrayList<TextField>> where the key is a 
	 * Character that is the encrypted letter and the value is a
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
	 * Fills in the GridPane (gameGrid) by adding a VBox with a text field and
	 * a label for each character in the encrypted quote.
	 * 
	 * <p>Method gets the line wrap for 30 characters then it loops line by line
	 * and then character by character to create the VBox. The method calls the
	 * {@link #createEncrypTextVBox()} method to create the VBox for the
	 * character. Adding to the grid pane you add with column first and then
	 * row. The column is the character in the line and the row is the specific
	 * line.</p>
	 * 
	 * @param encrypQuote A String that holds a quote that is encrypted.
	 * @param grameGrid A GridPane that is being add to with VBoxs.
	 * @param textFieldHMap A {@code HashMap<Character, ArrayList<TextField>>}
	 * that holds the keys as encrypted letters and the value is a list of all
	 * the text field objects that share the same encrypted letter. 
	 */
	private void fillGameBoard(String encrypQuote, GridPane gameGrid, 
		HashMap<Character, ArrayList<TextField>> textFieldHMap) {
		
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
				VBox charVBox = createEncrypTextVBox(currChar, textFieldHMap);
				
				// Add VBox to gridpane, (col, row)
				gameGrid.add(charVBox, j, i);
			}
		}
	}
	
	/**
	 * Creates the VBox for the gameboard grid with the current character.
	 * 
	 * <p>Calls the {@link #createGameBoardTextField()} to create the text field
	 * and also add it to the textFieldHMap. This method creates the text field
	 * label vertical pair for one character. This method is called in the
	 * {@link #fillGameBoard()} method.</p>
	 * 
	 * @param currChar A character either a encrypted letter or a special
	 * character.
	 * @param textFieldHMap A {@code HashMap<Character, ArrayList<TextField>>}
	 * that holds the keys as encrypted letters and the value is a list of all
	 * the text field objects that share the same encrypted letter.
	 * @return A VBox object that contains a text field object on top of a
	 * label for the currChar.
	 */
	private VBox createEncrypTextVBox(char currChar,
			HashMap<Character, ArrayList<TextField>> textFieldHMap) {
		
		// Create the textfield and add it to the Hash Map
		TextField textBox = createGameBoardTextField(currChar, textFieldHMap);
		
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
	 * off. Method is used in the {@link #createEncrypTextVBox()} method.</p>
	 * 
	 * @param currChar A character either a encrypted letter or a special
	 * character.
	 * @param textFieldHMap A {@code HashMap<Character, ArrayList<TextField>>}
	 * that holds the keys as encrypted letters and the value is a list of all
	 * the text field objects that share the same encrypted letter.
	 * @return A TextField object that is set up with center text and if the
	 * currChar is a special character the text is set and the TextField object
	 * interaction is disabled.
	 */
	private TextField createGameBoardTextField(char currChar,
			HashMap<Character, ArrayList<TextField>> textFieldHMap) {
		
		TextField textBox = new TextField(); // Create textbox
		textBox.setAlignment(Pos.CENTER); // set text alignment to center
		
		// Make the column count 1 (char wide) for the text box
		textBox.setPrefColumnCount(1);
		
		if (Character.isLetter(currChar)) {
			
			// Add the text box to the textFieldHMap
			ArrayList<TextField> txtFieldList = textFieldHMap.get(currChar);
			txtFieldList.add(textBox);
		}
		
		// When currChar is not a letter set the text and disable to box
		else {
			textBox.setText(String.valueOf(currChar));
			textBox.setDisable(true);
		}
		
		return textBox;
	}
	

}
