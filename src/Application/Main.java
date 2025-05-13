package Application;

import java.io.IOException;
import java.net.URL;

import Utils.ClickSound;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;

public class Main extends Application{
	private MediaPlayer backgroundMusicPlayer;
	private static Stage stage;
	
	@Override
	public void start(Stage mainStage) throws Exception{
		URL bgmFile = ClassLoader.getSystemResource("BossaAntigua.mp3");
        Media bgm = new Media(bgmFile.toString());
        backgroundMusicPlayer = new MediaPlayer(bgm);
        backgroundMusicPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        backgroundMusicPlayer.setVolume(0.1);
        backgroundMusicPlayer.play();
		try {
			setStage(mainStage);
			Main.stage.getIcons().add(new Image(ClassLoader.getSystemResource("game-logo.png").toString()));
			mainStage.setTitle("CapitalQuest");
			mainStage.setResizable(false);
			SwitchScene("mainMenuPage.fxml");
			mainStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	public static void SwitchScene(String nextscene) {
		try {
			Parent root = FXMLLoader.load(Main.class.getResource(nextscene));
			Scene scene = new Scene(root);
			stage.setScene(scene);
		} catch(IOException e) {
			e.printStackTrace();
		}
		ClickSound.normalClick();
		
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
