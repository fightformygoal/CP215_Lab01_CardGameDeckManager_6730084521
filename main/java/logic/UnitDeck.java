package logic;

import java.util.ArrayList;

public class UnitDeck {
    // fields - attributes
    private ArrayList<CardCounter> cardsInDeck ; // array of CardCounter
    private String deckName ;

    // constructors
    public UnitDeck(String deckName) {
        setCardsInDeck(cardsInDeck);
        setDeckName(deckName);
    }

    // methods
    public void addCard(UnitCard newCard , int count) {

        // Step 1 : check if count >= 1
        if (count <= 0) return ; // do nothing

        // in condition : count >= 1 -> add card corresponding to pre-exist card
        for (CardCounter eachCard : cardsInDeck) {// cc.getCard = CardCounter
            // case 1 : found card in deck -> add count
            if ( eachCard.getCard().equals(newCard) ) { // found card
                eachCard.setCount(count + eachCard.getCount());
                return;
            }
        }
        // case 2 : not found , initialize cardCounter then add in cardsInDeck
            // define new cardCounter
            // Note : create new CardCounter bcz of Unitcard is attributes to CardCounter
        CardCounter newFoundCard = new CardCounter(newCard , count); // UnitCard is attribute in CardCounter
            // store in deck
        cardsInDeck.add(newFoundCard);
    }
    public void removeCard(UnitCard toRemove , int count) {
        // check if positive integer or doesn't exist in deck
        if (count <= 0 || !existsInDeck(toRemove)) return ; // do nothing

        // next step , check where card exist in deck
        for (int pos = 0 ; pos < cardsInDeck.size() ; pos++) {
            // define eachCard as iterator
            CardCounter eachCard = cardsInDeck.get(pos) ;

            if (eachCard.getCard().equals(toRemove)) { // use .get for indexing
                // set count as removed value
                eachCard.setCount(eachCard.getCount() - count);
                // check if nb. of card is negative , remove card

            // define cartToRemove (CardCounter class) to delete
            if (eachCard.getCount() <= 0) cardsInDeck.remove(pos) ;
            return ;
            }
        }
    }

    public ArrayList<CardCounter> getCardsInDeck() {
        return cardsInDeck;
    }

    public void setCardsInDeck(ArrayList<CardCounter> cardsInDeck) {
        if (cardsInDeck == null || cardsInDeck.isEmpty()) this.cardsInDeck = new ArrayList<CardCounter>() ;
        else this.cardsInDeck = cardsInDeck; // if change deck , set to arraylist of cardcounter
    }

    public String getDeckName() {
        return deckName;
    }

    public void setDeckName(String deckName) {
        if (deckName.isBlank()) this.deckName = "Untitled Deck" ;
        else this.deckName = deckName ;
    }

    public int cardCount() {
        // sum all CardCounter in cardsInDeck
        int totalCardCount = 0 ;
        for (CardCounter eachCard : cardsInDeck) { // for loop each card in cardsInDeck
            totalCardCount += eachCard.getCount();
        }
        return totalCardCount ;
    }

    public boolean existsInDeck(UnitCard card) {
        // check if parameter "card" (which is inside cardCounter) is in deck
        for (CardCounter eachCardCounter : cardsInDeck) {
            if (eachCardCounter.getCount() >= 1 && eachCardCounter.getCard().equals(card)) {
                // card is private attributes so i need to use getter to getCard
                return true; // if card equal and count >= 1 -> return true (for exist)
            }
        }
        return false ; // if not found
    }

    public boolean equals(UnitDeck other) {
        // check if both deck same (must have same name)
        return this.getDeckName() == other.getDeckName() ;
    }

}
