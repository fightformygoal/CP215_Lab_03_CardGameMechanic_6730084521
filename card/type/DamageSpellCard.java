package card.type;

import card.base.SpellCard;
import card.base.UnitCard;

//You CAN modify the first line
public class DamageSpellCard extends SpellCard {
	// attributes (extends from SpellCard)
	private int damage ;

	// constructors
	public DamageSpellCard(String name, String flavorText, int bloodCost, boolean isBurstSpeed, int damage) {
		super(name, flavorText, bloodCost, isBurstSpeed);
		setDamage(damage) ;
	}

	// methods
	public void castSpell(UnitCard unitCard) {
		// Reduce unitCard Health point by this spell’s damage value.
		unitCard.setHealth( unitCard.getHealth() - this.damage );
	}

	// getter - setter methods
	public int getDamage() {
		return damage;
	}

	public void setDamage(int damage) {
		if (damage < 1) this.damage = 1 ;
		else this.damage = damage;
	}
}