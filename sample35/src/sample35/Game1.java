package sample35;

import java.util.Scanner;

public class Game1 {
	
	int rand_num, user_num;
	boolean clear;   //boolean clear;->게임

	void init() {	// random 숫자 설정
		clear = false;		
		rand_num = (int)(Math.random() * 100) + 1;
		System.out.println("rand_num:" + rand_num);
	}
	void input() {	// user 입력
		Scanner sc = new Scanner(System.in);
		System.out.print("1 ~ 100사이의 숫자 = ");
		user_num = sc.nextInt();
	}
	void play() {	// loop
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
}


