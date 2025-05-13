package Logic.Assets;



import Logic.GameController.GameController;
import Logic.Type.AssetsState;
import Logic.Type.AssetsType;
import Logic.Usage.Generable;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;

public class Sanctuary extends BaseAssets implements Generable{

	public Sanctuary(Button constructuctionButton, Button upgradeButton, Button accelerationButton, ImageView imageLevel1, ImageView imageLevel2, ImageView imageLevel3, ImageView assetPosition) {
		super(AssetsType.SANCTUARY, AssetsState.UN_CONSTRUCT, 5, 1100, new ImageView(), constructuctionButton, upgradeButton,
				accelerationButton); 
		// TODO Auto-generated constructor stub
		this.addImageLevel(imageLevel1); // finishConstructionImage from Pooh
		this.setCurrentImage(assetPosition);
	}

	@Override
	public void generate() {
		// TODO Auto-generated method stub
		if (this.getAssetsState() != AssetsState.FINISH_CONSTRUCT || this.getAssetsState() != AssetsState.MAX_LEVEL_UPGRADE) return ;
				
		GameController.setCurrentDayMoney( GameController.getCurrentDayMoney() * 2);
	}

}
