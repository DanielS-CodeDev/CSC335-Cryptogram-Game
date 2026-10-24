package controller;


import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;



public class CryptogramGUIView extends Application {
	
	@Override
	public void start(Stage programStage) {
		
		// Set the window title
		programStage.setTitle("Cryptograms");
		
		BorderPane borderLayout = new BorderPane();
		
		// 900 pixels wide and 400 pixels tall
		Scene scene = new Scene(borderLayout, 900, 400);
		
		programStage.setScene(scene);
		programStage.show();
		
	}

}
