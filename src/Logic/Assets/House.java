package Logic.Assets;



import Logic.Player.Player;
import Logic.Type.AssetsState;
import Logic.Type.AssetsType;
import Logic.Usage.Generable;
import Logic.Usage.Upgradable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;

public class House extends BaseAssets implements Upgradable, Generable{
	
	private final int MAX_LEVEL = 3;
	private int currentLevel;
	private int requireWorker;
	private int requireMoney;
	

	public House(Button constructuctionButton, Button upgradeButton, Button accelerationButton, ImageView imageLevel1, ImageView imageLevel2, ImageView imageLevel3) {
		super(AssetsType.HOUSE, AssetsState.FINISH_CONSTRUCT, 0, 0, imageLevel1, constructuctionButton, upgradeButton,
				accelerationButton); // level1OfHouse, constructuctionButton, upgradeButton, accelerationButton from Pooh
		// TODO Auto-generated constructor stub
		this.setCurrentLevel(1);
		this.setRequireMoney(1000);
		this.setRequireWorker(30);
		this.addImageLevel(imageLevel1); // from Pooh
		this.addImageLevel(imageLevel2); // from Pooh
		this.addImageLevel(imageLevel3); // from Pooh
	}


	@Override
	public void generate() {
		// TODO Auto-generated method stub
		if (this.getAssetsState() != AssetsState.FINISH_CONSTRUCT || this.getAssetsState() != AssetsState.MAX_LEVEL_UPGRADE) return ;
		if (this.getCurrentLevel() == 1) {
			Player.setWorkers(Player.getWorkers() + 10);
		}
		else if (this.getCurrentLevel() == 2) {
			Player.setWorkers(Player.getWorkers() + 40);
		}
		else if (this.getCurrentLevel() == 3) {
			Player.setWorkers(Player.getWorkers() + 50);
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
		else if (level < 1) level = 1;
		this.currentLevel = level;
	}


	@Override
	public void upgrade(Label WarningLabel, Rectangle WarningBox) {
		// TODO Auto-generated method stub
		if ((this.getAssetsState() != AssetsState.FINISH_CONSTRUCT) || (this.getCurrentLevel() >= this.MAX_LEVEL) || (this.getCurrentLevel() < 1)) return ;
		
		if (Player.getMoney() < this.getRequireMoney() || Player.getWorkers() < this.getRequireWorker()) {
			// Call warning from Pooh
			return ;
		}
		
		this.setCurrentLevel(this.getCurrentLevel() + 1);
		this.setCurrentImage(this.getImageLevel(this.getCurrentLevel()));
	}

}
