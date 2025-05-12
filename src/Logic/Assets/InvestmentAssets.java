package Logic.Assets;

import Logic.Player.Player;
import Logic.Type.InvestmentType;
import javafx.scene.image.ImageView;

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
	
	public void buy() {
		if (Player.getMoney() < this.getPrice()) {
			// call warning function
			return ;
		}
		this.setValue(this.getValue() + 1);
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
	
	
	public void setValue(double value) {
		if (value < 0) value = 0;
		this.value = value;
	}
	
	public void giveInvestValue() {
		 Player.setMoney(Player.getMoney() + (int) this.getValue());
	}
}
