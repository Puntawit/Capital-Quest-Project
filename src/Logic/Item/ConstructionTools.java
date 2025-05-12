package Logic.Item;

import Logic.Player.Player;

public class ConstructionTools extends BaseItem{
	
	private static final int PRICE = 200;
	
	public ConstructionTools() {
		super(PRICE);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void buyItem() {
		if (Player.getMoney() < PRICE) {
			// call warning method from pooh
			return ;
		}
		
		Player.setConstructionTools(Player.getConstructionTools() + 1);
		Player.setMoney(Player.getMoney() - PRICE);
	}
}
	