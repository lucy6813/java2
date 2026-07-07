package com.mbc.addr.dao;

import java.util.Scanner;
import java.util.ArrayList;
import com.mbc.addr.dto.AddressBookDto;

public class AddressBookDaoImp implements AddressBookDao{

	Scanner sc =new Scanner(System.in);
		
ArrayList<AddressBookDto> list = new ArrayList<>();
		
	//CRUd
//	public AddressBookDaoImp() {
//		list.add(new AddressBookDto("민지",20,"010-1111-1111","서울시 강남구","고교동창"));
//		list.add(new AddressBookDto("신유",21,"010-2222-2222","수원시 팔달구","고교동창"));
//		list.add(new AddressBookDto("장원영",23,"010-3333-3333","울산시 중구","대학선배"));
//		list.add(new AddressBookDto("원빈",25,"010-4444-4444","인천시 부평구","대학선배"));
//	}
		@Override
		public void insert() {
			System.out.println("\n--주소록--");
			System.out.print("이름 입력:");
			String name=sc.next();
			
			System.out.print("나이 입력");
			int age= sc.nextInt(); 
			
			System.out.print("전화번호 입력");
			String phone= sc.next(); 
			
			System.out.print("주소 입력");
			sc.nextLine();
			String address= sc.nextLine(); 
			
			System.out.print("메모(고교동창/대학선배) 입력");
			String memo= sc.next();
			
			Sigleton single =Singleton.getInstance();
			
			
			AddressBookDto dto= new AddressBookDto(name,age, phone, address, memo);
			list.add(dto);
			System.out.println(" 성공적으로 추가되었습니다.");
			
		}
		//모두 출력 기능 구현
		@Override
		public void delete() {
			System.out.println("삭제기능을 실행합니다");
		}//주소록을 삭제하였습니다
		@Override
		public void selectName() { //이름->출력
			System.out.println("이름을 검색합니다");
		}
		@Override
		public void selectAge() { 
			System.out.println("나이를 검색합니다");
		}
		
		@Override
		public void selectMenu() {
			System.out.println("데이터를 검색합니다");
		}
		@Override
		public void update() {
			System.out.println("수정할 데이터를 입력해주세요");
		}
		@Override
		public void allprint() {
			System.out.println("모든 데이터를 출력하였습니다 ");
		}
		@Override
		public void fileSave() {
			System.out.println("파일을 저장하였습니다");
			// FilePorc 파일에 만들어둔 저장 함수를 호출하면서 현재 주소록 리스트(list)를 넘겨줍니다.
//			com.mbc.addr.file.FilePorc.fileSave(list);
		}
		@Override
		public void fileLoad() {
			System.out.println("파일을 출력하였습니다");
			// FilePorc 파일에서 불러온 파일 데이터를 현재 리스트(list)에 그대로 덮어씌웁니다.
//			this.list = com.mbc.addr.file.FilePorc.fileLoad();
		}
	
}
