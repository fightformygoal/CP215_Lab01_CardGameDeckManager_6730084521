package logic;

public class CardCounter {
	
	private UnitCard card;
	private int count;

	// constructors
	public CardCounter(UnitCard Card , int count) {
		// need to call setter methods
		setCard(Card);
		setCount(count);
	}
	// getter-setter methods
	public UnitCard getCard() {
		return card ;
	}

	public void setCard(UnitCard card) {
		this.card = card;
	}

	public int getCount() {
		return count ;
	}

	public void setCount(int count) {
		if (count < 0) this.count = 0 ;
		else this.count = count ;
	}
	// another method
	public String toString() {
		return  this.getCard() + " x " + this.getCount();
	}

}
