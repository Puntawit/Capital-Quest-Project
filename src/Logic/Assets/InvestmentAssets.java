package Logic.Assets;

import Logic.Player.Player;
import Logic.Type.InvestmentType;
import Utils.ClickSound;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;

public class InvestmentAssets {
	private InvestmentType invesmentType;
	private int price;
	private double compoundRate;
	private double value;
	
	public InvestmentAssets(InvestmentType invesmentType, int price, int compoundRate) {
		this.setInvesmentType(invesmentType);
		this.setPrice(price);
		this.setCompoundRate((double) compoundRate / 100);
	}
	
	public void buy(Label warningLabel,Rectangle warningBox) {
		if (Player.getMoney() < this.getPrice()) {
			// call warning functions
			ClickSound.errorClick();
			Utils.Warning.warning("player don't have enough money",warningLabel, warningBox);
			return ;
		}
		this.setValue(this.getValue() + this.getPrice());
		Player.setMoney(Player.getMoney() - this.getPrice());
	}
	
	public void compound() {
		this.setValue((this.getCompoundRate() + 1) * this.getValue() ) ;
	}
	
	// getter and setter

	public InvestmentType getInvesmentType() {
		return invesmentType;
	}

	public void setInvesmentType(InvestmentType invesmentType) {
		this.invesmentType = invesmentType;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		if (price < 0) price = 0;
		this.price = price;
	}

	public double getCompoundRate() {
		return compoundRate;
	}

	public void setCompoundRate(double compoundRate) {
		if (compoundRate < 0) compoundRate = 0;
		this.compoundRate = compoundRate;
	}
	
	public double getValue() {
		return value;
	}
	
	public String getValueString() {
		double value = getValue();
		String formatted = String.format("%.2f", value);
		return formatted;
	}
	
	
	public void setValue(double value) {
		if (value < 0) value = 0;
		this.value = value;
	}
	
	public void giveInvestValue() {
		 Player.setMoney(Player.getMoney() + (int) this.getValue());
	}
}
