package Logic.GameController;


import java.util.HashMap;
import java.util.Map;

import Logic.Assets.BaseRealEstate;
import Logic.Assets.Factory;
import Logic.Assets.House;
import Logic.Assets.InvestmentAssets;
import Logic.Assets.Market;
import Logic.Assets.Sanctuary;
import Logic.Item.BaseItem;
import Logic.Player.Player;
import Logic.Type.RealEstateState;
import Logic.Type.RealEstateType;
import Logic.Type.InvestmentType;
import Logic.Usage.Generable;
import Logic.Usage.Profitable;
import Logic.Usage.Upgradable;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;

public class GameController {
	private static final int END_DAY = 31;
	private static int currentDay;
	private static int currentDayMoney;
	private static boolean isEndGame;

	private static Map<RealEstateType, BaseRealEstate> realEstates = new HashMap<>();
	private static Map<InvestmentType, InvestmentAssets> investment = new HashMap();
	
	public static void updateAssets(RealEstateType type,Button constructuctionButton, Button upgradeButton, Button accelerationButton, ImageView imageLevel1, ImageView imageLevel2, ImageView imageLevel3 , ImageView assetPosition) {
		BaseRealEstate asset = null;
		switch (type) {
			case FACTORY:
				asset = new Factory(constructuctionButton, upgradeButton, accelerationButton, imageLevel1, imageLevel2, imageLevel3, assetPosition);
				break;
			case HOUSE:
				asset = new House(constructuctionButton, upgradeButton, accelerationButton, imageLevel1, imageLevel2, imageLevel3, assetPosition);
				break;
			case MARKET:
				asset = new Market(constructuctionButton, upgradeButton, accelerationButton, imageLevel1, imageLevel2, imageLevel3, assetPosition);
				break;
			case SANCTUARY:
				asset = new Sanctuary(constructuctionButton, upgradeButton, accelerationButton, imageLevel1, imageLevel2, imageLevel3, assetPosition);				
				break;
			default:
				break;
		}
		if (asset != null && realEstates.get(type) != null) {
			asset.updateData(realEstates.get(type));			
			realEstates.put(type, asset);
		}
	}
	
	public static void initAssets(RealEstateType type,Button constructuctionButton, Button upgradeButton, Button accelerationButton, ImageView imageLevel1, ImageView imageLevel2, ImageView imageLevel3 , ImageView assetPosition) {
		if (type == RealEstateType.FACTORY) {
			realEstates.put(type, new Factory(constructuctionButton, upgradeButton, accelerationButton, imageLevel1, imageLevel2, imageLevel3, assetPosition));
			return ;
		}
		if (type == RealEstateType.HOUSE) {
			realEstates.put(type, new House(constructuctionButton, upgradeButton, accelerationButton, imageLevel1, imageLevel2, imageLevel3, assetPosition));
			return ;
		}
		if (type == RealEstateType.MARKET) {
			realEstates.put(type, new Market(constructuctionButton, upgradeButton, accelerationButton, imageLevel1, imageLevel2, imageLevel3, assetPosition));
			return ;
		}
		if (type == RealEstateType.SANCTUARY) {
			realEstates.put(type, new Sanctuary(constructuctionButton, upgradeButton, accelerationButton, imageLevel1, imageLevel2, imageLevel3, assetPosition));
			return ;
		}
	}
	
	public static Map<InvestmentType, InvestmentAssets> getInvestment() {
		return investment;
	}

	public static void setInvestment(Map<InvestmentType, InvestmentAssets> investment) {
		GameController.investment = investment;
	}

	static {
		currentDay = 1;
		currentDayMoney = 1000;
		investment.put(InvestmentType.GOLD, new InvestmentAssets(InvestmentType.GOLD, 10000, 3));
		investment.put(InvestmentType.STOCK, new InvestmentAssets(InvestmentType.STOCK, 30000, 10));
		investment.put(InvestmentType.CRYPTOCURRENCY, new InvestmentAssets(InvestmentType.CRYPTOCURRENCY, 50000, 15));
	}
	
	public static void giveDayCurrentMoney() {
		Player.setMoney(Player.getMoney() + GameController.getCurrentDayMoney());
		GameController.setCurrentDayMoney(1000);
	}
	
	public static void endDay() {
		// update the state of Assets
		for (BaseRealEstate realEstate: realEstates.values()) {
			realEstate.updateConstructionState();
			// give profit and generate
			if (realEstate instanceof Profitable) ((Profitable) realEstate).giveIncome();
			if (realEstate instanceof Generable) {
				((Generable) realEstate).generate();
			}
		}
		
		// update the assets
		for (InvestmentAssets invest: investment.values()) {
			invest.compound();
		}
		
		// update player's money
		System.out.println(GameController.getCurrentDayMoney());
		GameController.giveDayCurrentMoney();
		GameController.setCurrentDay(GameController.getCurrentDay() + 1);
		
		if (GameController.getCurrentDay() >= GameController.getEND_DAY()) {
			// update todays money
			GameController.setEndGame(true);
			// convert investment value to money
			for (InvestmentAssets invest: investment.values()) {
				invest.giveInvestValue();
			}
		}
	}

	public static int getCurrentDay() {
		return currentDay;
	}

	public static void setCurrentDay(int currentDay) {
		GameController.currentDay = currentDay;
	}

	public static int getCurrentDayMoney() {
		return currentDayMoney;
	}

	public static void setCurrentDayMoney(int currentDayMoney) {
		GameController.currentDayMoney = currentDayMoney;
	}

	public static Map<RealEstateType, BaseRealEstate> getRealEstates() {
		return realEstates;
	}

	public static void setRealEstates(Map<RealEstateType, BaseRealEstate> assets) {
		GameController.realEstates = assets;
	}

	public static InvestmentAssets getInvestment(InvestmentType investmentType) {
		return investment.get(investmentType);
	}
	
	public static int getEND_DAY() {
		return END_DAY;
	}
	
	public static boolean isEndGame() {
		return isEndGame;
	}
	
	public static void setEndGame(boolean isEndGame) {
		GameController.isEndGame = isEndGame;
	}
}
