package Logic.Assets;

import Logic.Player.Player;
import Logic.Type.RealEstateState;
import Logic.Type.RealEstateType;
import Logic.Usage.Generable;
import Logic.Usage.Profitable;
import Logic.Usage.Upgradable;
import Utils.ClickSound;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;

public class Factory extends BaseRealEstate implements Profitable, Upgradable, Generable{
	private int income;
	private final int MAX_LEVEL = 3;
	private int currentLevel;
	private int requireWorker;
	private int requireMoney;

	public Factory(Button constructuctionButton, Button upgradeButton, Button accelerationButton, ImageView imageLevel1, ImageView imageLevel2, ImageView imageLevel3 , ImageView assetPosition) {
		super(RealEstateType.FACTORY, RealEstateState.NOT_START, 4, 2000, new ImageView(), constructuctionButton, upgradeButton,
				accelerationButton); // constructuctionButton, upgradeButton, accelerationButton from Pooh
		// TODO Auto-generated constructor stub
		this.setIncome(1000);
		this.setCurrentLevel(0);
		this.setRequireWorker(20);
		this.setRequireMoney(2000);
		this.addImageLevel(imageLevel1); // from 
		this.addImageLevel(imageLevel2); 
		this.addImageLevel(imageLevel3); 
		this.setCurrentImage(assetPosition);
	}

	@Override
	public void generate() {
		if (this.getRealEstateState() == RealEstateState.NOT_START) return ;
		if (this.getRealEstateState() == RealEstateState.UNDER_CONSTRUCT) return ;
		if (this.getCurrentLevel() == 1) {
			Player.setConstructionTools(Player.getConstructionTools() + 1);
		}
		else if (this.getCurrentLevel() == 2) {
			this.setIncome(3000);
			this.setRequireWorker(50);
			this.setRequireMoney(15000);
			Player.setConstructionTools(Player.getConstructionTools() + 2);
		}
		if (this.getCurrentLevel() == 3) {
			this.setIncome(7500);
			Player.setConstructionTools(Player.getConstructionTools() + 3);
		}
	}

	@Override
	public int getMAX_LEVEL() {
		return this.MAX_LEVEL;
	}

	@Override
	public int getRequireWorker() {
		return this.requireWorker;
	}

	@Override
	public void setRequireWorker(int requireWorker) {
		if (requireWorker < 0) requireWorker = 0;
		this.requireWorker = requireWorker;
	}

	@Override
	public int getRequireMoney() {
		return this.requireMoney;
	}

	@Override
	public void setRequireMoney(int requireMoney) {
		// TODO Auto-generated method stub
		if (requireMoney < 0) requireMoney = 0;
		this.requireMoney = requireMoney;
	}

	@Override
	public void upgrade(Label WarningLabel, Rectangle WarningBox) {
		if ((this.getRealEstateState() != RealEstateState.FINISH_CONSTRUCT) || (this.getCurrentLevel() >= this.MAX_LEVEL) || (this.getCurrentLevel() < 0)) return ;
		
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
	public void accelerate(Label warningLabel, Rectangle warningBox) {
		super.accelerate(warningLabel, warningBox);
//		ClickSound.accelerateClick();
		if(getConstructionTime()==0) {
			this.setCurrentLevel(getCurrentLevel()+1);
		}
	}
	
	@Override
	public void updateConstructionState() {
		if (this.getRealEstateState() != RealEstateState.UNDER_CONSTRUCT) return ;		
		this.setConstructionTime(this.getConstructionTime() - 1);
		if (this.getConstructionTime() == 0) {
			this.setRealEstateState(RealEstateState.FINISH_CONSTRUCT);
//			this.getCurrentImage().setImage(this.getImageLevel(1).getImage());
			this.setCurrentLevel(1);
			this.getCurrentImage().setVisible(false);
			this.setCurrentImage(this.getImageLevel(1));
		}
	}

	@Override
	public int getIncome() {
		// TODO Auto-generated method stub
		return this.income;
	}

	@Override
	public void setIncome(int income) {
		// TODO Auto-generated method stub
		if (income < 0) income = 0;
		this.income = income;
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
	public void giveIncome() {
		// TODO Auto-generated method stub
		if(this.getRealEstateState() == RealEstateState.FINISH_CONSTRUCT || this.getRealEstateState() == RealEstateState.MAX_LEVEL) Player.setMoney(Player.getMoney() + this.getIncome());
	}
	
	@Override
	public void updateData(BaseRealEstate other) {
		super.updateData(other);
		if(!(other instanceof Factory)) return ;
		this.setCurrentLevel(((Factory) other).getCurrentLevel());
		System.out.println(this.getCurrentLevel());
		if(this.getCurrentLevel()!=0) {			
			this.getCurrentImage().setVisible(false);
			this.setCurrentImage(this.getImageLevel(((Factory) other).getCurrentLevel()));
		}
	}


}
