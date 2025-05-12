package Application;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.event.ActionEvent;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class AssetDetail {

    @FXML
    private ListView<String> assetListView;

    @FXML
    private ImageView assetImageView;

    @FXML
    private Button mainPageButton;

    private final Map<String, String> assetImageMap = new HashMap<>();

    @FXML
    public void initialize() {
        // Populate asset list
        assetImageMap.put("InvestmentAssets", "/images/investment_assets.png");
        assetImageMap.put("Market", "/images/market.png");
        assetImageMap.put("Factory", "/images/factory.png");
        assetImageMap.put("House", "/images/house.png");
        assetImageMap.put("SANTUARY", "/images/santuary.png");

        assetListView.getItems().addAll(assetImageMap.keySet());

        // Listen for selection changes
        assetListView.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null && assetImageMap.containsKey(newVal)) {
                String imagePath = assetImageMap.get(newVal);
                Image image = new Image(getClass().getResourceAsStream(imagePath));
                assetImageView.setImage(image);
            }
        });
    }

    public void SwitchSceneHandler(ActionEvent e) throws IOException {
		Button button = (Button) e.getSource();
		String ID = button.getId();
		Main.SwitchScene(ID+".fxml");
	}
}