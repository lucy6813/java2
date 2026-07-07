package sample24;

public class MainClass {
	public static void main(String[] args) {
		/*
			function : 함수, processor(처리자) 
			
			목적: 코드의 간략화
				 동일한 처리 코드를 집약적으로 작성가능
				 
			형식:			
							parameter, 매개변수, 인수, 인자
				자료형 함수명( 자료형 가상인수, 자료형 가상인수,...  ){
					
					함수의 내부처리
					
					return 값;	<- return value(값) 			
				}	
		*/
		
		int n = function(1, "hello");
		System.out.println("n = " + n);
		
		
		int number1, number2;
		int result;
		String operator;
		
		number1 = 23;
		number2 = 12;
		operator = "+";
		
		result = calculator(number1, number2, operator);
		/*
		switch(operator) {
			case "+":
				result = number1 + number2;
				break;	
			case "-":
				result = number1 - number2;
				break;
		}*/
		
		
		char ch = 'G';
		/*
		int asc = ch;
		asc = asc + 32;
		char answer = (char)asc;
		
		System.out.println("answer:" + answer);
		*/
		char ans = Lower(ch);
		System.out.println("ans:" + ans);
	}
	
	// 함수의 정의        파라메터는 2개 첫번째 파라미터 int, 두번째 파라미터 문자열
	static int function(int num, String str) {
		
		// 처리
		System.out.println("function 호출");
		
		return 3;	// 리턴값(돌려주는 값) int	 
	}
	
	// 계산기
	static int calculator(int n1, int n2, String oper) {
		int result = 0;
		
		switch(oper) {
			case "+":
				result = n1 + n2;
				break;
			case "-":
				result = n1 - n2;
				break;
		}
		
		return result;
	}
	
	static char Lower(char c) {
		int asc = c;
		asc = asc + 32;
		char answer = (char)asc;
		
		return answer;
	}
	
}




