package Logic.Assets;


import java.util.ArrayList;

import Logic.Player.Player;
import Logic.Type.RealEstateState;
import Logic.Type.RealEstateType;
import Logic.Usage.Upgradable;
import Utils.ClickSound;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;

public class BaseRealEstate {
	private RealEstateType realEstateType;
	private RealEstateState realEstateState;
	private int constructionTime;
	private int price;
	private ImageView currentImage;
	private static final Image UNDER_CONSTRUCT_IMAGE = (new Image(ClassLoader.getSystemResource("underconstruction-image.png").toString())); // from Pooh
	private ArrayList<ImageView> imageLevel;
	private Button constructuctionButton;
	private Button upgradeButton;
	private Button accelerationButton;
	
	// Constructor
	public BaseRealEstate(RealEstateType realEstateType, RealEstateState realEstateState, int constructionTime, int price,
			ImageView currentImage, Button constructuctionButton, Button upgradeButton,
			Button accelerationButton) {
		this.setRealEstateType(realEstateType);
		this.setRealEstateState(realEstateState);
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
		if (this.getRealEstateState() == RealEstateState.NOT_START) {
			this.getConstructuctionButton().setVisible(true);
			this.getUpgradeButton().setVisible(false);
			this.getAccelerationButton().setVisible(false);
			return;
		}
		else if (this.getRealEstateState() == RealEstateState.UNDER_CONSTRUCT) {
			this.getCurrentImage().setImage(UNDER_CONSTRUCT_IMAGE);;
			this.getConstructuctionButton().setVisible(false);
			this.getUpgradeButton().setVisible(false);
			this.getAccelerationButton().setVisible(true);
			return;
		}
		else if (this.getRealEstateState() == RealEstateState.MAX_LEVEL) {
			this.getConstructuctionButton().setVisible(false);
			this.getUpgradeButton().setVisible(false);
			this.getAccelerationButton().setVisible(false);
			return;			
		}
		this.getConstructuctionButton().setVisible(false);
		this.getAccelerationButton().setVisible(false);
		if ((this instanceof Upgradable) && (this.getRealEstateState() != RealEstateState.MAX_LEVEL)) {
			this.getUpgradeButton().setVisible(true);
			return;
		}
		this.getUpgradeButton().setVisible(false);
	}
	
	public void build(Label warningLabel, Rectangle warningBox) {
		if (this.getRealEstateType() == RealEstateType.HOUSE) return ;
		if (this.getRealEstateState() != RealEstateState.NOT_START) {			
			return;
		}
		if (Player.getMoney() < this.getPrice()) {
			// Call Warning method (player don't have enough money)
			ClickSound.errorClick();
			Utils.Warning.warning("player don't have enough money for "+this.getRealEstateType().toString(),warningLabel, warningBox);
			return;
		}
		Player.setMoney(Player.getMoney() - this.getPrice());
		this.setRealEstateState(RealEstateState.UNDER_CONSTRUCT);
		this.getCurrentImage().setImage(UNDER_CONSTRUCT_IMAGE);
	}
	
	public void accelerate(Label warningLabel, Rectangle warningBox) {
		if (this.getRealEstateType() == RealEstateType.HOUSE) return ;
		if (this.getRealEstateState() != RealEstateState.UNDER_CONSTRUCT) return ;
		if (Player.getConstructionTools() <= 0) {
			// Call Warning method (player don't have enough construction tools)
			ClickSound.errorClick();
			Utils.Warning.warning("player don't have enough construction tools",warningLabel, warningBox);
			return ;
		}
		ClickSound.accelerateClick();
		Player.setConstructionTools(Player.getConstructionTools() - 1);
		this.setConstructionTime(this.getConstructionTime() - 1);
		if(getConstructionTime()==0) {
			setRealEstateState(RealEstateState.FINISH_CONSTRUCT);
//			this.getCurrentImage().setImage(this.getImageLevel(2).getImage());
			this.getCurrentImage().setVisible(false);
			this.setCurrentImage(this.getImageLevel(1));
		}
	}
	
	// call after end day
	public void updateConstructionState() {
		if (this.getRealEstateState() != RealEstateState.UNDER_CONSTRUCT) return ;		
		this.setConstructionTime(this.getConstructionTime() - 1);
		if (this.getConstructionTime() == 0) {
			this.setRealEstateState(RealEstateState.FINISH_CONSTRUCT);
//			this.getCurrentImage().setImage(this.getImageLevel(1).getImage());
			this.getCurrentImage().setVisible(false);
			this.setCurrentImage(this.getImageLevel(1));
		}
	}
	
	public void updateData(BaseRealEstate other) {
		this.setRealEstateState(other.getRealEstateState());
		this.setConstructionTime(other.getConstructionTime());	
		this.getCurrentImage().setImage(other.getCurrentImage().getImage());
	}
	
	// getter and setter
	public RealEstateType getRealEstateType() {
		return realEstateType;
	}
	public void setRealEstateType(RealEstateType assetsType) {//
		this.realEstateType = assetsType;
	}
	public RealEstateState getRealEstateState() {
		return realEstateState;
	}
	public void setRealEstateState(RealEstateState assetsState) {
		this.realEstateState = assetsState;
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