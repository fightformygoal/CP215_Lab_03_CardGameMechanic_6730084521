package deck;

import java.util.Arrays;
import card.base.Card;

public class Deck {
	// attributes
	private String name ;
	private int deckSize ;
	private Card[] deckList ;

	// TODO: constructor
	public Deck(String name, Card[] deckList) {
		// initialize name , deckList , deckSize
		setName(name) ;
		setDeckList(deckList);
		setDeckSize(deckList.length);
	}

	// methods
		public int insertCard(Card card) throws InsertCardFailedException{
			int count = 0;
			// loop check #count first
			for (int pos = 0 ; pos < getDeckSize() ; pos++) {
				if ( card.equals(deckList[pos]) ) {
					count++ ;
				}
			}
			// check if count > 4, throw exception
			if (count >= 4) throw new InsertCardFailedException("You can only put 4 of the same cards into the deck");
			// throw won't do anything after this

			// Note : this cmd will do if count < 4
			// create one more slot with Arrays.copyOf(Original Array, New Length)
			Card[] enlargedDeck = Arrays.copyOf(deckList , deckSize + 1) ;
			// given latest element as new card [add card to bottom of deck]
			enlargedDeck[deckSize] = card ;
			// assign new deck to old deck
			setDeckList( enlargedDeck );
			setDeckSize(enlargedDeck.length);
			// return new size
			return deckList.length ;
		}

		//You CAN modify the first line
		public Card removeCard(int slotNumber) throws RemoveCardFailedException {
			// Note : slotNumber = pos to remove Card
			if (this.deckList.length <= slotNumber) {
				throw new RemoveCardFailedException("Number you insert exceed deck size");
			}		
			if (this.deckList[slotNumber] == null) {
				throw new RemoveCardFailedException("There is no card in that slot");
			}
			// FILL CODE HERE
			//	You can use Arrays.copyOf(Original Array, New Length) to create new arrays with bigger size (Added slot is empty)
			//	Once card is removed, other card down the list must rearrange to the empty slot
			//	Must return card that was removed

			// Define new deck with reduced deck
			Card cardToRemove = deckList[slotNumber] ;
			Card[] reducedDeck = Arrays.copyOf(deckList , deckSize - 1) ;
			// start changing value with pos -> pos+1 (like removing card @ pos)
			for (int pos = slotNumber ; pos < this.deckList.length - 1 ; pos++) {
				reducedDeck[pos] = deckList[pos+1] ;
			}
			// set new size and new deckList
			setDeckSize( reducedDeck.length );
			setDeckList( reducedDeck );
			// return removed card
			return cardToRemove ;
		}

	@Override
	public String toString() {
		return new StringBuilder()
				.append("{").append(this.getName()).append("}")
				.append("(").append(this.getDeckSize()).append(" deck size)")
				.toString();
	}

	/* GETTERS & SETTERS */
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getDeckSize() {
		return deckSize;
	}

	public void setDeckSize(int deckSize) {
		this.deckSize = deckSize;
	}

	public Card[] getDeckList() {
		return deckList;
	}

	public void setDeckList(Card[] deckList) {
		this.deckList = deckList;
	}
}
