



import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;

import model.CryptogramModel;

import java.io.FileNotFoundException;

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

}
