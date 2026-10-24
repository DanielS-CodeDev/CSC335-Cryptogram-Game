



import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.control.TextField;
import model.CryptogramModel;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;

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
		
		System.out.println(textfieldHMap.toString());
		
		
		
		
		
		// Below is some tests
		
		// Create the Vbox for input and ecrypted letter
		VBox vbox = new VBox();
		VBox vbox1 = new VBox();
		
		//vbox.getChildren(); // get the containers internal list of child
		vbox.getChildren().addAll(new Button(":)"), new Button(":("));
		vbox1.getChildren().addAll(new Button("::"), new Button(";;"));
		
						// column, row
		gameGrid.add(vbox, 0, 0);
		gameGrid.add(vbox1, 4, 0);
		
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
	
	// make a hashmap, key unique letter encrypted value list of text fields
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
	

}
