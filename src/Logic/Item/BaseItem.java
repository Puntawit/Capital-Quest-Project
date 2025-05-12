package Logic.Item;

import Logic.Player.Player;

public abstract class BaseItem {
	private int price;

	public BaseItem(int price) {
		super();
		this.price = price;
	}
	
	public int getPrice() {
		return this.price;
	}
	
	public abstract void buyItem();
}
