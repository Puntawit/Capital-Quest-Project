package Application;

import java.io.IOException;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;

public class MainMenu {

	public void SwitchSceneHandler(ActionEvent e) throws IOException {
		Button button = (Button) e.getSource();
		String ID = button.getId();
		Main.SwitchScene(ID+".fxml");
	}
	
	public void ExitGame(ActionEvent e) {
		System.out.println("Exit");
		Platform.exit();
	}
	
	
}
