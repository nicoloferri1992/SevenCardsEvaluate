package utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CommonUtils {
	private static final Logger log = LoggerFactory.getLogger(CommonUtils.class);
	
	public String[] cards = {"A","K","Q","J","T","9","8","7","6","5","4","3","2"};
	public String[] semi = {"h","s","d","c"};

	public int evaluateCard(String card) {
		switch(card.substring(0,1)) {
		case "A" : return 14;
		case "K" : return 13;
		case "Q" : return 12;
		case "J" : return 11;
		case "T" : return 10;
		case "9" : return 9;
		case "8" : return 8;
		case "7" : return 7;
		case "6" : return 6;
		case "5" : return 5;
		case "4" : return 4;
		case "3" : return 3;
		case "2" : return 2;
		default : return 0;
		}
	}
	
	public int evaluateCardAceLow(String card) {
		switch(card.substring(0,1)) {
		case "A" : return 1;
		case "K" : return 13;
		case "Q" : return 12;
		case "J" : return 11;
		case "T" : return 10;
		case "9" : return 9;
		case "8" : return 8;
		case "7" : return 7;
		case "6" : return 6;
		case "5" : return 5;
		case "4" : return 4;
		case "3" : return 3;
		case "2" : return 2;
		default : return 0;
		}
	}
	
	public List<String> generateDeck() {
		List<String> deck = new ArrayList<>();
		try {
		for(String card : cards) {
			for (String seme : semi) {
				deck.add(card+seme);
			}
		}
		}catch(Exception ex) {
			log.error("CommonUtils - generateDeck : Error nella creazione del mazzo");
		}
		return deck;
	}
	
	public List<String> dropCardsFromDeck(String[] cards, List<String> deck){
		List<String> mockDeck = new ArrayList<String>(deck);
		for(String card : cards) {
			mockDeck.remove(card);
		}
		return mockDeck;
	}
	
	public List<String[]> completeToSeven(String[] cards){
		List<String> droppedDeck = dropCardsFromDeck(cards, generateDeck());
		List<String[]> combinations = new ArrayList<>();
		String base = cards[0] + cards[1];
		StringBuilder sb = new StringBuilder(20);
		for(int i=0 ; i<droppedDeck.size()-4 ; i++) {
			for(int k=i+1 ; k<droppedDeck.size()-3 ; k++) {
				for(int j=k+1 ; j<droppedDeck.size()-2 ; j++) {
					for(int w=j+1 ; w<droppedDeck.size()-1 ; w++) {
						for(int y=w+1 ; y<droppedDeck.size() ; y++) {
							combinations.add(
									new String[]{ 
											cards[0], 
											cards[1],
											droppedDeck.get(i),
											droppedDeck.get(k),
											droppedDeck.get(j),
											droppedDeck.get(w),
											droppedDeck.get(y) 
											}
									);
						}
					}
				}
			}
		}
		return combinations;
	}
	
	public List<String[]> getBoards(String[] cards){
		List<String> droppedDeck = dropCardsFromDeck(cards, generateDeck());
		List<String[]> combinations = new ArrayList<>();
		for(int i=0 ; i<droppedDeck.size()-4 ; i++) {
			for(int k=i+1 ; k<droppedDeck.size()-3 ; k++) {
				for(int j=k+1 ; j<droppedDeck.size()-2 ; j++) {
					for(int w=j+1 ; w<droppedDeck.size()-1 ; w++) {
						for(int y=w+1 ; y<droppedDeck.size() ; y++) {
							combinations.add(
									new String[]{
											droppedDeck.get(i),
											droppedDeck.get(k),
											droppedDeck.get(j),
											droppedDeck.get(w),
											droppedDeck.get(y) 
											}
									);
						}
					}
				}
			}
		}
		return combinations;
	}
	
	
	public boolean isFlush(String[] cards, String[] board) {

	    String[] complete = new String[] {
	        cards[0],
	        cards[1],
	        board[0],
	        board[1],
	        board[2],
	        board[3],
	        board[4]
	    };
	    Map<Character, Integer> suitCount = new HashMap<>();
	    for (String card : complete) {
	        if (card == null || card.length() < 2) {
	            continue;
	        }
	        char suit = card.charAt(1); 
	        suitCount.put(suit, suitCount.getOrDefault(suit, 0) + 1);
	        if (suitCount.get(suit) >= 5) {
	            return true;
	        }
	    }
	    return false;
	}
	
	
	
	public boolean isStraight(String[] cards, String[] board) {
		String[] complete = new String[] {
				cards[0],
				cards[1],
				board[0],
				board[1],
				board[2],
				board[3],
				board[4]
		};
		String[] onlyOne = deleteDoubles(complete);
		if(onlyOne.length>4) {
			String[] completeSorted = sortBoard(onlyOne);		
			for(int i=0 ; i<completeSorted.length-4; i++) {
				int delta = evaluateCard(completeSorted[i])-evaluateCard(completeSorted[i+4]);
				if(delta==4) {
					for(int j=i ; j<4 ; j++) {
						if(!(evaluateCard(completeSorted[j])-evaluateCard(completeSorted[j+1])==1))
							return false;
					}
					return true;
				}
			}
			if(boardContains("A",completeSorted) && boardContains("5",completeSorted)) {
				String[] newSort = sortBoardAceLow(complete);		
				for(int i=0 ; i<newSort.length-5; i++) {
					int delta = evaluateCard(newSort[i])-evaluateCard(newSort[i+5]);
					if(delta==4) {
						for(int j=i ; j<4 ; j++) {
							if(!(evaluateCard(newSort[j])-evaluateCard(newSort[j+1])==1))
								return false;
						}
						return true;
					}
				}
			}
		}
		return false;
	}
	
	public boolean isFullHouse(String[] cards, String[] board) {
		String[] complete = new String[] {
				cards[0],
				cards[1],
				board[0],
				board[1],
				board[2],
				board[3],
				board[4]
		};
		boolean tripsIsPresent=false;
		int cardTripsed=0;
		String[] completeSorted = sortBoard(complete);
	    for(int i=0 ; i<completeSorted.length-2 ; i++) {
	       if(evaluateCard(completeSorted[i])==evaluateCard(completeSorted[i+1])
	    		   && evaluateCard(completeSorted[i])==evaluateCard(completeSorted[i+2])) {
	    	   tripsIsPresent=true;
	    	   cardTripsed = evaluateCard(completeSorted[i]);
		       if(tripsIsPresent) {
		    	   return findPair(completeSorted,cardTripsed);
		       }else {
		    	   return false;
		       }
	       }
	    }
	    return false;
	}
	
	public boolean findPair (String[] board, int cardToRemove) {
    	Set<Integer> unici = new HashSet<>();
 		for(String card : board) {
 			int cardEvaluated = evaluateCard(card);
 			if(cardEvaluated!=cardToRemove) {
 				if (!unici.add(cardEvaluated)) {
 	 		    	return true;
 	 		    }
 			}
 		}
 		return false;
	}
	
	public String[] deleteDoubles(String[] board) {

	    Set<String> set = new HashSet<>();
	    for (String card : board) {
	        set.add(card.substring(0, 1));
	    }

	    String[] newBoard = new String[set.size()];
	    int i = 0;
	    for (String value : set) {
	        newBoard[i++] = value;
	    }

	    return newBoard;
	}
	
	public String[] sortBoard(String[] board) {
	    try {
	        Arrays.sort(board, (c1, c2) -> {
	            int v1 = evaluateCard(c1.substring(0, 1));
	            int v2 = evaluateCard(c2.substring(0, 1));
	            return Integer.compare(v2, v1); 
	        });
	        return board;
	        
	    } catch (Exception ex) {
	        log.error("CommonUtils - sortBoard() : errore nell'ordinamento del board", ex);
	        return board;
	    }
	}
	
	public String[] sortBoardAceLow(String[] board) {
	    try {
	        Arrays.sort(board, (c1, c2) -> {
	            int v1 = evaluateCardAceLow(c1.substring(0, 1));
	            int v2 = evaluateCardAceLow(c2.substring(0, 1));
	            return Integer.compare(v2, v1); 
	        });
	        return board;
	        
	    } catch (Exception ex) {
	        log.error("CommonUtils - sortBoard() : errore nell'ordinamento del board", ex);
	        return board;
	    }
	}
	
	public boolean boardContains(String card , String[] board) {
		for(String str : board) {
			if(str.substring(0,1).equalsIgnoreCase(card)) return true;
		}
		return false;
	}

	
	
	
	
	
	
	
	
}
