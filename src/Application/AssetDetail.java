package Application;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.event.ActionEvent;

import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import Utils.ClickSound;

public class AssetDetail implements Initializable{
	@FXML private ListView<String> assetList;
	@FXML private ImageView assetImage;
	@FXML private Label assetTitle, prop1Label, prop2Label, prop3Label, prop4Label;
	@FXML private AnchorPane detailPane;
	// Simple data structure (could come from a model or JSON)
	private static class AssetInfo {
		String title, img;
		String p1, p2, p3, p4;
		AssetInfo(String title, String img, String... props) {
		this.title = title; this.img = img;
			p1 = props.length > 0 ? props[0] : "";
			p2 = props.length > 1 ? props[1] : "";
			p3 = props.length > 2 ? props[2] : "";
			p4 = props.length > 3 ? props[3] : "";
		}
	}
	
	private Map<String, AssetInfo> infoMap = new HashMap<>();
	@Override
	public void initialize(URL url, ResourceBundle rb) {
	// ------- Fill data -------
		infoMap.put("Factory",new AssetInfo("Factory", "factory-level-3.png","Price: 1,500", "Construction: 6 days","Daily Income: 250", "Tool Prod: 30‐50/day"));
		infoMap.put("House",new AssetInfo("House", "house-level-3.png","Upgrade cost: 1,000", "Workers/day: 10‐20"));
		infoMap.put("Market",new AssetInfo("Market", "market.png","Price: 1,000", "Construction: 3 days","Daily Income: 200"));		
		infoMap.put("Sanctuary",new AssetInfo("Sanctuary", "sanctuary.png",	"Price: 1,100", "Construction: 5 days",	"Income ×1.25"));
		infoMap.put("Gold",	new AssetInfo("Gold", "gold.png","Price/unit: 500", "Daily Compound: 2%"));	
		infoMap.put("Stock",new AssetInfo("Stock", "stock.png","Price/unit: 1,000", "Daily Compound: 4%"));
		infoMap.put("Cryptocurrency",new AssetInfo("Cryptocurrency", "bitcoin.png","Price/unit: 700", "Daily Compound: 3%"));
	
		// ------- Populate ListView -------
		assetList.getItems().addAll(infoMap.keySet());
		assetList.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> showDetails(newVal));
//		// Auto‐select first
		assetList.getSelectionModel().selectFirst();
	}
	/** Display details in center panel */
	private void showDetails(String key) {
		if (key == null) return;
		AssetInfo a = infoMap.get(key);
		if (a == null) return;
		ClickSound.normalClick();
		assetTitle.setText(a.title);
		prop1Label.setText(a.p1);
		prop2Label.setText(a.p2);
		prop3Label.setText(a.p3);
		prop4Label.setText(a.p4);
		assetImage.setImage(CreateImage(a.img));
	}
	
	public Image CreateImage(String image) {
		return new Image(ClassLoader.getSystemResource(image).toString());
	}

    public void SwitchSceneHandler(ActionEvent e) throws IOException {
		Button button = (Button) e.getSource();
		String ID = button.getId();
		Main.SwitchScene(ID+".fxml");
	}
}