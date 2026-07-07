package sample23;

import java.util.Arrays;
import java.util.Comparator;

public class MainClass {
	public static void main(String[] args) {
		
		int number[] = { 4, 2, 3, 5, 1 };
		
		for(int i = 0;i < number.length - 1; i++) {
			//System.out.println("i = " + i);
			
			for(int j = i + 1;j < number.length; j++) {
				//System.out.println("\tj = " + j);
				if(number[i] < number[j]) {		// > 오름
					// swap
					int temp = number[i];
					number[i] = number[j];
					number[j] = temp;
				}			
			}
		}
		
		System.out.println(Arrays.toString(number));
		
		
		Integer array[] = { 5, 2, 8, 3, 1 };		
		// Arrays.sort(array);		// 오름
		Arrays.sort(array, Comparator.reverseOrder()); // 내림		
		System.out.println(Arrays.toString(array));
		
		//String fruits[] = { "banana", "apple", "grape" };
		String fruits[] = { "사과", "바나나", "포도" };
		
		Arrays.sort(fruits);
		System.out.println(Arrays.toString(fruits));		

	}
}
