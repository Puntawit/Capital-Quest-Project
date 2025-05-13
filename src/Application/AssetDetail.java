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
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.ResourceBundle;

import Utils.ClickSound;

public class AssetDetail implements Initializable{
	@FXML private ListView<String> assetList;
	@FXML private ImageView assetImage;
	@FXML private Label assetTitle, prop1Label, prop2Label, prop3Label, prop4Label, prop5Label, prop6Label, prop7Label;
	@FXML private AnchorPane detailPane;
	// Simple data structure (could come from a model or JSON)
	private static class AssetInfo {
		String title, img;
		String p1, p2, p3, p4, p5, p6, p7;
		AssetInfo(String title, String img, String... props) {
		this.title = title; this.img = img;
			p1 = props.length > 0 ? props[0] : "";
			p2 = props.length > 1 ? props[1] : "";
			p3 = props.length > 2 ? props[2] : "";
			p4 = props.length > 3 ? props[3] : "";
			p5 = props.length > 4 ? props[4] : "";
			p6 = props.length > 5 ? props[5] : "";
			p7 = props.length > 6 ? props[6] : "";
		}
	}
	
	private Map<String, AssetInfo> infoMap = new LinkedHashMap<>();
	@Override
	public void initialize(URL url, ResourceBundle rb) {
	// ------- Fill data -------
		infoMap.put("Factory",new AssetInfo("Factory", "factory-level-3.png","lv1 Price: 2,000", "Construction: 4 days","Daily Income: 1,000", "lv2 Price: 5,000 Worker: 20","Lv2 Daily Income: 3,000","lv3 Price: 15,000 Worker: 40","Lv3 Daily Income: 7,500"));
		infoMap.put("House",new AssetInfo("House", "house-level-3.png","lv2 Cost: 1,500 Worker: 10", "lv2 Daily Worker: 5","lv3 Cost: 5,000 Worker: 30","lv3 Daily Worker: 10"));
		infoMap.put("Market",new AssetInfo("Market", "market.png","Price: 30,000", "Construction: 5 days","Daily Income: 8000"));		
		infoMap.put("Sanctuary",new AssetInfo("Sanctuary", "sanctuary.png",	"Price: 45,000", "Construction: 7 days","Income ×1.5"));
		infoMap.put("Gold",	new AssetInfo("Gold", "gold.png","Price/unit: 5,000", "Daily Compound: 3%"));	
		infoMap.put("Stock",new AssetInfo("Stock", "stock.png","Price/unit: 15,000", "Daily Compound: 10%"));
		infoMap.put("Cryptocurrency",new AssetInfo("Cryptocurrency", "bitcoin.png","Price/unit: 30,000", "Daily Compound: 15%"));
	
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
		prop5Label.setText(a.p5);
		prop6Label.setText(a.p6);
		prop7Label.setText(a.p7);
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