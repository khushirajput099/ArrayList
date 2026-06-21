package arrayLists;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class NumberSorting {

	public static void main(String[] args) {
		
		List<Integer> elements=new ArrayList<>();
		 elements.add(7);
		 elements.add(4);
		 elements.add(23);
		 elements.add(632);
		 elements.add(1);
		 elements.add(01);
		 elements.add(2);
		 elements.add(23);
		 
		 Collections.sort(elements);
		 
		 System.out.println("list:"+ elements);
	}
}
