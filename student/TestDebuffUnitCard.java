package student;


import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import card.base.UnitCard;
import card.type.DebuffUnitCard;

public class TestDebuffUnitCard {
	DebuffUnitCard debuffUnit1;
	UnitCard debuffUnit2;
	UnitCard debuffUnit3;
	DebuffUnitCard debuffUnit4;
	DebuffUnitCard oppoUnit1;

	@BeforeEach
	void setUp() {
		debuffUnit1 = new DebuffUnitCard("Debuff1" , "Alpha" , 0 , 2 , 1, 1);
		debuffUnit2 = new DebuffUnitCard("Debuff2" , "Delta" , 2 , 1 , 3, 2);
		debuffUnit3 = new DebuffUnitCard("Debuff3" , "Omicron" , 1 , 3 , 1, 3 );
		debuffUnit4 = new DebuffUnitCard("Debuff4" , "Omicron" , -1 , -3 , -1, -1 );
		oppoUnit1 = new DebuffUnitCard("Opponent", "I'm an opponent", 0 , 5, 5,0);
        
	}
	
	@Test
	void testConstructor() {
		assertEquals("Debuff1", debuffUnit1.getName());
		assertEquals("Alpha", debuffUnit1.getFlavorText());
		assertEquals(0, debuffUnit1.getBloodCost());
		assertEquals(2, debuffUnit1.getPower());
		assertEquals(1, debuffUnit1.getHealth());
		assertEquals(1, debuffUnit1.getDebuffPower());
	}
	
	@Test
	void testConstructorNegativeValue() {
		assertEquals("Debuff4", debuffUnit4.getName());
		assertEquals("Omicron", debuffUnit4.getFlavorText());
		assertEquals(0, debuffUnit4.getBloodCost());
		assertEquals(0, debuffUnit4.getPower());
		assertEquals(0, debuffUnit4.getHealth());
		assertEquals(0, debuffUnit4.getDebuffPower());
	}

	// Fill Code Here!!!
	// 1.testSetDebuffPower
	// 2.testAttack

	@Test
	void testSetDebuffPower() {
		// case 1 : positive value
		debuffUnit1.setDebuffPower(8);
		assertEquals(8 , debuffUnit1.getDebuffPower() );

		// case 2 : negative value
		oppoUnit1.setDebuffPower(-67);
		assertEquals(0 , oppoUnit1.getDebuffPower() );
	}

	@Test
	void testAttack() {
		// Have 3 different DebuffUnitCards attack oppoUnit1, and check the
		// damage dealt value, oppoUnit1 health point and attack after each attack.

		// Step 1 : DebuffUnit1 attack oppoUnit1
			// damage dealt = power_debuffUnit1 = 2
			// opponent Health = 5 (health_opponent) - 2 (dmg) = 3
			// opponent Attack = 5 (power_opponent) - 1 (debuffPower_debuffUnit) = 4
		int damage1 = debuffUnit1.attackUnit(oppoUnit1) ;
		assertEquals(2 , damage1);
		assertEquals(3 , oppoUnit1.getHealth() );
		assertEquals(4 , oppoUnit1.getPower() );

		// Step 2 : DebuffUnit2 attack oppoUnit1
			// damage dealt = power_debuffUnit2 = 1
			// opponent Health = 3 (health_opponent) - 1 (dmg) = 2
			// opponent Attack = 4 (power_opponent) - 2 (debuffPower_debuffUnit) = 2
		int damage2 = debuffUnit2.attackUnit(oppoUnit1) ;
		assertEquals(1 , damage2);
		assertEquals(2 , oppoUnit1.getHealth() );
		assertEquals(2 , oppoUnit1.getPower() );

		// Step 3 : DebuffUnit3 attack oppoUnit1
			// damage dealt = power_debuffUnit1 = 3 -> capped at 2 (max health of opponent)
			// opponent Health = 2 (health_opponent) - 3 (dmg) = 0 (dead)
			// opponent Attack = 2 (power_opponent) - 3 (debuffPower_debuffUnit) = 0 (no more power)
		int damage3 = debuffUnit3.attackUnit(oppoUnit1) ;
		assertEquals(2 , damage3); // 3 -> capped at 2
		assertEquals(0 , oppoUnit1.getHealth() );
		assertEquals(0 , oppoUnit1.getPower() );
	}

}

