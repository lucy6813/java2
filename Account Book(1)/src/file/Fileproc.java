package file;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import dto.AccountBookDto;
import single.Singleton;

public class Fileproc {
	
	public File file;
	
	public Fileproc(String filename) {
		//C:/tmp/ 경로에 저장 장치 매핑
    file = new File("C:/tmp/"+filename+ ".txt");
    
    try {
    	if(file.createNewFile()) {
    		System.out.println("파일 생성 성공");
    	}
    }catch (IOException e) {
    	e.printStackTrace();
    }
	}
	
	//데이터 저장
	public void save() {
		try {
			PrintWriter pw=new PrintWriter(new BufferedWriter(new FileWriter(file)));
			
			Singleton single =Singleton.getInstance();
			//싱글톤 내부의 변수명 'list'를 순회하며 가계부 데이터를 파일에 쓴다
			for(AccountBookDto dto: single.list) {
				String str = dto.getIokind() + "-"
                         + dto.getMoney() + "-"
                         + dto.getTitle() + "-"
                         + dto.getContent() + "-"
                         + dto.getAdate();
              pw.println(str);
			}
		
		pw.close();
		System.out.println("가계부 데이터 저장완료");
	} catch (IOException e) {
		e.printStackTrace();
	}
	}
	//수정한 곳: save() 메서드가 여기서 깔끔하게 닫힙니다.
	//닫는거 까먹지 말기

	
	//데이터 불러오기
	public void load() {
		try {
			BufferedReader br =new BufferedReader(new BufferedReader(new FileReader(file)));
			
			Singleton single = Singleton.getInstance();
			single.list.clear();
			
			String str="";
			while((str = br.readLine()) !=null) {
				
				String arr[]=str.split("-");
				
				AccountBookDto dto= new AccountBookDto(arr[0],
						                               Integer.parseInt(arr[1]),
													   arr[2],
													   arr[3],
													   arr[4]);
				single.list.add(dto);									 
			}
			br.close();
			
			
			
		}catch (FileNotFoundException e) {
			e.printStackTrace();
			
		}catch (IOException e) {
			e.printStackTrace();
		}
	}
}
	
//	public void save() {
//		try(BufferedWriter bw = new BufferedWriter(new FilWriter(file))){
//			
//			List<AccountDto> list =Singletone.getInstance().accountList;
//			var list = Singletone.getInstance().accountList;

