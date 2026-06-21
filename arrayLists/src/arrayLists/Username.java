package arrayLists;

import java.util.ArrayList;
import java.util.Scanner;

public class Username {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<String>name=new ArrayList<>();
		System.out.println("how many names you entered:");
		int n = sc.nextInt();
		sc.nextLine();
		for(int i=0;i<n;i++) {
			System.out.println("name:"+i);
			name.add(sc.nextLine());
		}
		System.out.println("Names:"+name);
		sc.close();
	}

}
