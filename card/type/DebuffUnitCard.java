package card.type;

import card.base.UnitCard;
import player.Player;

//You CAN modify the first line
public class DebuffUnitCard extends UnitCard {	
	// attributes
	private int debuffPower ;

	// constructors
	public DebuffUnitCard(String name, String flavorText, int bloodCost, int power, int health, int debuffPower) {
		super(name , flavorText , bloodCost , power , health) ;
		setDebuffPower(debuffPower);
	}

	// methods
	@Override
	public int attackUnit(UnitCard unitCard) {
		// reduce unit card heal point with this debuff unit card's power
		// reduce unit card's power point with this debuff unit card's debuffpower
		// return real damage dealt to unit card
		// ** Don't forget to consider of this card power exceed UnitCard health **
		int dmgTaken = this.getPower() ; int debuffDmgTaken = this.getDebuffPower() ;

		// health power
		if (dmgTaken > unitCard.getHealth()) {
			dmgTaken = unitCard.getHealth() ;
			unitCard.setHealth(0);
		}
		else unitCard.setHealth( unitCard.getHealth() - dmgTaken ) ;

		// debuff power
		if ( debuffDmgTaken > unitCard.getPower() ) {
			debuffDmgTaken = unitCard.getPower() ;
			unitCard.setPower(0);
		}
		else unitCard.setPower( unitCard.getPower() - debuffDmgTaken ) ;

		// return real damage taken
		return dmgTaken ;
	}

	// getter - setter methods
	public int getDebuffPower() {
		return debuffPower;
	}

	public void setDebuffPower(int debuffPower) {
		if (debuffPower < 0) this.debuffPower = 0 ;
		else this.debuffPower = debuffPower;
	}
}
