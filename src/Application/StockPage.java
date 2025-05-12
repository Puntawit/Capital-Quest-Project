package Application;

import java.io.IOException;

import javafx.animation.FadeTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.util.Duration;

public class StockPage {
	@FXML
    private Label moneyLabel;
    @FXML
    private Label investment1Label;
    @FXML
    private Label investment2Label;
    @FXML
    private Label investment3Label;
    @FXML
    private Label warningLabel;

    private int money = 10000;
    private int investment1Count = 0;
    private int investment2Count = 0;
    private int investment3Count = 0;

    private final int PRICE_GOLD = 5000;
    private final int PRICE_STOCK = 500;
    private final int PRICE_BITCOIN = 50000;

    @FXML
    private void initialize() {
        updateUI();
    }

    @FXML
    private void buyInvestment1() {
        if (money >= PRICE_GOLD) {
            money -= PRICE_GOLD;
            investment1Count++;
            updateUI();
        } else {
            showWarning("Not enough money for Gold!");
        }
    }

    @FXML
    private void buyInvestment2() {
        if (money >= PRICE_STOCK) {
            money -= PRICE_STOCK;
            investment2Count++;
            updateUI();
        } else {
            showWarning("Not enough money for Stock!");
        }
    }

    @FXML
    private void buyInvestment3() {
        if (money >= PRICE_BITCOIN) {
            money -= PRICE_BITCOIN;
            investment3Count++;
            updateUI();
        } else {
            showWarning("Not enough money for Bitcoin!");
        }
    }

    private void updateUI() {
        moneyLabel.setText("Money: $" + money);
        investment1Label.setText("have: " + investment1Count);
        investment2Label.setText("have: " + investment2Count);
        investment3Label.setText("have: " + investment3Count);
    }

    private void showWarning(String message) {
        warningLabel.setText(message);
        warningLabel.setOpacity(1);
        warningLabel.setVisible(true);

        FadeTransition fade = new FadeTransition(Duration.seconds(1), warningLabel);
        fade.setFromValue(1.0);
        fade.setToValue(0.0);
        fade.setDelay(Duration.seconds(1));
        fade.setOnFinished(e -> warningLabel.setVisible(false));
        fade.play();
    }

    public void SwitchSceneHandler(ActionEvent e) throws IOException {
		Button button = (Button) e.getSource();
		String ID = button.getId();
		Main.SwitchScene(ID.substring(4)+".fxml");
	}
   
}
