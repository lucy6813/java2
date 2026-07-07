package com.mbc.addr.main;

import java.util.Scanner;

import com.mbc.addr.dao.AddressBookDao;
import com.mbc.addr.dao.AddressBookDaoImp;
import file.Fileproc;

public class Main {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		AddressBookDao dao = new AddressBookDaoImp();

		while(true) {
			// menu
			System.out.println("<<< 주소록 >>>");
			System.out.println("1.데이터 추가");
			System.out.println("2.데이터 삭제");
			System.out.println("3.데이터 제목 검색");
         	System.out.println("4.데이터 수정");
			System.out.println("5.모두 출력");
			System.out.println("6.데이터 저장");
			
			System.out.print("번호 입력 >> ");
			int work = sc.nextInt();
			
			switch(work) {
				// 1.추가
				case 1:
					dao.insert();
					break;
				// 2.삭제
				case 2:
					dao.delete();
					break;
				// 3.검색
				case 3:
					dao.search();
					break;
				// 4.수정
				case 4:
					dao.update();
					break;
				// 5.모두출력
				case 5:
					dao.allprint();
					break;
				// 6.데이터 저장
				case 6:
					dao.fileSave();
					break;
			}		
		}
	}
}
