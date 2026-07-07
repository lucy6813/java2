package sample29;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MainClass {
	public static void main(String[] args) {
		/*
			Exception : 예외처리
		*/	
		
		
		//	정확한 값이 아닌 경우 -> 숫자가 아닌 문자가 입력된 경우
		//	0 ~ 9 -> 'A'
		/*
		Scanner sc = new Scanner(System.in);
		
		try {
			System.out.print("number = ");
			int number = sc.nextInt();
		}catch(InputMismatchException e) {
			System.out.println("숫자가 아닙니다");
		}
		*/	
		
		//	file 이 없는 경우 
		File file = new File("C:\\xxx.txt");
		FileInputStream is;
		
		try {
			is = new FileInputStream(file);
		}catch(FileNotFoundException e) {
			System.out.println("파일을 찾을 수 없습니다");
		}
		
		
			
		//	객체 또는 배열이 생성이 되어 있지 않은 경우
		//	int array[] = new int[5];
		int array[] = null;
		
		try {
			System.out.println(array.length);
		}catch(NullPointerException e) {
			System.out.println("배열이 생성되지 않았습니다");
		}
		
		String str = null;		
		try {
			System.out.println(str.length());
		}catch(NullPointerException e) {
			System.out.println("String 클래스가 생성되지 않았습니다");
		}		
			
		//	배열의 범위를 초과해서 접근하는 경우
		//	int array[] = { 1, 2, 3 };
		//	array[3] -> 	
		
		int arrayOne[] = { 1, 2, 3 };
		
		try {
			System.out.println(arrayOne[3]);
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("배열의 범위를 초과하였습니다");
		}		
		
		
		try {
			function();
		}catch(Exception e) {
			System.out.println("배열범위 초과!");
		}
	}
	
	static void function() throws ArrayIndexOutOfBoundsException {
		int array[] = { 1, 2, 3 };
		
		for(int i = 0;i < 4; i++) {
			System.out.println(array[i]);
		}		
	}	
	
}
