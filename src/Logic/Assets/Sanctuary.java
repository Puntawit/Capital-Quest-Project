package Logic.Assets;



import Logic.GameController.GameController;
import Logic.Type.RealEstateState;
import Logic.Type.RealEstateType;
import Logic.Usage.Generable;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;

public class Sanctuary extends BaseRealEstate implements Generable{

	public Sanctuary(Button constructuctionButton, Button upgradeButton, Button accelerationButton, ImageView imageLevel1, ImageView imageLevel2, ImageView imageLevel3, ImageView assetPosition) {
		super(RealEstateType.SANCTUARY, RealEstateState.NOT_START, 5, 1100, new ImageView(), constructuctionButton, upgradeButton,
				accelerationButton); 
		// TODO Auto-generated constructor stub
		this.addImageLevel(imageLevel1); // finishConstructionImage from Pooh
		this.setCurrentImage(assetPosition);
	}

	@Override
	public void generate() {
		// TODO Auto-generated method stub
		if (this.getRealEstateState() == RealEstateState.NOT_START) return ;
		if (this.getRealEstateState() == RealEstateState.UNDER_CONSTRUCT) return ;
		GameController.setCurrentDayMoney( GameController.getCurrentDayMoney() * 2);
	}

}
