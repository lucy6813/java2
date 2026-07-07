package sample25;

import java.util.Arrays;

public class MainClass {

	/*
	public static void main(String[] args) {		
//			function : 	함수
//						들어가는 값(들) -> parameter, 매개변수, 인수, 인자 
//						처리(함수안)
//						나오는 값	-> return value		
		
		// 함수의 호출
		double d = function(3);	// 3 -> argument
		System.out.println("d = " + d);			
	}
	
	// 함수의 정의
	///////////////////////////////////
	//
	//  함수명: function
	//  parameter:  int(정수)
	//  return: double(소수) 
	//  내용: 정수를 2로 나눈 기능을 하는 함수
	//
	///////////////////////////////////
	static double function(int num) {  // num -> parameter
		double rnum;		
		rnum = (double)num / 2;
		
		return rnum;
	}
	*/
	
	
//	함수의 종류
/*	
	public static void main(String[] args) {				
//		parameter 가 없는 함수
//		return value 가 없는 함수			
		
		function();
	}
	
	static void function() {
		System.out.println("function() 호출");
	}
*/	
	
/*	
	public static void main(String[] args) {	
//		parameter 만 있는 함수			
		
		function(3, 'A', 123.456);
		
		int array[] = { 1, 2, 3 };	// value = 1, 2, 3
		functionOne(array);	
		System.out.println(Arrays.toString(array));
				
		int n = 1;
		int array1[] = { 1, 2 };
		functionTwo(n, array1);
		System.out.println("n = " + n);
		System.out.println(Arrays.toString(array1));
		
		char ch[] = { 'A', 'B', 'C' };
		double arr[] = { 1.2, 2.3, 3.4 };
		functionThree(ch, arr);
		System.out.println(Arrays.toString(ch));
		System.out.println(Arrays.toString(arr));
		
	}
	static void function(int i, char c, double d) {
		System.out.println(i + " " + c + " " + d);
		System.out.println("function(int i, char c, double d) 호출");
	}	
	static void functionOne(int arr[]) {
		for (int i = 0; i < arr.length; i++) {
			// System.out.println(arr[i]);
			arr[i] = arr[i] * 2;
		}
	}
	
	//                      value,   address(reference)
	static void functionTwo(int n, int arr[]) {
		n = n * 2;
		
		for (int i = 0; i < arr.length; i++) {
			arr[i] = arr[i] * 2;
		}
	}
	
	static void functionThree(char ch[], double arr[]) {
		for (int i = 0; i < ch.length; i++) {
			ch[i] = (char)((int)ch[i] + 32);
		}		
		for (int i = 0; i < arr.length; i++) {
			arr[i] = arr[i] * 10;
		}		
	}
*/	
	
	public static void main(String[] args) {	
		// parameter 는 없고 return value만 있음
		
		int num = function();
		System.out.println(num);
		
		double d = (int)(Math.random() * 3);
		System.out.println(d);
		
		int r = myRandom(3, 5);	
	}
	
	static int function() {
		int number = 3;		
		return number;
	}
	//						 1         5
	static int myRandom(int start, int end) {
		int r = (int)(Math.random() * end) + start;
		return r;
	}
	
	
}




