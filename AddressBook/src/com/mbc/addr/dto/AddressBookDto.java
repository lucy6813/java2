package com.mbc.addr.dto;

public class AddressBookDto {
        //column(항목)
	//고교동창 정보 항목 정의 클래스
    //AdressBook dao=new AdressBookImp
	private String name,phone,address,memo ; //이름
	private int age; //나이
//	private String phone; //전화번호
//	private String address; //주소
//	private String memo; //메모(예: 고교동창)
	
    //생성자 (construtor1)
	public AddressBookDto(String name, int age, String phone, String adress, String memo) {
		this.name =name;
		this.phone =phone;
		this.address =address;
		this.memo =memo;
	}
	// 데이터를 꺼내고 넣기 위한 Getter / Setter 메소드들

	public String getName() {
		return name;
	}


	public int getAge() {
		return age;
	}

	public String getPhone() {
		return phone;
	}



	public String getAdress() {
		return address;
	}



	public String getMemo() {
		return memo;
	}
	 
	@Override
	public String toString() {
		return "AddressBookDto [이름=" + name + ", 나이="+ age +",전화번호=" + phone + ", 주소=" + address + ", 메모=" + memo + "]";
	}

}
