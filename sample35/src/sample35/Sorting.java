package sample35;

import java.util.Scanner;

public class sort {

	public static void main(String[] args) {
		/*//변수선언x 처리
		//입력->정렬처리->결과출력
		void input() {
			int number[];
			boolean up; //오름/내림
			
			//encapsulation(캡슐화)
		}
		//입력 //멤버변수 2개면 된다
		void input() {
			Scanner sc= new Scanner(System.in);
			
			System.out.println("정렬할 숫자의 갯수=");
			int count=sc.nextInt();
			
			number=new int[count];
			
			for(int i=0; i< number.lenth;i++) {
				System.out.println((i+1)+"번째 수=");
				number[i] = sc.nextInt();
			}
			
			// 오름/내림
			System.out.print("(오름(1)/내림(2)) = ");
			int num = sc.nextInt();
			
			up=true;
			if(num==2) up = false;
		}
		//정렬처리
		void sort() {
			//int temp;
			
			for (int i=0; i <number.length -1; i++) {
				for(int j = i + 1; j < number.length; j++) {
					if(up) {
						if(number[i] > number[j]) {
//							temp = number[i];
//							number[i] = number[j];
//							number[j] = temp;
							
							
						}
		}
		//결과출력
		void result() {
			
			for(int i : number) {
				System.out.println(i+",");
		}
			void swap(int i,int j) {
				int temp = number[i];
				number [i] = number [j];
				number [j]= temp;
				
			
			}
		/*
		 * Sorting so=new Sorting(); so.input();
		 */
			
		int random_num,user_num;
		boolean clear;
	    int try_count;
	    
	    ArrayList<Integer> scoreBoard= new ArrayList<>();
	    /*자바에서 Collections.sort(scoreBord);라는 명령어를 실행하면,
	      이 scoreBord 상자 안에 무작위로 들어있던 점수들(예: [5, 2, 8])을 
	      컴퓨터가 스스로 크기를 비교해 [2, 5, 8]로 정렬해 줍니다.
	    */
	    Scanner
	    
	    while
	    	

	private boolean clear;	    void play() {	// loop
			int w = 0;
			
			while(w < 10) {
				input();		
				
				if(user_num > rand_num) {
					System.out.println("너무 큽니다");
				}
				else if(user_num < rand_num) {
					System.out.println("너무 작습니다");
				}
				else {
					System.out.println("빙고!");
					clear = true;
					break;
				}			
				
				w++;
			}
		}
	    void result() {	// clear/over
			if(clear) {
				System.out.println("Game Clear!");
			}else {
				System.out.println("Game Over");
	    
		}

	}


