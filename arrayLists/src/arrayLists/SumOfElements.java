package arrayLists;

public class SumOfElements {

	public static void main(String[] args) {
		int arr[]= {2,6,8,6,4,33};
		int sum = 0;
		for(int num : arr) {
			sum+=num;
		}
			System.out.println("sum:"+sum);
		
	}
}
