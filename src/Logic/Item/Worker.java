package Logic.Item;

import Logic.Player.Player;
import Utils.ClickSound;
import javafx.scene.control.Label;
import javafx.scene.shape.Rectangle;

public class Worker extends BaseItem{
	private static Worker instance;
	private static final int PRICE = 400;
	
	public Worker() {
		super(PRICE);
		// TODO Auto-generated constructor stub
	}
	
	static {
		instance = new Worker();
	}
	
	@Override
	public void buyItem(Label warningLabel, Rectangle warningBox) {
		if (Player.getMoney() < PRICE) {
			ClickSound.errorClick();
			Utils.Warning.warning("player don't have enough money",warningLabel, warningBox);
			return ;
		}
		
		Player.setWorkers(Player.getWorkers() + 1);
		Player.setMoney(Player.getMoney() - PRICE);
	}
	
	public static Worker getInstance() {
		return instance;
	}
}
