package Application;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application{
	private static Stage stage;
	@Override
	public void start(Stage MainStage) throws Exception{
		// TODO Auto-generated method stub
		try {
			setStage(MainStage);
			SwitchScene("mainMenuPage.fxml");
			MainStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	private static Scene scene;
	public static void SwitchScene(String nextscene) {
		try {
			Parent root = FXMLLoader.load(Main.class.getResource(nextscene));
//			Scene scene = new Scene(root);
			scene = new Scene(root);
			stage.setScene(scene);
		} catch(IOException e) {
			e.printStackTrace();
		}
		
	}
	
	public static void main(String[] args) {
		launch(args);
	}

	public static Stage getStage() {
		return stage;
	}

	public static void setStage(Stage stage) {
		Main.stage = stage;
	}
	
	
}
