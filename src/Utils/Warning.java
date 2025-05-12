package Utils;

import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.shape.Rectangle;

public class Warning {
	public static void warning(String message, Label WarningText, Rectangle WarningBox) {
        new Thread(() -> {
            Platform.runLater(() -> {
            	System.out.println(message);
                WarningText.setText(message);
                WarningBox.setVisible(true);
            });
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            Platform.runLater(() -> {
                WarningText.setText("");
                WarningBox.setVisible(false);
            });
        }).start();
    }
}
