package card.type;

import card.base.SpellCard;
import card.base.UnitCard;

//You CAN modify the first line
public class BuffSpellCard extends SpellCard {
	// attributes (extends from spellCard)
	private int powerIncrease ;

	// constructors
	public BuffSpellCard(String name, String flavorText, int bloodCost, boolean isBurstSpeed, int powerIncrease) {
		super(name , flavorText , bloodCost , isBurstSpeed) ;
		setPowerIncrease(powerIncrease);
	}

	// methods
	public void castSpell(UnitCard unitCard) {
		// Increase unitCard Power by this spell’s powerIncrease value.
		unitCard.setPower( unitCard.getPower() + this.powerIncrease );
	}

	// getter - setter methods
	public int getPowerIncrease() {
		return powerIncrease;
	}
	public void setPowerIncrease(int powerIncrease) {
		if (powerIncrease < 1) this.powerIncrease = 1 ;
		else this.powerIncrease = powerIncrease ;
	}
}