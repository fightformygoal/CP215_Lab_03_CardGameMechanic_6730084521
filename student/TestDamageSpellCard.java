package student;


import org.junit.jupiter.api.BeforeEach;

import card.base.SpellCard;
import card.type.DamageSpellCard;
import card.type.NormalUnitCard;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestDamageSpellCard {
	NormalUnitCard unit;

	SpellCard spell0 = new DamageSpellCard("DSpell0" , "-1" , 1,true,1);
	DamageSpellCard spell1 = new DamageSpellCard("DSpell1" , "-1" , 1,true,1);
	DamageSpellCard spell2 = new DamageSpellCard("DSpell2" , "-2" , 1,true,2);
	DamageSpellCard spell3 = new DamageSpellCard("DSpell3" , "-3" , 2,false,3);
	DamageSpellCard spellN = new DamageSpellCard("DSpellN" , "XX" , -2,false, -1);
	
	@BeforeEach
	public void setUp() {
		unit = new NormalUnitCard("Tanky Unit" , "I'm a tanky unit" , 0 , 2 , 10);
	}
	
	//Fill Code Here!!!
	// 1.testConstructor
	// 2. testSetDamage
	// 3.testCastSpell
	@Test
	void testConstructor() {
		// case 1 : spell2
		assertEquals("DSpell2" , spell2.getName()) ;
		assertEquals("-2" , spell2.getFlavorText()) ;
		assertEquals(1 , spell2.getBloodCost()) ;
		assertEquals(true , spell2.isBurstSpeed()) ;
		assertEquals(2 , spell2.getDamage()) ;

		// case 2 : spellN
		assertEquals("DSpellN" , spellN.getName()) ;
		assertEquals("XX" , spellN.getFlavorText()) ;
		assertEquals(0 , spellN.getBloodCost()) ;
		assertEquals(false , spellN.isBurstSpeed()) ;
		assertEquals(1 , spellN.getDamage()) ; // -1 -> set to 1
	}

	@Test
	void testSetDamage() {
		spell2.setDamage(67);
		assertEquals(67 , spell2.getDamage());

		spellN.setDamage(-67);
		assertEquals(1 , spellN.getDamage()); // set negative damage as 1
	}

	@Test
	void testCaseSpell() {
		// Have 3 different DamageSpellCards deal damage to unit. And check the
		// unit’s health point after each cast.

		spell1.castSpell(unit);
		assertEquals(9 , unit.getHealth()); // 10 - 1 = 9

		spell2.castSpell(unit);
		assertEquals(7 , unit.getHealth()); // 9 - 2 = 7

		spell3.castSpell(unit);
		assertEquals(4 , unit.getHealth()); // 7 - 3 = 4

	}
}


