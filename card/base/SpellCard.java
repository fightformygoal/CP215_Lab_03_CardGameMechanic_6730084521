package card.base;

//You CAN modify the first line
public abstract class SpellCard extends Card {
	// attributes
	private String name ;
	private String flavorText ;
	private int bloodCost ;
	private boolean isBurstSpeed ;

	// constructors
	public SpellCard(String name, String flavorText, int bloodCost, boolean isBurstSpeed) {
		super(name , flavorText , bloodCost);
		setBurstSpeed(isBurstSpeed);
	}

	// methods
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return this.getName() + "\tCost: " + this.getBloodCost() +
				"\t(" + (this.getFlavorText()) + ")";
	}

	public abstract void castSpell(UnitCard unitCard) ;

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
		this.flavorText = flavorText ;
	}

	@Override
	public int getBloodCost() {
		return bloodCost;
	}

	public void setBloodCost(int bloodCost) {
		if (bloodCost < 0) this.bloodCost = 0 ;
		else this.bloodCost = bloodCost ;
	}

	public boolean isBurstSpeed() {
		return isBurstSpeed;
	}

	public void setBurstSpeed(boolean burstSpeed) {
		isBurstSpeed = burstSpeed;
	}
}
