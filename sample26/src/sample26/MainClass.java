package sample26;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		
		int number1, number2;
		String operator;
		int result=0;//일반 변수 정수형 박스
		// calculator 함수가 뱉는 값이 int 형태이기 때문에
		
		//입력
//		System.out.println("첫번째 수= ");
//		number1= sc.nextInt();
		number1= numberInput("첫번째 수= ");
		
		System.out.println("(+, -, * ,/) = ");
		operator =sc.next();
		
//		System.out.println("두번째 수= ");
//		number2= sc.nextInt();
		number2= numberInput("두번째 수 = ");//하나가지고 여러개를 쓸 수 있다
		
		//연산처리
		/*if(operator.equals("+")) {
			result = number1 + number2;
		}
		else if(operator.equals("-")) {
			result = number1 - number2;
		}
		else if(operator.equals("*")) {
			result = number1 * number2;
		}
		else if(operator.equals("/")) {
			result = number1 / number2;
		}
		*/
		result =calculator(number1 ,number2, operator);
		
		//결과출력
		System.out.println(number1+ " " +operator+" "+number2+"="+result);
	}
	
	
	//_____________________________________________	
	static int numberInput(String title) {
		Scanner sc= new Scanner(System.in);
		String strNumber;
		
		while(true) {
			System.out.println(title);
			strNumber=sc.next();
		
		//숫자인지 검사
		boolean isS =isNumber(strNumber);//isNumber라는 함수가 내놓는 결과가 boolean이기 때문에 boolean 변수를 만들어서 값을 저장
		if(isS == true) break; //숫자의 경우 탈출
		System.out.println("잘못 입력하셨습니다 다시 입력하세요");
	} 
	// double 변수 선언하면 float,byte,short,int,long 다 가능하다
		
		int number = Integer.parseInt(strNumber);//변경해서
		return number;//리턴으로돌린다
}
	//_____________________________________________				
	//숫자는검사못한다 //
		//utility함수 
//	
//	System.out.println("첫번째 수= ");
//	int number1= sc.nextInt();
//	
//	return number;
	//_____________________________________________		
	static boolean isNumber(String str) {
	      if(str == null || str.equals("") ) return false;
	      
	      boolean re = true;
	      for(int i = 0;i < str.length(); i++) {
	         char c = str.charAt(i);   // 한문자씩 산출
	         int asc = (int)c;         // 문자의 아스키코드로 변경
	         
	         if(asc < 48 || asc > 57) {
	            re = false;
	            break;
	         }         
	      }
	      return re;
	}

	//_____________________________________________	      
	      static int calculator(int number1, int number2, String operator) {
		    int result =0;
			if(operator.equals("+")) {
				result = number1 + number2;
			}
			else if(operator.equals("-")) {
				result = number1 - number2;
			}
			else if(operator.equals("*")) {
				result = number1 * number2;
			}
			else if(operator.equals("/")) {
				result = number1 / number2;
			}
			return result;
	   }
	//_____________________________________________      
	      
	      
}	

	

