



import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;

import model.CryptogramModel;
import controller.CryptogramController;


public class CryptogramGUIView extends Application {
	
	private CryptogramModel cryptoModel;
	private CryptogramController cryptoControl;
	
	@Override
	public void start(Stage programStage) {
		
		// If the file does not exist do not start the program
		if (!this.createCryptoModel(0, "quotes.txt")) {
			return;
		}
		
		// Create the controller
		this.cryptoControl = new CryptogramController(this.cryptoModel);
		
		
		// Set the window title
		programStage.setTitle("Cryptograms");
		
		BorderPane borderLayout = new BorderPane();
		
		// 900 pixels wide and 400 pixels tall
		Scene scene = new Scene(borderLayout, 900, 400);
		
		// Create the Grid pane
		GridPane gameGrid = new GridPane();
		
		// Create the HashMap to store like text fields with same encry letter
		HashMap<Character, ArrayList<TextField>> textfieldHMap = 
													this.createTextFieldMap();
		
		// Get the encrypted quote
		String encrypQuote = this.cryptoControl.getEncryptedQuote();

		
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
	
	private void fillGameBoard(String encrypQuote, GridPane grameGrid, 
		HashMap<Character, ArrayList<TextField>> textFieldHMap) {
		
		// Each line is at a max of 30 characters
		ArrayList<String> encrypQuoteWrapList = 
							this.cryptoControl.performLineWrap(encrypQuote, 30);
		
		// Looping line by line
		for (int i = 0; i < encrypQuoteWrapList.size(); ++i) {
			
			String currLine = encrypQuoteWrapList.get(i); // current line
			
			// Loop character by character in the line
			for (int j = 0; j < currLine.length(); ++j) {
				
				// Get the current Character
				char currChar = currLine.charAt(j);
				
				// Create textbox
				TextField textBox = new TextField();
				
				// Make the column count 1 (char wide) for the text box
				textBox.setPrefColumnCount(1);
				
				// Add textfield to the hashmap
				//ArrayList<TextField> txtFieldList = textFieldHMap.get(currChar);
				//txtFieldList.add(textBox);
				
				// Create the encrypted label
				Label encrypCharLabel = new Label(String.valueOf(currChar));
				
				// Max the character VBox
				VBox charVBox = new VBox();
				charVBox.setAlignment(Pos.CENTER); // center components to the middle of the vBox
				
				// Get container internal list and add the two components
				charVBox.getChildren().addAll(textBox, encrypCharLabel);
				
				// Add VBox to gridpane, (col, row)
				grameGrid.add(charVBox, j, i);
				
				
			}
			
			
		}
		
		
	}
	

}
