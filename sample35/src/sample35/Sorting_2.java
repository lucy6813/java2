package sample35;

import java.util.Scanner;

public class Sorting_2 {
	
	int number[];
	boolean up;		// 오름/내림
	
	// encapsulation(캡슐화)
	
	// 입력
	void input() {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("정렬할 숫자의 갯수 = ");
		int count = sc.nextInt();
		
		number = new int[count];
		
		for (int i = 0; i < number.length; i++) {
			System.out.print((i + 1) + "번째 수 =");
			number[i] = sc.nextInt();
		}
		
		// 오름/내림
		System.out.print("(오름(1)/내림(2)) = ");
		int num = sc.nextInt();
		
		up = true;
		if(num == 2) up = false;
	}
	
	// 정렬처리
	void sort() {
		//int temp;
		
		for (int i = 0; i < number.length - 1; i++) {
			for (int j = i + 1; j < number.length; j++) {
				if(up) {
					if(number[i] > number[j]) {
//						temp = number[i];
//						number[i] = number[j];
//						number[j] = temp;
						
						swap(i, j);
					}
				}
				else {
					if(number[i] < number[j]) {
//						temp = number[i];
//						number[i] = number[j];
//						number[j] = temp;
						
						swap(i, j);
					}
				}
			}
		}
	}
	
	// 결과출력
	void result() {		
		for (int i : number) {
			System.out.print(i + ", ");
		}		
	}
	
	void swap(int i, int j) {
		int temp = number[i];
		number[i] = number[j];
		number[j] = temp;
	}

}