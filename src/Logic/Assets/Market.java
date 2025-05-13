package Logic.Assets;

import Logic.Player.Player;
import Logic.Type.RealEstateState;
import Logic.Type.RealEstateType;
import Logic.Usage.Profitable;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;

public class Market extends BaseRealEstate implements Profitable{
	
	private int income;
	
	public Market(Button constructuctionButton, Button upgradeButton, Button accelerationButton, ImageView imageLevel1, ImageView imageLevel2, ImageView imageLevel3 , ImageView assetPosition) {
		super(RealEstateType.MARKET, RealEstateState.NOT_START, 5, 30000, new ImageView(), constructuctionButton, upgradeButton,
				accelerationButton); // constructuctionButton, upgradeButton, accelerationButton from Pooh
		// TODO Auto-generated constructor stub
		this.setIncome(8000);
		this.addImageLevel(imageLevel1);
		this.setCurrentImage(assetPosition);
	}

	@Override
	public int getIncome() {
		// TODO Auto-generated method stub
		return income;
	}

	@Override
	public void setIncome(int income) {
		// TODO Auto-generated method stub
		if (income < 0) income = 0;
		this.income = income;
	}

	@Override
	public void giveIncome() {
		// TODO Auto-generated method stub
		if(this.getRealEstateState() == RealEstateState.FINISH_CONSTRUCT) Player.setMoney(Player.getMoney() + this.getIncome());
	}
	
}
