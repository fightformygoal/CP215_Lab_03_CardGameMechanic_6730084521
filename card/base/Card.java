package card.base;

//You CAN modify the first line
public abstract class Card implements Cloneable {
	// attributes
	private String name ;
	private String flavorText ;
	private int bloodCost ;

	/// You can modify code below ///
	public Card(String name, String flavorText, int bloodCost) {
		// Initialize data
		setName(name) ;
		setFlavorText(flavorText);
		setBloodCost(bloodCost);
	}
		
	public abstract String toString();
		// This method should never be called from this class, it can only be called from subclasses.
	
	public String getName() {
		return this.name ;
	}

	public int getBloodCost() {
		return this.bloodCost ;
	}

	public String getFlavorText() {
		return this.flavorText ;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setFlavorText(String flavorText) {
		this.flavorText = flavorText;
	}

	public void setBloodCost(int bloodCost) {
		if (bloodCost < 0) this.bloodCost = 0 ;
		else this.bloodCost = bloodCost;
	}

	/// You can modify code above ///
	
	public boolean equals(UnitCard other) {
		return this.getName().equals(other.getName());
	}
	public Object clone()throws CloneNotSupportedException{  
		return super.clone();  
	}

	
}