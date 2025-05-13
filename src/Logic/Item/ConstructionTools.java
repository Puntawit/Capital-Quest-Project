package Logic.Item;

import Logic.Player.Player;
import Utils.ClickSound;
import javafx.scene.control.Label;
import javafx.scene.shape.Rectangle;

public class ConstructionTools extends BaseItem{
	private static ConstructionTools instance;
	private static final int PRICE = 750;
	
	public ConstructionTools() {
		super(PRICE);
		// TODO Auto-generated constructor stub
	}
	
	static {
		instance = new ConstructionTools();
	}

	@Override
	public void buyItem(Label warningLabel, Rectangle warningBox) {
		if (Player.getMoney() < PRICE) {
			// call warning method from pooh
			ClickSound.errorClick();
			Utils.Warning.warning("player don't have enough money",warningLabel, warningBox);
			return ;
		}
		
		Player.setConstructionTools(Player.getConstructionTools() + 1);
		Player.setMoney(Player.getMoney() - PRICE);
	}

	public static ConstructionTools getInstance() {
		return instance;
	}
}
	