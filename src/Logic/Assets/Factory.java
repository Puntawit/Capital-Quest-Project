package Logic.Assets;



import Logic.Player.Player;
import Logic.Type.AssetsState;
import Logic.Type.AssetsType;
import Logic.Usage.Generable;
import Logic.Usage.Profitable;
import Logic.Usage.Upgradable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;



public class Factory extends BaseAssets implements Profitable, Upgradable, Generable{
	
	private int income;
	private final int MAX_LEVEL = 3;
	private int currentLevel;
	private int requireWorker;
	private int requireMoney;

	public Factory(Button constructuctionButton, Button upgradeButton, Button accelerationButton, ImageView imageLevel1, ImageView imageLevel2, ImageView imageLevel3 , ImageView assetPosition) {
		super(AssetsType.FACTORY, AssetsState.UN_CONSTRUCT, 8, 1500, new ImageView(), constructuctionButton, upgradeButton,
				accelerationButton); // constructuctionButton, upgradeButton, accelerationButton from Pooh
		// TODO Auto-generated constructor stub
		this.setIncome(200);
		this.setCurrentLevel(0);
		this.setRequireWorker(50);
		this.setRequireMoney(1000);
		this.addImageLevel(imageLevel1); // from 
		this.addImageLevel(imageLevel2); 
		this.addImageLevel(imageLevel3); 
		this.setCurrentImage(assetPosition);
	}

	@Override
	public void generate() {
		// TODO Auto-generated method stub
		if (this.getAssetsState() != AssetsState.FINISH_CONSTRUCT || this.getAssetsState() != AssetsState.MAX_LEVEL_UPGRADE) return ;
		if (this.getCurrentLevel() == 1) {
			Player.setConstructionTools(Player.getConstructionTools() + 30);
		}
		else if (this.getCurrentLevel() == 2) {
			Player.setConstructionTools(Player.getConstructionTools() + 40);
		}
		if (this.getCurrentLevel() == 3) {
			Player.setConstructionTools(Player.getConstructionTools() + 50);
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
	public void upgrade(Label WarningLabel, Rectangle WarningBox) {
		if ((this.getAssetsState() != AssetsState.FINISH_CONSTRUCT) || (this.getCurrentLevel() >= this.MAX_LEVEL) || (this.getCurrentLevel() < 0)) return ;
		
		if (Player.getMoney() < this.getRequireMoney() && Player.getWorkers() < this.getRequireWorker()) {
			Utils.Warning.warning("player don't have enough money and workers",WarningLabel, WarningBox);
			return ;
		}
		else if (Player.getMoney() < this.getRequireMoney()) {
			Utils.Warning.warning("player don't have enough money",WarningLabel, WarningBox);
			return ;
		}
		else if (Player.getWorkers() < this.getRequireWorker()) {
			Utils.Warning.warning("player don't have enough workers",WarningLabel, WarningBox);
			return ;
		}
		Player.setMoney(Player.getMoney()-this.getRequireMoney());
		Player.setWorkers(Player.getWorkers()-this.getRequireWorker());
		this.setCurrentLevel(this.getCurrentLevel() + 1);
		this.getCurrentImage().setVisible(false);
		this.setCurrentImage(this.getImageLevel(this.getCurrentLevel()));
		if(this.currentLevel==this.MAX_LEVEL) {
			this.setAssetsState(AssetsState.MAX_LEVEL_UPGRADE);
			return ;
		}
	}
	
	@Override
	public void accelerate(Label warningLabel, Rectangle warningBox) {
		super.accelerate(warningLabel, warningBox);
		if(getConstructionTime()==0) {
			this.setCurrentLevel(getCurrentLevel()+1);
		}
	}
	
	@Override
	public void updateConstructionState() {
		super.updateConstructionState();
		if (this.getConstructionTime() == 0) {
			this.setCurrentLevel(getCurrentLevel()+1);			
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
		Player.setMoney(Player.getMoney() + this.getIncome());
	}
	
	@Override
	public void updateData(BaseAssets other) {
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
