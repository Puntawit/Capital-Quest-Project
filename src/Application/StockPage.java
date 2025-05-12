package Application;

import java.io.IOException;

import Logic.Assets.InvestmentAssets;
import Logic.GameController.GameController;
import Logic.Player.Player;
import Logic.Type.InvestmentType;
import javafx.animation.FadeTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

public class StockPage {
	
	@FXML private Label moneyLabel;
    @FXML private Label goldLabel;
    @FXML private Label stockLabel;
    @FXML private Label bitcoinLabel;
    @FXML private Label warningLabel;
    @FXML private Rectangle warningBox;

    @FXML
    private void initialize() {
        updateUI();
    }
    
    @FXML
    private void buyInvestment(ActionEvent e) {
    	Button button = (Button) e.getSource();
		String invest = button.getId();
		if(invest.equals("buyGold")) GameController.getInvestment(InvestmentType.GOLD).buy(warningLabel,warningBox);
		if(invest.equals("buyStock")) GameController.getInvestment(InvestmentType.STOCK).buy(warningLabel,warningBox);
		if(invest.equals("buyBitcoin")) GameController.getInvestment(InvestmentType.CRYPTOCURRENCY).buy(warningLabel,warningBox);
		updateUI();
    }
    // InvestmentType.GOLD

    private void updateUI() {
        moneyLabel.setText("Money: $" + Player.getMoney());
        goldLabel.setText("have: " + GameController.getInvestment(InvestmentType.GOLD).getValueString());
        stockLabel.setText("have: " + GameController.getInvestment(InvestmentType.STOCK).getValueString());
        bitcoinLabel.setText("have: " + GameController.getInvestment(InvestmentType.CRYPTOCURRENCY).getValueString());
    }

    public void SwitchSceneHandler(ActionEvent e) throws IOException {
		Button button = (Button) e.getSource();
		String ID = button.getId();
		Main.SwitchScene(ID.substring(4)+".fxml");
	}
   
}
