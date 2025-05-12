package Logic.Player;

import java.util.HashMap;
import java.util.Map;

import Logic.Assets.InvestmentAssets;
import Logic.Item.ConstructionTools;
import Logic.Type.InvestmentType;

public class Player {
	private static int money = 150000;
	private static int workers = 1000;
	private static int constructionTools = 100;
	
	// getter and setter
	public static int getMoney() {
		return money;
	}

	public static void setMoney(int money) {
		if (money < 0) money = 0;
		Player.money = money;
		// call function update money from Pooh
	}

	public static int getWorkers() {
		return workers;
	}

	public static void setWorkers(int workers) {
		if (workers < 0) workers = 0;
		Player.workers = workers;
		// call function update worker
	}

	public static int getConstructionTools() {
		return constructionTools;
	}

	public static void setConstructionTools(int constructionTools) {
		if (constructionTools < 0) constructionTools = 0;
		Player.constructionTools = constructionTools;
		// call function update construction tools
	}
	
	

}
