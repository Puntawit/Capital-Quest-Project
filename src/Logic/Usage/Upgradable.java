package Logic.Usage;


import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;

public interface Upgradable {
	int getMAX_LEVEL();
	int getRequireWorker();
	void setRequireWorker(int requireWorker);
	int getRequireMoney();
	void setRequireMoney(int requireMoney);
	ImageView getImageLevel(int level);
	void setImageLevel(int level, ImageView image);
	int getCurrentLevel();
	void setCurrentLevel(int level);
	void upgrade(Label WarningLabel, Rectangle WarningBox);
}