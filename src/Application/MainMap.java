package Application;

import java.io.IOException;
import java.io.InputStream;

import Logic.Assets.BaseAssets;
import Logic.GameController.GameController;
import Logic.Player.Player;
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
	@FXML private Label MoneyLabel;
	@FXML private Label WorkerLabel;
	@FXML private Label ToolLabel;
	@FXML private Label DayLabel;
	@FXML private Label WarningLabel;
	
	@FXML private Rectangle WarningBox;
	
	@FXML private ImageView unconstuctFactory;
	@FXML private ImageView Lv1Factory;
	@FXML private ImageView Lv2Factory;
	@FXML private ImageView Lv3Factory;
	private ImageView eiei = CreateImage("gold.png");

    @FXML
    public void initialize() {
    	WarningBox.setVisible(false);
    	WarningLabel.setText("");
//    	GameController.initAssets(AssetsType.HOUSE, new Button(), upgradehousebutton, acceleratehousebutton, eiei, eiei, eiei);
    	GameController.initAssets(AssetsType.FACTORY, constructfactorybutton, upgradefactorybutton, acceleratefactorybutton, Lv1Factory, Lv2Factory, Lv3Factory, unconstuctFactory);
//    	GameController.initAssets(AssetsType.MARKET, constructmarketbutton, new Button(), acceleratemarketbutton, null, null, null);
//    	GameController.initAssets(AssetsType.SANCTUARY, constructSanctuarybutton, new Button(), accelerateSanctuarybutton, null, null, null);

    	upgradehousebutton.setOnAction(e -> upgrade(GameController.getAssets().get(AssetsType.HOUSE)));
    	upgradefactorybutton.setOnAction(e -> upgrade(GameController.getAssets().get(AssetsType.FACTORY)));
    	
    	acceleratehousebutton.setOnAction(e -> accerlerate(GameController.getAssets().get(AssetsType.HOUSE)));
    	acceleratefactorybutton.setOnAction(e -> accerlerate(GameController.getAssets().get(AssetsType.FACTORY)));
    	acceleratemarketbutton.setOnAction(e -> accerlerate(GameController.getAssets().get(AssetsType.MARKET)));
    	accelerateSanctuarybutton.setOnAction(e -> accerlerate(GameController.getAssets().get(AssetsType.SANCTUARY)));
    	
    	constructfactorybutton.setOnAction(e -> construct(GameController.getAssets().get(AssetsType.FACTORY)));
    	constructmarketbutton.setOnAction(e -> construct(GameController.getAssets().get(AssetsType.MARKET)));
    	constructSanctuarybutton.setOnAction(e -> construct(GameController.getAssets().get(AssetsType.SANCTUARY)));
    	
    	render();
    	updateUI();
    }
    
    public void upgrade(BaseAssets assets) {
    	if (assets instanceof Upgradable) {
    		((Upgradable) assets).upgrade(WarningLabel, WarningBox);
    	}
    }
    
    public void render() {
    	for (BaseAssets asset : GameController.getAssets().values()) {
    		asset.render();
    	}
    }
    
    public void construct(BaseAssets assets) {
    	assets.build(WarningLabel, WarningBox);
    	updateUI();
    	render();
    }
    
    public void accerlerate(BaseAssets assets) {
    	assets.accelerate(WarningLabel, WarningBox);
    	updateUI();
    	render();
    }
    
    public void updateUI() {
    	MoneyLabel.setText("Money:" + Player.getMoney());
    	WorkerLabel.setText("Worker:" + Player.getWorkers());
    	ToolLabel.setText("Constuction tool:" + Player.getConstructionTools());
    }
    
    public void updateDay() {
    	DayLabel.setText("Day:" + GameController.getCurrentDay());
    }
    
    public void Endday() {
    	GameController.endDay();
    	
    	if (GameController.isEndGame()) {
    		// end game function
    		return ;
    	}
    	initialize();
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
