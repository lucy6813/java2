package sample31;

import java.io.File;
import java.io.IOException;

public class MainClass {
	public static void main(String[] args) {
		/*
			소스코드 -> logic 구현한다			
			file, database -> 기능
			
			목적: 데이터의 저장(save) 및 불러오기(load)
			            쓰기(write)    읽기(read)
			            
			*.txt 
			
			*.exe *.jpg *.mkv *.mp4
			
			*.dll -> Dynamic Link Library(동적 연결 모듈)
			*.lib -> Library(정적 모듈)
			-> *.jar		
		*/
		
		// C 드라이브에 파일 목록을 검색
		/*
		File file = new File("D:\\");
		
		String fileList[] = file.list();
		
		for (int i = 0; i < fileList.length; i++) {
			System.out.println(fileList[i]);
		}
		*/
		
		
		// 파일 + 디렉토리(폴더) 검색
		/*
		File file = new File("D:\\");
		
		File fileList[] = file.listFiles();		
		for (int i = 0; i < fileList.length; i++) {
			if(fileList[i].isFile()) {
				System.out.println("[파일]" + fileList[i].getName());				
			}
			else if(fileList[i].isDirectory()) {
				System.out.println("[폴더]" + fileList[i].getName());
			}
			else {
				System.out.println("[?]" + fileList[i].getName());
			}
		}
		*/
		
		
		
		// 파일 생성
		File newfile = new File("D:\\tmp\\newfile.txt");
								
		try {
			if(newfile.createNewFile()) {
				System.out.println("파일 생성 성공!");
			}else {
				System.out.println("기존의 파일이 존재합니다");
			}
			
		} catch (IOException e) {			
			e.printStackTrace();
		}
		
		
		// 파일의 존재 여부
		if(newfile.exists()) {
			System.out.println("파일이 존재합니다");
		}else {
			System.out.println("파일이 존재하지 않습니다");
		}
		
		// 파일의 읽기 여부
		if(newfile.canRead()) {
			System.out.println("파일을 읽을 수 있습니다");
		}else {
			System.out.println("파일을 읽을 수 없습니다");
		}
		
		// 파일 읽기전용 설정
		newfile.setReadOnly();
		
		// 파일의 쓰기 여부
		if(newfile.canWrite()) {
			System.out.println("파일쓰기를 할 수 있습니다");
		}else {
			System.out.println("파일쓰기를 할 수 없습니다");
		}
		
		// 파일 삭제
		newfile.delete();
		
	}
}







