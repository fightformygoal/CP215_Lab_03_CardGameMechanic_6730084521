package card.base;

import player.Player;

//You CAN modify the first line
public abstract class UnitCard extends Card  {
	// attributes
	protected String name ;
	protected String flavorText ;
	protected int bloodCost ;
	protected int power ;
	protected int health ;

	// constructors
	public UnitCard(String name, String flavorText, int bloodCost, int power, int health) {
		super(name , flavorText , bloodCost) ;
		setPower(power);
		setHealth(health) ;
	}

	// methods
	public abstract int attackUnit(UnitCard u) ;
		// Called when using this UnitCard, this, to attack another UnitCard, u.
		// This method should never be called by this class. It can only be called from subclasses.

	public int attackPlayer(Player opponent) {
		/* Hint: Use takeDamage(int) from Player class */
		// Deal damage to the opponent equal to this unit’s power then return the damage value.
		int takenDamage = this.power ;
		opponent.takeDamage(takenDamage);
		return takenDamage ;
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.getName() + "\tCost: " + this.getBloodCost() +"\t(POW: " + this.getPower() + ", HP: " + this.getHealth() + ")";
	}

	// getter - setter methods

	@Override
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String getFlavorText() {
		return flavorText;
	}

	public void setFlavorText(String flavorText) {
		this.flavorText = flavorText;
	}

	public int getPower() {
		return power;
	}

	public void setPower(int power) {
		if (power < 0) this.power = 0 ;
		else this.power = power ;
	}

	@Override
	public int getBloodCost() {
		return bloodCost;
	}

	public void setBloodCost(int bloodCost) {
		if (bloodCost < 0) this.bloodCost = 0 ;
		else this.bloodCost = bloodCost;
	}

	public int getHealth() {
		return health;
	}

	public void setHealth(int health) {
		if (health < 0) this.health = 0 ;
		else this.health = health ;
	}
}
