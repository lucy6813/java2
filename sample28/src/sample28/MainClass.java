package sample28;

public class MainClass {
	public static void main(String[] args) {
		/*
			Exception : 예외(처리) -> error
			
			계산기 -> a(65)  0 ~ 9 
			
			목적: 예외의 값이 산출되더라도 프로그램의 진행을 하기 위해서
			
			형식:
				try{
					
					예외가 나올 가능성이 있는 코드
				
				}catch(예외클래스 e){
					메세지
				}
				
				
				
				try{
					
					예외가 나올 가능성이 있는 코드
				
				}catch(예외클래스1 e){
					메세지
				}catch(예외클래스2 e){
					메세지
				}catch(예외클래스3 e){
					메세지
				}
				finally{
					// 무조건 실행
				}				
				
		*/
		
		int array[] = { 1, 2, 3 };
		
		try {
			for(int i = 0;i < 4; i++) {
				System.out.println(array[i]);
			}
		}catch(ArrayIndexOutOfBoundsException e) {
			// System.out.println("Array 예외발생!");
			// e.printStackTrace();
			System.out.println(e.getMessage());
		}
		
		System.out.println("프로그램 진행");
		
	}
}

