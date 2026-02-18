package card.type;

import card.base.UnitCard;
import player.Player;

//You CAN modify the first line
public class VenomUnitCard extends UnitCard {
	// no need attributes (used from UnitCard paren class)

	// constructors
	public VenomUnitCard(String name, String flavorText, int bloodCost, int power, int health) {
		super(name , flavorText , bloodCost , power , health) ;
	}

	// methods
	@Override
	public int attackUnit(UnitCard unitCard) {
		// Reduce unitCard health point to 0
		int dmgTaken = unitCard.getHealth() ;
		unitCard.setHealth(0);
		// Return real damage dealt to this unitCard
		return dmgTaken ;
			// ** Note : Damage should be equal to unitCard’s health before taking damage **
	}

	public int dead(Player player) {
		// player take damage equal to venom's unit card power
		// Hint : use takeDamege(int) from Player class
		int dmgTaken = this.getPower() ;
		player.takeDamage( dmgTaken ) ;
		return dmgTaken ;
	}
	
}
