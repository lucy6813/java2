package com.mbc.addr.dao;

public interface AddressBookDao {
	
    // CRUD
	public void insert();  //추가
	public void delete();  //삭제
	public void search();

	public void selectMenu(); //선택메뉴
	public void update(); //수정
	public void allprint(); //모두 출력
	
	
	public void fileSave();  //파일저장
	public void fileLoad();  //파일 불러오기

	
}
