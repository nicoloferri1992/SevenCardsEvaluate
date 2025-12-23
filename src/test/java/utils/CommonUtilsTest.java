package utils;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CommonUtilsTest {

	private static final Logger log = LoggerFactory.getLogger(CommonUtilsTest.class);
	CommonUtils util = new CommonUtils();
	
	 @Test
	    public void evaluateCardTest() {
		 log.info("inserisco A e ottego -> {}",util.evaluateCard("A"));
	 }
	 
	 @Test
	 public void generateDeckTest() {
		 log.info("provo a generate un mazzo \n {}",util.generateDeck().toString());
	 }
	 
	 @Test
	 public void dropCardsFromDeckTest() {
		 List<String> start = util.generateDeck();
		 log.info("start initial size : {}" , start.size());
		 String[] cardsToremove = {"As", "9h", "2s", "Jd"};
		 List<String> finish = util.dropCardsFromDeck(cardsToremove, start);
		 log.info("start last size : {}" , start.size());
		 log.info("finish size : {}" , finish.size());
		 log.info("finish deck : {}" , finish.toString());
	 }
	 
	 @Test
	 public void completeToSevenTest() {
		 String[] cards = {"As","Ah","Ks","Kd","9h","4s","Jd","2d"};
		 long start = System.nanoTime();
		 List<String[]> combinations = util.completeToSeven(cards);
		 long end = System.nanoTime();

		    long durationNs = end - start;
		    double durationSec = durationNs / 1_000_000_000.0;

		    
		    
		    for(String[] arr : combinations) {
		    	log.info("{}",Arrays.toString(arr));
		    }
		    log.info("completeToSeven impiegato:  {} s)", durationSec);
	 }
	 
	 @Test void getBoardsTest() {
		 String[] cards = {"As","Ah","Ks","Kd"};
		 long start = System.nanoTime();
		 List<String[]> combinations = util.getBoards(cards);
		 long end = System.nanoTime();

		    long durationNs = end - start;
		    double durationSec = durationNs / 1_000_000_000.0;

		    
		    
		    for(String[] arr : combinations) {
		    	log.info("{}",Arrays.toString(arr));
		    }
		    log.info("completeToSeven impiegato:  {} s)", durationSec);
	 }
	 
	 @Test
	 public void sortBoardTest() {
		 String[] cards = {"4s","9h","5s","Qd"};
		 List<String[]> combinations = util.completeToSeven(cards);
		 List<String[]> sortedCombinations = new ArrayList<>();
		 long start = System.nanoTime();
		 for(String[] combo : combinations) {
			 sortedCombinations.add(util.sortBoard(combo));
		 }
		 long end = System.nanoTime();
		 long durationNs = end - start;
		    double durationSec = durationNs / 1_000_000_000.0;
		    /*
		    for(String[] arr : sortedCombinations) {
		    	log.info("{}",Arrays.toString(arr));
		    }*/
		    log.info("completeToSeven impiegato:  {} s)", durationSec);
		    
	 }
	 
	 
	 @Test 
	 public void isStraightTest() {
		 String[] cards = {"As","Ah","Ks","Kd"};
		 String[] heroCards = {"As","Ah"};
		 List<String[]> combinations = util.getBoards(cards);
		 for(String[] arr : combinations) {
			 if(util.isStraight(heroCards, arr))
		    	log.info("{} + {} isStraight? {}",Arrays.toString(heroCards),Arrays.toString(arr), Boolean.TRUE);
		 }
	 }
	 
	 @Test 
	 public void isStraightSpecTest() {
		 String[] heroCards = {"As","Ah"};
		 String[] arr = {"Kc", "Qh", "Js", "Jd", "Th"};
			boolean isStraight = util.isStraight(heroCards, arr);
		    	log.info("{} + {} isStraight? {}",Arrays.toString(heroCards),Arrays.toString(arr), isStraight);
		 }
	 
	 @Test 
	 public void isFullHouseSpecTest() {
		 String[] heroCards = {"As","2h"};
		 String[] arr = {"2c", "Qh", "Ts", "2d", "Ah"};
			boolean isFullHouse = util.isFullHouse(heroCards, arr);
		    	log.info("{} + {} isFullHouse? {}",Arrays.toString(heroCards),Arrays.toString(arr), isFullHouse);
		 }
	 
	 @Test 
	 public void isFullHouseTest() {
		 String[] cards = {"As","Ah","Js","Td"};
		 String[] heroCards = {"As","Ah"};
		 List<String[]> combinations = util.getBoards(cards);
		 for(String[] arr : combinations) {
			 boolean isFullHouse = util.isFullHouse(heroCards, arr);
		    	log.info("{} + {} isFullHouse? {}",Arrays.toString(heroCards),Arrays.toString(arr), isFullHouse);
		 }
	 }
	 
	 
	 @Test 
	 public void isFlushSpecTest() {
		 String[] heroCards = {"As","Ks"};
		 String[] arr = {"3s", "3c", "2h", "2d", "2c"};
			boolean isFlush = util.isFlush(heroCards, arr);
		    	log.info("{} + {} isFlush? {}",Arrays.toString(heroCards),Arrays.toString(arr), isFlush);
		 }
	 
	 @Test 
	 public void isFlushTest() {
		 String[] cards = {"As","Ks","Js","Td"};
		 String[] heroCards = {"As","Ks"};
		 List<String[]> combinations = util.getBoards(cards);
		 for(String[] arr : combinations) {
			 boolean isFlush = util.isFlush(heroCards, arr);
			 if(isFlush)
		    	log.info("{} + {} isFlush? {}",Arrays.toString(heroCards),Arrays.toString(arr), isFlush);
		 }
	 }
	 
}
