package logic;

import javax.smartcardio.Card;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
public class CardUtil {
	
	public static boolean isExistsInList(UnitCard card, ArrayList<UnitCard> list) {
		// check if UnitCard in arraylist of UnitCard
		for (UnitCard eachUnitCard : list) {
			if (eachUnitCard.equals(card)) return true ;
		}
		return false; // if not found

	}
	
	public static boolean isExistsInList(UnitDeck deck, ArrayList<UnitDeck> list) {
		// check if UnitDeck in arraylist of UnitDeck
		for (UnitDeck eachUnitDeck : list) {
			if (eachUnitDeck.equals(deck)) return true ;
		}
		return false;

	}
	
	public static boolean cardExistsInDeckList(ArrayList<UnitDeck> deckList, UnitCard cardToTest) {
		
		for (UnitDeck eachDeck : deckList) {
			if (eachDeck.existsInDeck(cardToTest)) return true ; // use existInDeck method instead of looping
		}
		return false;
	}
	
	public static ArrayList<UnitCard> getCardsFromFile(String filename){
		
		ArrayList<UnitCard> cardsFromFile = new ArrayList<UnitCard>();
		InputStream inputStream = CardUtil.class.getClassLoader().getResourceAsStream(filename);
          	if (inputStream == null) {
                	System.out.println("Cannot find file!");
                	return null;
            	}

            	Scanner myReader = new Scanner(inputStream);

			try {
				while (myReader.hasNextLine()) {
					String line = myReader.nextLine();
					String[] data = line.split(",");

					UnitCard card = new UnitCard(
							data[0],
							Integer.parseInt(data[1]),
							Integer.parseInt(data[2]),
							Integer.parseInt(data[3]),
							data[4]
					);

					cardsFromFile.add(card);
				}

				myReader.close();
				return cardsFromFile;

			} catch (Exception e) {
				System.out.println("File contains string with incorrect format!");
				myReader.close();
				return null;
			}
		}

	public static void printCardList(ArrayList<UnitCard> cardList, boolean verbose) {
		
		for(int i = 0; i < cardList.size(); i++) {
			System.out.println(i + ") " + cardList.get(i));
			if(verbose) {
				System.out.println("Blood Cost: " + cardList.get(i).getBloodCost());
				System.out.println(cardList.get(i).getFlavorText());
				if(i < cardList.size()-1) System.out.println("-----");
			}
		}
	}
	
	public static void printDeck(UnitDeck ud) {
		
		if(ud.getCardsInDeck().size() == 0) {
			System.out.println("EMPTY DECK");
		}else {
			for(CardCounter cc : ud.getCardsInDeck()) {
				System.out.println(cc);
			}
		}
		
		System.out.println("Total Cards: " + ud.cardCount());
	}
	
	public static void printDeckList(ArrayList<UnitDeck> deckList) {
		
		for(int i = 0; i < deckList.size(); i++) {
			System.out.println(i + ") " + deckList.get(i).getDeckName());
			printDeck(deckList.get(i));
			if(i < deckList.size()-1) System.out.println("-----");
		}
	}
}
