package Logic.Item;

import Logic.Player.Player;

public class Worker extends BaseItem{
	
	private static final int PRICE = 500;
	
	public Worker() {
		super(PRICE);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void buyItem() {
		if (Player.getMoney() < PRICE) {
			// call warning method from pooh
			return ;
		}
		
		Player.setWorkers(Player.getWorkers() + 1);
		Player.setMoney(Player.getMoney() - PRICE);
	}
	
}
