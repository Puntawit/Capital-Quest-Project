package Application;

import java.io.IOException;

import Logic.Item.ConstructionTools;
import Logic.Item.Worker;
import Logic.Player.Player;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.effect.DropShadow;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class StorePage {
	@FXML private Label moneyLabel, workerCountLabel, toolCountLabel, warningLabel;
    @FXML private ImageView workerImage, toolImage;
    @FXML private Button buyWorkerButton, buyToolButton;
    @FXML private Rectangle warningBox;
  
    @FXML
    private void initialize() {
        workerImage.setEffect(new DropShadow(5, Color.GRAY));
        toolImage.setEffect(new DropShadow(5, Color.GRAY));
        updateUI();
    }

    @FXML
    private void buyItem(ActionEvent e) {
    	Button button = (Button) e.getSource();
		String item = button.getId();
		if(item.equals("buyWorkerButton")) Worker.getInstance().buyItem(warningLabel,warningBox);
		if(item.equals("buyToolButton")) ConstructionTools.getInstance().buyItem(warningLabel,warningBox);
		updateUI();
    }
    
    private void updateUI() {
        moneyLabel.setText("Money: $" + Player.getMoney());
        workerCountLabel.setText("have: " + Player.getWorkers());
        toolCountLabel.setText("have: " + Player.getConstructionTools());
    }

    public void SwitchSceneHandler(ActionEvent e) throws IOException {
		Button button = (Button) e.getSource();
		String ID = button.getId();
		Main.SwitchScene(ID.substring(4)+".fxml");
	}
}