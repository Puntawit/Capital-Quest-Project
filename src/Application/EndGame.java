package Application;

import Logic.Player.Player;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class EndGame {
    @FXML private Label moneyLabel;

    @FXML
    public void initialize() {
        // Populate the total money from the Player class
        moneyLabel.setText("Total Money: " + (Player.getMoney()));
    }

    @FXML
    private void handleMainPage(ActionEvent event) {
        // Switch back to the main map scene
        Main.SwitchScene("mainMapPage.fxml");
    }

    @FXML
    private void handleExit(ActionEvent event) {
        // Exit the application
        System.exit(0);
    }
	
}
