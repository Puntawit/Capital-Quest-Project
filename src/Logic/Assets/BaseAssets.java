package Logic.Assets;


import java.util.ArrayList;

import Logic.Player.Player;
import Logic.Type.AssetsState;
import Logic.Type.AssetsType;
import Logic.Usage.Upgradable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;

public class BaseAssets {
	private AssetsType assetsType;
	private AssetsState assetsState;
	private int constructionTime;
	private int price;
	private ImageView currentImage;
	private final Image UNDER_CONSTRUCT_IMAGE = (new Image(ClassLoader.getSystemResource("underconstruction-image.png").toString())); // from Pooh
	private ArrayList<ImageView> imageLevel;
	private Button constructuctionButton;
	private Button upgradeButton;
	private Button accelerationButton;
	
	// Constructor
	public BaseAssets(AssetsType assetsType, AssetsState assetsState, int constructionTime, int price,
			ImageView currentImage, Button constructuctionButton, Button upgradeButton,
			Button accelerationButton) {
		this.setAssetsType(assetsType);
		this.setAssetsState(assetsState);
		this.setConstructionTime(constructionTime);
		this.setPrice(price);
		this.setCurrentImage(currentImage);
		this.setConstructuctionButton(constructuctionButton);
		this.setUpgradeButton(upgradeButton);
		this.setAccelerationButton(accelerationButton);
		this.imageLevel = new ArrayList<ImageView>();
	}
	
	public void render() {
		this.getCurrentImage().setVisible(true);
		if (this.getAssetsState() == AssetsState.UN_CONSTRUCT) {
			this.getConstructuctionButton().setVisible(true);
			this.getUpgradeButton().setVisible(false);
			this.getAccelerationButton().setVisible(false);
			return;
		}
		else if (this.getAssetsState() == AssetsState.UNDER_CONSTRUCT) {
			this.getCurrentImage().setImage(UNDER_CONSTRUCT_IMAGE);;
			this.getConstructuctionButton().setVisible(false);
			this.getUpgradeButton().setVisible(false);
			this.getAccelerationButton().setVisible(true);
			return;
		}
		this.getConstructuctionButton().setVisible(false);
		this.getAccelerationButton().setVisible(false);
		if ((this instanceof Upgradable) && (this.getAssetsState() != AssetsState.MAX_LEVEL_UPGRADE)) {
			this.getUpgradeButton().setVisible(true);
			return;
		}
		this.getUpgradeButton().setVisible(false);
	}
	
	public void build(Label warningLabel, Rectangle warningBox) {
		if (this.getAssetsType() == AssetsType.HOUSE) return ;
		if (this.getAssetsState() != AssetsState.UN_CONSTRUCT) {			
			return;
		}
		if (Player.getMoney() < this.getPrice()) {
			// Call Warning method (player don't have enough money)
			Utils.Warning.warning("player don't have enough money",warningLabel, warningBox);
			return;
		}
		Player.setMoney(Player.getMoney() - this.getPrice());
		this.setAssetsState(AssetsState.UNDER_CONSTRUCT);
		this.getCurrentImage().setImage(UNDER_CONSTRUCT_IMAGE);
		
	}
	
	public void accelerate(Label WarningLabel, Rectangle WarningBox) {
		if (this.getAssetsType() == AssetsType.HOUSE) return ;
		if (this.getAssetsState() != AssetsState.UNDER_CONSTRUCT) return ;
		if (Player.getConstructionTools() <= 0) {
			// Call Warning method (player don't have enough construction tools)
			Utils.Warning.warning("player don't have enough construction tools",WarningLabel, WarningBox);
			return ;
		}
		Player.setConstructionTools(Player.getConstructionTools() - 1);
		this.setConstructionTime(this.getConstructionTime() - 1);
		if(getConstructionTime()==0) {
			setAssetsState(AssetsState.FINISH_CONSTRUCT);
//			this.getCurrentImage().setImage(this.getImageLevel(2).getImage());
			this.getCurrentImage().setVisible(false);
			this.setCurrentImage(this.getImageLevel(1));
		}
	}
	
	// call after end day
	public void updateConstructionState() {
		if (this.getAssetsState() != AssetsState.UNDER_CONSTRUCT) return ;		
		this.setConstructionTime(this.getConstructionTime() - 1);
		if (this.getConstructionTime() == 0) {
			this.setAssetsState(AssetsState.FINISH_CONSTRUCT);
//			this.getCurrentImage().setImage(this.getImageLevel(1).getImage());
			this.getCurrentImage().setVisible(false);
			this.setCurrentImage(this.getImageLevel(1));
		}
	}
	
	public void updateData(BaseAssets other) {
		this.setAssetsState(other.getAssetsState());
		this.setConstructionTime(other.getConstructionTime());	
		this.getCurrentImage().setImage(other.getCurrentImage().getImage());
	}
	
	// getter and setter
	public AssetsType getAssetsType() {
		return assetsType;
	}
	public void setAssetsType(AssetsType assetsType) {
		this.assetsType = assetsType;
	}
	public AssetsState getAssetsState() {
		return assetsState;
	}
	public void setAssetsState(AssetsState assetsState) {
		this.assetsState = assetsState;
	}
	public int getConstructionTime() {
		return constructionTime;
	}
	public void setConstructionTime(int constructionTime) {
		if (constructionTime < 0) constructionTime = 0;
		this.constructionTime = constructionTime;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		if (price < 0) price = 0;
		this.price = price;
	}
	public ImageView getCurrentImage() {
		return currentImage;
	}
	public void setCurrentImage(ImageView currentImage) {
		if (currentImage == null) return;
		this.currentImage = currentImage;
	}
	
	public Button getConstructuctionButton() {
		return constructuctionButton;
	}
	public void setConstructuctionButton(Button constructuctionButton) {
		this.constructuctionButton = constructuctionButton;
	}
	public Button getUpgradeButton() {
		return upgradeButton;
	}
	public void setUpgradeButton(Button upgradeButton) {
		this.upgradeButton = upgradeButton;
	}
	public Button getAccelerationButton() {
		return accelerationButton;
	}
	public void setAccelerationButton(Button accelerationButton) {
		this.accelerationButton = accelerationButton;
	}

	public ImageView getImageLevel(int level) {
		if (level < 1 || level > this.imageLevel.size()) return null;
		return this.imageLevel.get(level - 1);
	}

	public void setImageLevel(int level ,ImageView image) {
		if (level < 1 || level > this.imageLevel.size()) return;
		this.imageLevel.set(level - 1, image);
	}
	
	public void addImageLevel(ImageView image) {
		this.imageLevel.add(image);
	}
}