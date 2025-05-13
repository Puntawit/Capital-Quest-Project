package Utils;

import java.net.URL;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class ClickSound {
	public static void normalClick() {
        play("click_sound.wav", 0.5);
    }

    public static void errorClick() {
        play("error_sound.wav", 1);
    }

    public static void endDayClick() {
        play("next_day_sound.mp3", 0.7);
    }

    private static void play(String soundSource, double volume) {
        URL clickSound = ClassLoader.getSystemResource(soundSource);
        Media clickSoundMedia = new Media(clickSound.toString());
        MediaPlayer clickSoundPlayer = new MediaPlayer(clickSoundMedia);
        clickSoundPlayer.setVolume(volume);
        clickSoundPlayer.play();
    }
}
