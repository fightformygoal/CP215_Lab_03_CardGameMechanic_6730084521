package card.type;

import card.base.UnitCard;
import player.Player;

//You CAN modify the first line
public class LeaderUnitCard extends UnitCard {
	// attributes (extends from UnitCard)
	private int buffPower ;
	private int buffHealth ;

	// constructors
	public LeaderUnitCard(String name, String flavorText, int bloodCost, int power, int health, int buffPower, int buffHealth) {
		super(name , flavorText , bloodCost , power , health);
		setBuffPower(buffPower);
		setBuffHealth(buffHealth);
	}

	// methods
	@Override
	public int attackUnit(UnitCard unitCard) {
		// Reduce unitCard health point by this leader unit card power.
		// Return real damage dealt to this unitCard.
		int dmgTaken = this.getPower() ;
		if (dmgTaken > unitCard.getHealth()) {
			// set dmgTaken to max health and set unitCard hp to 0
			dmgTaken = unitCard.getHealth() ;
			unitCard.setHealth(0);
		}
		else unitCard.setHealth( unitCard.getHealth() - dmgTaken );
		return dmgTaken ;
	}

	public void buffUnit(UnitCard[] alliesCard) {
		// Increase the power and health of every unit in alliesCard according to buffPower and buffHealth
		if (alliesCard == null) return ;
		// In case of array is not null
		for (int pos = 0 ; pos < alliesCard.length ; pos++) {
			UnitCard eachCard = alliesCard[pos] ;
			eachCard.setHealth( eachCard.getHealth() + buffHealth );
			eachCard.setPower( eachCard.getPower() + buffPower );
		}
	}
	@Override
	public String toString() {
		return super.getName() + " (POW: " + super.getPower() + ", HP: " + super.getHealth() + 
				" | POW Inc: "+ this.getBuffPower() + ", HP Inc: " + this.getBuffHealth() + ")";
	}

	// Getter - setter
	public int getBuffPower() {
		return buffPower;
	}

	public void setBuffPower(int buffPower) {
		// check if buffPower is negative , set to 0 instead
		if (buffPower < 0) this.buffPower = 0 ;
		else this.buffPower = buffPower;
	}

	public int getBuffHealth() {
		return buffHealth;
	}

	public void setBuffHealth(int buffHealth) {
		// check if buffPower is negative , set to 0 instead
		if (buffHealth < 0) this.buffHealth = 0 ;
		else this.buffHealth = buffHealth;
	}
}