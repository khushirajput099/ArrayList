package arrayLists;

import java.util.ArrayList;
import java.util.Collections;

public class Fruits {

	public static void main(String[] args) {
	ArrayList<String>fruit=new ArrayList<>();
	fruit.add("banana");
	fruit.add("apple");
	fruit.add("beetroot");
	fruit.add("lemon");
	
	Collections.sort(fruit);
	System.out.println("fruits name:"+fruit);
	
	}
}
