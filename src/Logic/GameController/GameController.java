package Logic.GameController;


import java.util.HashMap;
import java.util.Map;

import Logic.Assets.BaseAssets;
import Logic.Assets.Factory;
import Logic.Assets.House;
import Logic.Assets.InvestmentAssets;
import Logic.Assets.Market;
import Logic.Assets.Sanctuary;
import Logic.Item.BaseItem;
import Logic.Player.Player;
import Logic.Type.AssetsState;
import Logic.Type.AssetsType;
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

	private static Map<AssetsType, BaseAssets> assets = new HashMap<>();
	private static Map<InvestmentType, InvestmentAssets> investment = new HashMap();
	
	public static void updateAssets(AssetsType type,Button constructuctionButton, Button upgradeButton, Button accelerationButton, ImageView imageLevel1, ImageView imageLevel2, ImageView imageLevel3 , ImageView assetPosition) {
//		BaseAssets asset = new BaseAssets(type, AssetsState.UN_CONSTRUCT, 0, 0, assetPosition, constructuctionButton, upgradeButton, accelerationButton);
		if(type == AssetsType.FACTORY) {
			Factory asset = new Factory(constructuctionButton, upgradeButton, accelerationButton, imageLevel1, imageLevel2, imageLevel3, assetPosition);
			asset.setAssetsState(assets.get(type).getAssetsState());
			asset.setConstructionTime(assets.get(type).getConstructionTime());
			asset.getCurrentImage().setImage(assets.get(type).getCurrentImage().getImage());	
			if(type == AssetsType.FACTORY) {
				Factory as = (Factory) assets.get(type);
				asset.setCurrentLevel(as.getCurrentLevel());
			}
			assets.put(type, asset);
		}
		if(type == AssetsType.HOUSE) {
			House asset = new House(constructuctionButton, upgradeButton, accelerationButton, imageLevel1, imageLevel2, imageLevel3, assetPosition);
			asset.setAssetsState(assets.get(type).getAssetsState());
			asset.setConstructionTime(assets.get(type).getConstructionTime());
			asset.getCurrentImage().setImage(assets.get(type).getCurrentImage().getImage());	
			if(type == AssetsType.HOUSE) {
				House as = (House) assets.get(type);
				asset.setCurrentLevel(as.getCurrentLevel());
			}
			assets.put(type, asset);
		}
		if(type == AssetsType.SANCTUARY) {
			Sanctuary asset = new Sanctuary(constructuctionButton, upgradeButton, accelerationButton, imageLevel1, imageLevel2, imageLevel3, assetPosition);
			asset.setAssetsState(assets.get(type).getAssetsState());
			asset.setConstructionTime(assets.get(type).getConstructionTime());
			asset.getCurrentImage().setImage(assets.get(type).getCurrentImage().getImage());	
			assets.put(type, asset);
		}
		if(type == AssetsType.MARKET) {
			Market asset = new Market(constructuctionButton, upgradeButton, accelerationButton, imageLevel1, imageLevel2, imageLevel3, assetPosition);
			asset.setAssetsState(assets.get(type).getAssetsState());
			asset.setConstructionTime(assets.get(type).getConstructionTime());
			asset.getCurrentImage().setImage(assets.get(type).getCurrentImage().getImage());	
			assets.put(type, asset);
		}
	}
	
	public static void initAssets(AssetsType type,Button constructuctionButton, Button upgradeButton, Button accelerationButton, ImageView imageLevel1, ImageView imageLevel2, ImageView imageLevel3 , ImageView assetPosition) {
		if (type == AssetsType.FACTORY) {
			assets.put(type, new Factory(constructuctionButton, upgradeButton, accelerationButton, imageLevel1, imageLevel2, imageLevel3, assetPosition));
			return ;
		}
		if (type == AssetsType.HOUSE) {
			assets.put(type, new House(constructuctionButton, upgradeButton, accelerationButton, imageLevel1, imageLevel2, imageLevel3, assetPosition));
			return ;
		}
		if (type == AssetsType.MARKET) {
			assets.put(type, new Market(constructuctionButton, upgradeButton, accelerationButton, imageLevel1, imageLevel2, imageLevel3, assetPosition));
			return ;
		}
		if (type == AssetsType.SANCTUARY) {
			assets.put(type, new Sanctuary(constructuctionButton, upgradeButton, accelerationButton, imageLevel1, imageLevel2, imageLevel3, assetPosition));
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
		investment.put(InvestmentType.CRYPTOCURRENCY, new InvestmentAssets(InvestmentType.CRYPTOCURRENCY, 700, 3));
		investment.put(InvestmentType.GOLD, new InvestmentAssets(InvestmentType.GOLD, 500, 2));
		investment.put(InvestmentType.STOCK, new InvestmentAssets(InvestmentType.STOCK, 1000, 4));
	}
	
	public static void giveDayCurrentMoney() {
		Player.setMoney(Player.getMoney() + GameController.getCurrentDayMoney());
		GameController.setCurrentDayMoney(1000);
	}
	
	public static void endDay() {
		// update the state of Assets
		for (BaseAssets asset: assets.values()) {
			asset.updateConstructionState();
			// give profit and generate
			if (asset instanceof Profitable) ((Profitable) asset).giveIncome();
			if (asset instanceof Generable) ((Generable) asset).generate();
		}
		
		// update the assets
		for (InvestmentAssets invest: investment.values()) {
			invest.compound();
		}
		
		// update player's money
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

	public static Map<AssetsType, BaseAssets> getAssets() {
		return assets;
	}

	public static void setAssets(Map<AssetsType, BaseAssets> assets) {
		GameController.assets = assets;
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
