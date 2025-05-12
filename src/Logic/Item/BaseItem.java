package Logic.Item;

import Logic.Player.Player;
import javafx.scene.control.Label;
import javafx.scene.shape.Rectangle;

public abstract class BaseItem {
	private int price;

	public BaseItem(int price) {
		super();
		this.price = price;
	}
	
	public int getPrice() {
		return this.price;
	}
	
	public abstract void buyItem(Label warningLabel, Rectangle warningBox);
}
