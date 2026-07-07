package sample27;

public class MainClass {
	public static void main(String[] args) {
		/*
			Over Load : 함수명은 같고 				<> Over Ride
						parameter(매개변수)의 자료형이나
						매개변수의 갯수가 다른 함수들
						
			imagePaint(int x, int y)
			imagePaint(int x, int y, int alpha)
		*/	
		function();
		
		function('C');
		
		function('A', 128);
		
		function(245, 'B');
		
		int number10 = Integer.parseInt("123");	// 갯타 -> getter 		
		int number210 = Integer.parseInt("1100", 2);	// 2진수 -> 10진수		
		int number1610 = Integer.parseInt("A3", 16);	// 16진수 -> 10진수 
		
		print( 1 );
		print( 1, 2 );
		print( 1, 2, 3 );
		
		System.out.printf("hello %d", 100);
		System.out.printf("world %f %c", 12.34, 'A');
		
	}
	
	static void function() {
		System.out.println("function() 호출");
	}
	
//	static int function() {		
//		return 1;
//	}
	
	static void function(char c) {
		System.out.println("function(char c) 호출");
	}
	
	static void function(char c, int num) {
		System.out.println("function(char c, int num) 호출");
	}
	
	static void function(int num, char c) {
		System.out.println("function(int num, char c) 호출");
	}
	
	// 가변인수
	static void print(int...num) {
		for(int i = 0;i < num.length; i++) {
			System.out.println(num[i]);
		}		
	}
	

}




