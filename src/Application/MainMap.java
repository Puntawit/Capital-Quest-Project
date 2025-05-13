package Application;

import java.io.IOException;
import java.io.InputStream;

import Logic.Assets.BaseAssets;
import Logic.GameController.GameController;
import Logic.Player.Player;
import Logic.Type.AssetsState;
import Logic.Type.AssetsType;
import Logic.Usage.Upgradable;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class MainMap {
	// Button
	@FXML private Button upgradehousebutton;
	@FXML private Button acceleratehousebutton;
	@FXML private Button constructfactorybutton;
	@FXML private Button upgradefactorybutton;
	@FXML private Button acceleratefactorybutton;
	@FXML private Button constructmarketbutton;
	@FXML private Button acceleratemarketbutton;
	@FXML private Button constructSanctuarybutton;
	@FXML private Button accelerateSanctuarybutton;
	
	// Label
	@FXML private Label moneyLabel;
	@FXML private Label workerLabel;
	@FXML private Label toolLabel;
	@FXML private Label dayLabel;
	@FXML private Label warningLabel;
	
	@FXML private Rectangle warningBox;
	
	@FXML private ImageView factoryPosition;
	@FXML private ImageView lv1Factory;
	@FXML private ImageView lv2Factory;
	@FXML private ImageView lv3Factory;

	@FXML private ImageView housePosition;
	@FXML private ImageView lv1House;
	@FXML private ImageView lv2House;
	@FXML private ImageView lv3House;
	
	@FXML private ImageView marketPosition;
	@FXML private ImageView market;
	@FXML private ImageView sanctuaryPosition;
	@FXML private ImageView sanctuary;
	
	private static boolean alreadyInit = false;

    @FXML
    public void initialize() {
    	warningBox.setVisible(false);
    	warningLabel.setText("");
    	if(!alreadyInit) {
    		GameController.initAssets(AssetsType.FACTORY, constructfactorybutton, upgradefactorybutton, acceleratefactorybutton, lv1Factory, lv2Factory, lv3Factory, factoryPosition);
    		GameController.initAssets(AssetsType.HOUSE, new Button(), upgradehousebutton, acceleratehousebutton, lv1House, lv2House, lv3House, housePosition);
	    	GameController.initAssets(AssetsType.MARKET, constructmarketbutton, new Button(), acceleratemarketbutton, market, market, market, marketPosition);
	    	GameController.initAssets(AssetsType.SANCTUARY, constructSanctuarybutton, new Button(), accelerateSanctuarybutton, sanctuary, sanctuary, sanctuary, sanctuaryPosition);    		
    		construct(GameController.getAssets().get(AssetsType.HOUSE));
    		alreadyInit = true;
    	}
    	else {
    		GameController.updateAssets(AssetsType.FACTORY, constructfactorybutton, upgradefactorybutton, acceleratefactorybutton, lv1Factory, lv2Factory, lv3Factory, factoryPosition);
    		GameController.updateAssets(AssetsType.HOUSE, new Button(), upgradehousebutton, acceleratehousebutton, lv1House, lv2House, lv3House, housePosition);
    		GameController.updateAssets(AssetsType.MARKET, constructmarketbutton, new Button(), acceleratemarketbutton, market, market, market, marketPosition);
    		GameController.updateAssets(AssetsType.SANCTUARY, constructSanctuarybutton, new Button(), accelerateSanctuarybutton, sanctuary, sanctuary, sanctuary, sanctuaryPosition);    		    		    		
    	}
    	initButton();
    	render();
    	updateUI();
    	updateDay();
    }
    
    public void initButton() {
    	upgradehousebutton.setOnAction(e -> upgrade(GameController.getAssets().get(AssetsType.HOUSE)));
    	upgradefactorybutton.setOnAction(e -> upgrade(GameController.getAssets().get(AssetsType.FACTORY)));
    	acceleratehousebutton.setOnAction(e -> accerlerate(GameController.getAssets().get(AssetsType.HOUSE)));
    	acceleratefactorybutton.setOnAction(e -> accerlerate(GameController.getAssets().get(AssetsType.FACTORY)));
    	acceleratemarketbutton.setOnAction(e -> accerlerate(GameController.getAssets().get(AssetsType.MARKET)));
    	accelerateSanctuarybutton.setOnAction(e -> accerlerate(GameController.getAssets().get(AssetsType.SANCTUARY)));
    	constructfactorybutton.setOnAction(e -> construct(GameController.getAssets().get(AssetsType.FACTORY)));
    	constructmarketbutton.setOnAction(e -> construct(GameController.getAssets().get(AssetsType.MARKET)));
    	constructSanctuarybutton.setOnAction(e -> construct(GameController.getAssets().get(AssetsType.SANCTUARY)));    	
    }
    
    public void upgrade(BaseAssets assets) {
    	if (assets instanceof Upgradable) {
    		((Upgradable) assets).upgrade(warningLabel, warningBox);
    		updateUI();
    		render();
    	}
    }
    
    public void render() {
    	for (BaseAssets asset : GameController.getAssets().values()) {
    		asset.render();
    	}
    }
    
    public void construct(BaseAssets assets) {
    	assets.build(warningLabel, warningBox);
    	updateUI();
    	render();
    }
    
    public void accerlerate(BaseAssets assets) {
    	assets.accelerate(warningLabel, warningBox);
    	updateUI();
    	render();
    }
    
    public void updateUI() {
    	moneyLabel.setText("Money:" + Player.getMoney());
    	workerLabel.setText("Worker:" + Player.getWorkers());
    	toolLabel.setText("Constuction tool:" + Player.getConstructionTools());
    }
    
    public void updateDay() {
    	dayLabel.setText("Day:" + GameController.getCurrentDay());
    }
    
    public void Endday() {
    	GameController.endDay();
    	
    	if (GameController.isEndGame()) {
    		// end game function
    		return ;
    	}
    	render();
    	updateDay();
    	updateUI();
    }
    
    public ImageView CreateImage(String image) {
    	return new ImageView(new Image(ClassLoader.getSystemResource(image).toString()));
    }
    
	public void SwitchSceneHandler(ActionEvent e) throws IOException {
		Button button = (Button) e.getSource();
		String ID = button.getId();
		Main.SwitchScene(ID+".fxml");
	}
	
	
}
