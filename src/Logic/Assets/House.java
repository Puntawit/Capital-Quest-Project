package Logic.Assets;

import Logic.Player.Player;
import Logic.Type.RealEstateState;
import Logic.Type.RealEstateType;
import Logic.Usage.Generable;
import Logic.Usage.Upgradable;
import Utils.ClickSound;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;

public class House extends BaseRealEstate implements Upgradable, Generable{
	
	private final int MAX_LEVEL = 3;
	private int currentLevel;
	private int requireWorker;
	private int requireMoney;
	

	public House(Button constructuctionButton, Button upgradeButton, Button accelerationButton, ImageView imageLevel1, ImageView imageLevel2, ImageView imageLevel3 , ImageView assetPosition) {
		super(RealEstateType.HOUSE, RealEstateState.FINISH_CONSTRUCT, 0, 0, imageLevel1, constructuctionButton, upgradeButton,
				accelerationButton); // level1OfHouse, constructuctionButton, upgradeButton, accelerationButton from Pooh
		// TODO Auto-generated constructor stub
		this.setCurrentLevel(1);
		this.setRequireMoney(1500);
		this.setRequireWorker(10);
		this.addImageLevel(imageLevel1);
		this.addImageLevel(imageLevel2);
		this.addImageLevel(imageLevel3);
		this.setCurrentImage(imageLevel1);
	}


	@Override
	public void generate() {
		// TODO Auto-generated method stub
		if (this.getRealEstateState() == RealEstateState.NOT_START) return ;
		if (this.getRealEstateState() == RealEstateState.UNDER_CONSTRUCT) return ;
		if (this.getCurrentLevel() == 1) {
			Player.setWorkers(Player.getWorkers() + 1);
		}
		else if (this.getCurrentLevel() == 2) {
			this.setRequireMoney(5000);
			this.setRequireWorker(30);
			Player.setWorkers(Player.getWorkers() + 5);
		}
		else if (this.getCurrentLevel() == 3) {
			Player.setWorkers(Player.getWorkers() + 10);
		}
	}

	@Override
	public void upgrade(Label WarningLabel, Rectangle WarningBox) {
		if ((this.getRealEstateState() != RealEstateState.FINISH_CONSTRUCT) || (this.getCurrentLevel() >= this.MAX_LEVEL) || (this.getCurrentLevel() < 1)) return ;
		
		if (Player.getMoney() < this.getRequireMoney() && Player.getWorkers() < this.getRequireWorker()) {
			ClickSound.errorClick();
			Utils.Warning.warning("player don't have enough money and workers",WarningLabel, WarningBox);
			return ;
		}
		else if (Player.getMoney() < this.getRequireMoney()) {
			ClickSound.errorClick();
			Utils.Warning.warning("player don't have enough money",WarningLabel, WarningBox);
			return ;
		}
		else if (Player.getWorkers() < this.getRequireWorker()) {
			ClickSound.errorClick();
			Utils.Warning.warning("player don't have enough workers",WarningLabel, WarningBox);
			return ;
		}
		ClickSound.upgradeClick();
		Player.setMoney(Player.getMoney()-this.getRequireMoney());
		Player.setWorkers(Player.getWorkers()-this.getRequireWorker());
		this.setCurrentLevel(this.getCurrentLevel() + 1);
		this.getCurrentImage().setVisible(false);
		this.setCurrentImage(this.getImageLevel(this.getCurrentLevel()));
		if(this.currentLevel==this.MAX_LEVEL) {
			this.setRealEstateState(RealEstateState.MAX_LEVEL);
			return ;
		}
	}

	@Override
	public int getMAX_LEVEL() {
		// TODO Auto-generated method stub
		return this.MAX_LEVEL;
	}


	@Override
	public int getRequireWorker() {
		// TODO Auto-generated method stub
		return this.requireWorker;
	}

	@Override
	public void setRequireWorker(int requireWorker) {
		// TODO Auto-generated method stub
		if (requireWorker < 0) requireWorker = 0;
		this.requireWorker = requireWorker;
	}

	@Override
	public int getRequireMoney() {
		// TODO Auto-generated method stub
		return this.requireMoney;
	}

	@Override
	public void setRequireMoney(int requireMoney) {
		// TODO Auto-generated method stub
		if (requireMoney < 0) requireMoney = 0;
		this.requireMoney = requireMoney;
	}


	@Override
	public int getCurrentLevel() {
		// TODO Auto-generated method stub
		return this.currentLevel;
	}

	@Override
	public void setCurrentLevel(int level) {
		// TODO Auto-generated method stub
		if (level > this.getMAX_LEVEL()) level = this.getMAX_LEVEL();
		else if (level < 0) level = 0;
		this.currentLevel = level;
	}

	@Override
	public void updateData(BaseRealEstate other) {
		super.updateData(other);
		if(!(other instanceof House)) return ;
		this.setCurrentLevel(((House) other).getCurrentLevel());
		this.getCurrentImage().setVisible(false);
		this.setCurrentImage(this.getImageLevel(this.getCurrentLevel()));
	}

}
