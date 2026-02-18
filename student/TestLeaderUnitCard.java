package student;



import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import card.base.UnitCard;
import card.type.LeaderUnitCard;

public class TestLeaderUnitCard {
	LeaderUnitCard leaderUnit1;
	UnitCard leaderUnit2;
	LeaderUnitCard leaderUnit3;
	LeaderUnitCard oppoUnit1;
	LeaderUnitCard nUnit1;
	LeaderUnitCard nUnit2;
	LeaderUnitCard nUnit3;
	UnitCard[] unitList;
	
	@BeforeEach
	void setUp() {
		leaderUnit1 = new LeaderUnitCard("Leader" , "He's a Leader" , 2 , 3 , 2 , 3 , 2);
		leaderUnit2 = new LeaderUnitCard("Boss" , "Worse version of Leader" , 4 , 1 , 4 , 1 , 2);
		leaderUnit3 = new LeaderUnitCard("Leader" , "He's a Leader" , -1 , -3 , -2 ,-3 , -2);
		oppoUnit1 = new LeaderUnitCard("Opponent", "I'm an opponent", 0 , 1, 5,0,0);
		nUnit1 = new LeaderUnitCard("Unit1", "1", 0 , 1, 2,0,0);
		nUnit2 = new LeaderUnitCard("Unit2", "2", 0 , 3, 1,0,0);
		nUnit3 = new LeaderUnitCard("Unit3", "3", 0 , 2, 4,0,0);
		unitList = new UnitCard[]{nUnit1,nUnit2,nUnit3};
	}
	
	@Test
	void testConstructor() {
		
		assertEquals("Leader", leaderUnit1.getName());
		assertEquals("He's a Leader", leaderUnit1.getFlavorText());
		assertEquals(2, leaderUnit1.getBloodCost());
		assertEquals(3, leaderUnit1.getPower());
		assertEquals(2, leaderUnit1.getHealth());
		assertEquals(3, leaderUnit1.getBuffPower());
		assertEquals(2, leaderUnit1.getBuffHealth());

	}
	
	@Test
	void testConstructorNegativeValue() {
		
		assertEquals("Leader", leaderUnit3.getName());
		assertEquals("He's a Leader", leaderUnit3.getFlavorText());
		assertEquals(0, leaderUnit3.getBloodCost());
		assertEquals(0, leaderUnit3.getPower());
		assertEquals(0, leaderUnit3.getHealth());
		assertEquals(0, leaderUnit3.getBuffPower());
		assertEquals(0, leaderUnit3.getBuffHealth());

	}
	
	@Test
	void testSetBuffPower(){
		leaderUnit1.setBuffPower(5);
		assertEquals(5,leaderUnit1.getBuffPower());
		leaderUnit1.setBuffPower(-1);
		assertEquals(0,leaderUnit1.getBuffPower());
		
	}
	
	//Fill Code Here!!!
	// 1.testSetBuffHealth
	// 2.testAttack (Must test a case of oppoUnit1 take damage exceed its health, not including this case will only give you half a score)
	// 3.testBuffUnit

	@Test
	void testSetBuffHealth() {
		// Test if setBuffHealth works correctly, especially when given an out of range value.
		leaderUnit1.setBuffHealth(4);
		assertEquals(4 , leaderUnit1.getBuffHealth());
		leaderUnit3.setBuffHealth(-67);
		assertEquals(0 , leaderUnit3.getBuffHealth());
	}

	@Test
	void testAttack() {
		// Have 2 different LeaderUnitCards attack oppoUnit1 total of 3 or more
		//	times, and check the damage dealt value, and oppoUnit1 health point
		//	after each attack. (You must test a case of oppoUnit1 take damage
		//	exceed its health, not including this case will only give you half a score)

		// Step 1 : LeaderUnit1 attack oppoUnit1
			// damage dealt = power_leaderUnit1 = 3
			// opponent Health = 5 (health_opponent) - 3 (dmg) = 2
		int damage1 = leaderUnit1.attackUnit(oppoUnit1) ;
		assertEquals(3 , damage1);
		assertEquals(2 , oppoUnit1.getHealth());

		// Step 2 : LeaderUnit2 attack oppoUnit1
			// suppose health = 10 (set health to 10)
			// damage dealt = power_leaderUnit2 = 1
			// opponent Health = 10 (health_opponent) - 1 (dmg) = 9
		oppoUnit1.setHealth(10);
		assertEquals(10 , oppoUnit1.getHealth());

		int damage2 = leaderUnit2.attackUnit(oppoUnit1) ;
		assertEquals(1 , damage2);
		assertEquals(9 , oppoUnit1.getHealth());

		// Step 3 : LeaderUnit3 attack oppoUnit1
			// suppose health = 67 (set health to 67)
			// suppose LeaderUnit3 attack is 76 (more than oppoUnit1's health)
			// damage dealt = power_LeaderUnit3 = 67 (max health of oppoUnit1's health)
			// opponent Health = -9 -> 0 (dead)
		oppoUnit1.setHealth(67);
		assertEquals(67 , oppoUnit1.getHealth());

		leaderUnit3.setPower(76);
		assertEquals(76, leaderUnit3.getPower());

		int damage3 = leaderUnit3.attackUnit(oppoUnit1) ;
		assertEquals(67 , damage3);
		assertEquals(0 , oppoUnit1.getHealth());
	}

	@Test
	void testBuffUnit() {
		// Have 2 different LeaderUnitCards buff a unit in unitList. And check each
		// unit’s power and health point after each buff.

		// Step 1 : LeaderUnit1 buff all unit in unitList
			// nUnit1's Power = 1 + 3 (LeaderUnit1_buffPower) = 4
			// nUnit1's Health = 2 + 2 (LeaderUnit1_buffHealth) = 4
			// nUnit2's Power = 3 + 3 (LeaderUnit1_buffPower) = 6
			// nUnit2's Health = 1 + 2 (LeaderUnit1_buffHealth) = 3
			// nUnit3's Power = 2 + 3 (LeaderUnit1_buffPower) = 5
			// nUnit3's Health = 4 + 2 (LeaderUnit1_buffHealth) = 6

		leaderUnit1.buffUnit(unitList); // add power & health on every unit in unitCard (array)
		assertEquals( 4 , nUnit1.getPower() );
		assertEquals( 4 , nUnit1.getHealth() );
		assertEquals( 6 , nUnit2.getPower() );
		assertEquals( 3 , nUnit2.getHealth() );
		assertEquals( 5 , nUnit3.getPower() );
		assertEquals( 6 , nUnit3.getHealth() );

		// Step 1 : LeaderUnit3 buff all unit in unitList
			// nUnit1's Power = 4 + 0 (LeaderUnit3_buffPower) = 4
			// nUnit1's Health = 4 + 0 (LeaderUnit3_buffHealth) = 4
			// nUnit2's Power = 6 + 0 (LeaderUnit3_buffPower) = 6
			// nUnit2's Health = 3 + 0 (LeaderUnit3_buffHealth) = 3
			// nUnit3's Power = 5 + 0 (LeaderUnit3_buffPower) = 5
			// nUnit3's Health = 6 + 0 (LeaderUnit3_buffHealth) = 6
		leaderUnit3.buffUnit(unitList);
		assertEquals( 4 , nUnit1.getPower() );
		assertEquals( 4 , nUnit1.getHealth() );
		assertEquals( 6 , nUnit2.getPower() );
		assertEquals( 3 , nUnit2.getHealth() );
		assertEquals( 5 , nUnit3.getPower() );
		assertEquals( 6 , nUnit3.getHealth() );
	}
}


