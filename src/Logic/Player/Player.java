package Logic.Player;

import java.util.HashMap;
import java.util.Map;

import Logic.Assets.InvestmentAssets;
import Logic.Item.ConstructionTools;
import Logic.Type.InvestmentType;

public class Player {
	private static int money = 2000;
	private static int workers = 0;
	private static int constructionTools = 0;
	
	// getter and setter
	public static int getMoney() {
		return money;
	}

	public static void setMoney(int money) {
		if (money < 0) money = 0;
		Player.money = money;
		System.out.println(money);
	}

	public static int getWorkers() {
		return workers;
	}

	public static void setWorkers(int workers) {
		if (workers < 0) workers = 0;
		Player.workers = workers;
	}

	public static int getConstructionTools() {
		return constructionTools;
	}

	public static void setConstructionTools(int constructionTools) {
		if (constructionTools < 0) constructionTools = 0;
		Player.constructionTools = constructionTools;
	}
	
	

}
