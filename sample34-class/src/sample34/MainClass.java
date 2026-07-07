package sample34;

public class MainClass {

	public static void main(String[] args) {
		  //함수
		/* class: 객체지향의 설계자
		 *       (멤버)변수
		 *       (멤버)메소드
		 *       
		 *       형식:
		 *       (클래스)설계도
		 *       class 클래스명{
		 *       
		 *         변수의 선언부
		 *         
		 *         메소드 선언부 == 함수
		 *         }
		 *         (객체)생성
		 *         클래스명 변수 = new 클래스명(); ->
		 *         scanner sc = new Scanner;
		 *         변수 -> 객체,object,instance(주체)
		 *         
		 *         변수.메소드()를 통해서 접근할수있다
		 *         변수.멤버변수 = 1;
		 *         *자바는 동적할당 new 클래스명();
		 *         *클래스명 변수 주소/실제영역은 변수다 /클래스명은 아니다
		 */
		 
		//객체를 생성
		MyClass cls= new MyClass();
		//cls: 객체, instance
		
		
		cls.method();
		//멤버 함수에 접근하는 방식
		
		cls.number= 10;
		cls.name = "성춘향";
		cls.height=157.3;
		//멤버 변수에 접근하는 방식

	}

}
