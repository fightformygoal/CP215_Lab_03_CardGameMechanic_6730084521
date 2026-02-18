package student;




import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import card.base.Card;
import card.type.BuffSpellCard;
import card.type.NormalUnitCard;
import deck.Deck;
import deck.InsertCardFailedException;
import deck.RemoveCardFailedException;

public class TestDeck {
	
	Deck deck1, deck2, deck3;
	
	NormalUnitCard NormalUnit1 = new NormalUnitCard("Normal Unit 1", "normal unit 1", 0, 1, 1);
	NormalUnitCard NormalUnit2 = new NormalUnitCard("Normal Unit 2", "normal unit 2", 2, 3, 4);
	BuffSpellCard BuffSpellCard1 = new BuffSpellCard("Buff Spell 1" , "buff spell 1" , 0,false,1);
	BuffSpellCard BuffSpellCard2 = new BuffSpellCard("Buff Spell 2" , "buff spell 2" , 2,false,4);
	
	Card[] cardList1 = {};
	
	Card[] cardList2 = {NormalUnit1,NormalUnit1,NormalUnit1,NormalUnit1,NormalUnit2,NormalUnit2,NormalUnit2,NormalUnit2};

	Card[] cardList3 = {NormalUnit1,NormalUnit1,NormalUnit2,NormalUnit2,BuffSpellCard1,BuffSpellCard1,BuffSpellCard2,BuffSpellCard2};
	
	@BeforeEach
	void setUp() {
		
		deck1 = new Deck("Test Deck 1", cardList1) ;
		
		
		deck2 = new Deck("Test Deck 2", cardList2) ;
		

		deck3 = new Deck("Test Deck 3", cardList3) ;
	}
	
	@Test
	void testConstructor() {
		assertEquals("Test Deck 1", deck1.getName());
		assertEquals(0, deck1.getDeckSize());
		for(int i = 0 ; i < deck1.getDeckSize() ; i++) {
			assertEquals(cardList1[i], deck1.getDeckList()[i]);
		}
		
		assertEquals("Test Deck 2", deck2.getName());
		assertEquals(8, deck2.getDeckSize());
		for(int i = 0 ; i < deck2.getDeckSize() ; i++) {
			assertEquals(cardList2[i], deck2.getDeckList()[i]);
		}
		
		assertEquals("Test Deck 3", deck3.getName());
		assertEquals(8, deck3.getDeckSize());
		for(int i = 0 ; i < deck3.getDeckSize() ; i++) {
			assertEquals(cardList3[i], deck3.getDeckList()[i]);
		}
		
	}
	
	@Test
	void testInsertCard() {
		try {
			deck1.insertCard(BuffSpellCard1);
		} catch (InsertCardFailedException e) {
			fail("InsertCardFailedException deck1 throws error");
		}
		Card[] cardList1New = {BuffSpellCard1};
		assertEquals(1, deck1.getDeckSize());
		for(int i = 0 ; i < deck1.getDeckSize() ; i++) {
			assertEquals(cardList1New[i], deck1.getDeckList()[i]);
		}
		
		try {
			deck3.insertCard(BuffSpellCard1);
		} catch (InsertCardFailedException e) {
			fail("InsertCardFailedException deck3 throws error");
		}
		Card[] cardList3New = {NormalUnit1,NormalUnit1,NormalUnit2,NormalUnit2,BuffSpellCard1,BuffSpellCard1,BuffSpellCard2,BuffSpellCard2,BuffSpellCard1};
		assertEquals(9, deck3.getDeckSize());
		for(int i = 0 ; i < deck3.getDeckSize() ; i++) {
			assertEquals(cardList3New[i], deck3.getDeckList()[i]);
		}
		
	}
	
	@Test
	void testInsertCardMoreThan4Card() {
		for (int i = 0; i < 4; i++) {
			try {
				deck1.insertCard(BuffSpellCard1);
			} catch (InsertCardFailedException e) {
				fail("You insert too many " + BuffSpellCard1.getName() +" Card)");
			}
		}
		assertThrows(InsertCardFailedException.class, () -> {
			deck1.insertCard(BuffSpellCard1);
		});
		
	}

	//Fill Code Here!!!
	// 1.testRemoveCard
	// 2.testNonExsistanceRemoveCard
	@Test
	void testRemoveCard() {
		// This test case must test 2 scenarios.
		// 1. Remove any card from the deck, then check if that card inside the deck is no longer there,
		// the number of cards is reduced, and other cards are rearranged correctly.
		// 2. Repeat scenario 1, but with a different deck.

		// Note : use try-catch on RemovedCardFailedException from method removeCard

		// Case 1 : deck 2 (8 cards)
		// Suppose : remove card #4 in deck
		try {
			Card removedCard1 = deck2.removeCard(3);
			assertEquals( NormalUnit1 , removedCard1); // assert if this card as type "NormalUnit1" was removed);
			assertEquals(7 , deck2.getDeckSize() ); // check size of deck

			// check if each card rearranged correctly
			assertEquals( NormalUnit1 , deck2.getDeckList()[0] );
			assertEquals( NormalUnit1 , deck2.getDeckList()[1] );
			assertEquals( NormalUnit1 , deck2.getDeckList()[2] );

			assertEquals( NormalUnit2 , deck2.getDeckList()[3] );
			assertEquals( NormalUnit2 , deck2.getDeckList()[4] );
			assertEquals( NormalUnit2 , deck2.getDeckList()[5] );
			assertEquals( NormalUnit2 , deck2.getDeckList()[6] );
		}
		catch (RemoveCardFailedException e) {
			// return fail for not showing any exception
			fail("RemoveCardFailedException should not be thrown in deck2");
		}

		// Case 2 : deck 3 (8 cards)
		try {
			Card removedCard2 = deck3.removeCard(6);
			assertEquals( BuffSpellCard2 , removedCard2); // assert if this card as type "NormalUnit1" was removed);
			assertEquals(7 , deck3.getDeckSize() ); // check size of deck

			// check if each card rearranged correctly
			assertEquals( NormalUnit1 , deck3.getDeckList()[0] );
			assertEquals( NormalUnit1 , deck3.getDeckList()[1] );

			assertEquals( NormalUnit2 , deck3.getDeckList()[2] );
			assertEquals( NormalUnit2 , deck3.getDeckList()[3] );

			assertEquals( BuffSpellCard1 , deck3.getDeckList()[4] );
			assertEquals( BuffSpellCard1 , deck3.getDeckList()[5] );

			assertEquals( BuffSpellCard2 , deck3.getDeckList()[6] );
		}
		catch (RemoveCardFailedException e) {
			// return fail for not showing any exception
			fail("RemoveCardFailedException should not be thrown in deck3");
		}
	}

	@Test
	void testNonExsistanceRemoveCard() {
		// case 1 : remove card on empty deckList
		assertThrows( RemoveCardFailedException.class , () -> {deck1.removeCard(0);} );
			// assert(... , ... -> {}) is abbreviated try-catch syntax
		// case 2 : remove index out of deckList
		assertThrows( RemoveCardFailedException.class , () -> {deck2.removeCard(8);} );
			// assert(... , ... -> {}) is abbreviated try-catch syntax
	}
	
}
