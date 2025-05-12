package Application;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.effect.DropShadow;
import javafx.scene.paint.Color;

public class StorePage {
	@FXML private Label moneyLabel, workerCountLabel, toolCountLabel, warningLabel;
    @FXML private ImageView workerImage, toolImage;
    @FXML private Button buyWorkerButton, buyToolButton;

    private int money = 1000;
    private int workerCount = 0;
    private int toolCount = 0;

    @FXML
    private void initialize() {
        workerImage.setImage(new Image(getClass().getResourceAsStream("/worker.png")));
        toolImage.setImage(new Image(getClass().getResourceAsStream("/tool.png")));

        workerImage.setEffect(new DropShadow(5, Color.GRAY));
        toolImage.setEffect(new DropShadow(5, Color.GRAY));

        buyWorkerButton.setOnAction(e -> buyWorker());
        buyToolButton.setOnAction(e -> buyTool());

        updateStatus();
    }

    private void buyWorker() {
        if (money >= 500) {
            money -= 500;
            workerCount++;
            warningLabel.setVisible(false);
            updateStatus();
        } else {
            showWarning("You need at least 500 coins to buy a worker.");
        }
    }

    private void buyTool() {
        if (money >= 5000) {
            money -= 5000;
            toolCount++;
            warningLabel.setVisible(false);
            updateStatus();
        } else {
            showWarning("You need at least 5000 coins to buy a construction tool.");
        }
    }

    private void updateStatus() {
        moneyLabel.setText("💰 Money: " + money);
        workerCountLabel.setText("👷 Workers: " + workerCount);
        toolCountLabel.setText("🔧 Tools: " + toolCount);
    }

    private void showWarning(String message) {
        warningLabel.setText("⚠ " + message);
        warningLabel.setVisible(true);
    }
    
    public void SwitchSceneHandler(ActionEvent e) throws IOException {
		Button button = (Button) e.getSource();
		String ID = button.getId();
		Main.SwitchScene(ID.substring(4)+".fxml");
	}
}