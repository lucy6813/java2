package sample35;

import java.util.Scanner;

public class Calculator {

	// 변수
	int number1, number2;
	String operator;
	int result;
	
	// 메소드
	void input() {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("첫번째 수 = ");
		number1 = sc.nextInt();
		
		System.out.print("(+, -, *, /) = ");
		operator = sc.next();
		
		System.out.print("두번째 수 = ");
		number2 = sc.nextInt();
	}
	
	void process() {
		switch(operator) {
			case "+":
				result = number1 + number2;
				break;
			case "-":
				result = number1 - number2;
				break;
			case "*":
				result = number1 * number2;
				break;
			case "/":
				result = number1 / number2;
				break;		
		}
	}
	

    void result() {
    	System.out.println(number1+" "+operator+" "+number2+"="+result);
    
    }
}




