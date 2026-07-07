package sample25;

import java.util.Arrays;

public class MainClass {

	//public static void main(String[] args) {
		              //함수 문자열 배열 아큐먼트스
		// TODO Auto-generated method stub //파라미터
		/*
		  function: 함수
		  			 들어가는 값(들) -> parameter,매개변수 ,인수, 인자 외부로부터 들어가는 값이 있다
		 			 처리(함수안)
		             나오는 값 -> return value
		 */  
	/*	                
	 //함수의 호출
	double d = function(3); //3-> argument
	System.out.println("d= "+d);
	//코드가 있어야될 함수 자리가 한줄로 되어있다
	function(7);
	function(7);
	//함수의 정의
	////////////////////////////////
	//함수명:function
	//parameter: int (정수)
	//return:double(소수)
	//내용:정수를 2로 나눈 기능을 하는 함수
	////////////////////////////////
	
	//함수의 정의
	static double function(int num) { // num->parameter
//		                	       파라미터
	 doble rnum;
	rnum = (double)num / 2;
		    		 
	return (double)rnum/ 2;
	}
	}                               
	//자바의 정의는 클래스
	//public static void main(String[] args) {
       // 함수 문자열 배열 아큐먼트스
    //함수의 종류
    // parametwr 가 없는 함수
    // return value가 없는 함수
   /*
		function();
	}
		static void function() {
			System.out.println("function() 호출");
		}
		*/
		public static void main(String[] args) {
			//parameter 만 있는 함수
			function(3,'A',123.456);
			
			int array[]= {1, 2, 3}; // 1,2,3=value
			functionOne(n,array1);
			System.out.println(Arrays.toString(array1));
			
			int n=1;
			int array1[] = {1,2};
			functionTwo("n="+n);
			System.out.println("n");
			
		}
		static void function(int i,char c,double d) {
			System.out.println(i + " " + c + " " + d);
			System.out.println("function(int i,char c, double d)호출");
		}
		
		char ch[]= {'A','B','C'};
		double arr[] = {1.2, 2.3 ,3.4};
	    functionThree(ch,arr);
	    System.out.println(Arrays.toString(ch));
	    System.out.println(Arrays.toString(arr));
        }

	    
		static void functionOne(int arr[]){
			//매개변수는 동일한 이름일 필요없다 array
			for (int i = 0; i < arr.length; i++) {
				//System.out.println(arr[i]);
			arr[i]= arr[i] * 2;
				
			}
				
			} 
		//                      value, address(reference)
		static void functionTwo(int n, int arr[]) {
			n = n * 2;//일반변수를 곱해준것
			for (int i = 0; i < arr.length; i++ ){//배열변수를 곱해준것
				arr[i]=arr[i] *2;
			}
		}
		static void functionThree(char ch[],double arr[]) {
			for (int i = 0; i < ch.length; i++) {//ch에대한 포문들어간다
				ch[i]=(char)((int)ch[i] + 32);
			}
			for (int i = 0; i < arr.length; i++) {
				arr[i] = arr[i]* 10;
				//변수가 넘어가면 값이 넘어간다
			}
		}
		/**/
		public static void main(String[] args) {
			//parameter 는 없고 return value만 있음
			int num = function();
			System.out.println(num);
			
//			double d = Math.random() * 3);//랜덤 단독 쓰임은 돌려주는 거 없다//더블은 돌려주는 값
//			System.out.println(d);
			double d = (int)(Math.random() * 3);
			System.out.println(d);
			
			
			int r = myRandom(3,5);
			
//			int i= function();
//			System.out.println(function());
					          //리턴값이 있을때 
		}
		
			static int function(){
				int number = 3;
				return number;
		}
			//                        1        5
			static int myRandom(int start,int end) {
				int r=(int)(Math.random()* end) + start+1;
				return r;
			
			}
		}
	

