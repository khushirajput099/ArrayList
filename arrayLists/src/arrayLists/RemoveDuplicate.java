package arrayLists;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RemoveDuplicate {

	public static void main(String[] args) {
		List<Integer> numbers = new ArrayList<>();
		numbers.add(8);
		numbers.add(6);
		numbers.add(7);
		numbers.add(5);
		numbers.add(8);
		numbers.add(0);
		numbers.add(2);
		numbers.add(6);
		
		System.out.println("original list:"+numbers);
		
		Set<Integer>uniqueNumbers=new HashSet<>(numbers);
		
		System.out.println("list after removing duplicate:"+uniqueNumbers);
	}

}
