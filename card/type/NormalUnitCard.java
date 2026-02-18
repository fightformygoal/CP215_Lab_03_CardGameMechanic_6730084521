package card.type;

import card.base.UnitCard;
import player.Player;

//You CAN modify the first line
public class NormalUnitCard extends UnitCard {
	// attributes
		// no need (call from parent (UnitCard)

	// constructors
	public NormalUnitCard(String name, String flavorText, int bloodCost, int power, int health) {
		super( name , flavorText , bloodCost , power , health ) ;
	}
	
	// methods
	@Override
	public int attackUnit(UnitCard unitCard) {
		// Called when using NormalUnitCard to attack another unitCard.
		// Reduce unitCard health point by this normal unit card power.
		// Return real damage dealt to this unitCard.
		int dmgTaken = this.getPower() ;
		// check condition of power exceed health
		if (dmgTaken > unitCard.getHealth()) {
			// set dmgTaken as max health then set health to 0
			dmgTaken = unitCard.getHealth() ;
			unitCard.setHealth(0);
		}
		else unitCard.setHealth( unitCard.getHealth() - dmgTaken );

		// return dmgTaken
		return dmgTaken ;
	}
}

