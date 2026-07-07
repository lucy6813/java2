package dao;

import java.util.ArrayList;
import java.util.Scanner;
import dto.AccountBookDto;
import file.Fileproc;
import single.Singleton;

// 💡 뻥 뚫려있던 클래스 시작 선언부를 다시 채워 넣었습니다!
public class AccountDaoImp implements AccountBookDao {

	private Scanner sc = new Scanner(System.in);
	
	public AccountDaoImp() {}
	
	@Override
	public void title() {
		// TODO Auto-generated method stub
		System.out.println("목적:");
		String title= sc.next();	
	}
	// 1. 가계부 데이터 추가
	@Override
	public void insert() {
		System.out.println("\n=====  가계부 내역 추가 =====");
				
		System.out.print("수입/지출 선택(수입 또는 지출 입력): ");
		String iokind = sc.next();
		
		System.out.print("금액 입력(숫자만): ");
		int money = sc.nextInt();
		
		System.out.print("제목 입력: ");
		String title = sc.next();
		
		System.out.print("내용 입력: ");
		String content = sc.next();
		
		System.out.print("날짜 입력(예: 2026-06-08): ");
		String adate = sc.next();
		
		AccountBookDto dto = new AccountBookDto(iokind, money, title, content, adate);
		
		Singleton single = Singleton.getInstance(); 
		single.list.add(dto);
		System.out.println("가계부 내역이 안전하게 추가되었습니다.");
	}
	
	// 2. 가계부 데이터 삭제
	@Override
	public void delete() {
		System.out.println("\n=====  가계부 내역 삭제 =====");
		allprint(); 
		
		Singleton single = Singleton.getInstance();
		if (single.list.isEmpty()) return;
		
		System.out.print("삭제할 내역의 번호를 입력하세요 >> ");
		int selectNo = sc.nextInt();
		int targetIndex = selectNo - 1;
		
		if(targetIndex >= 0 && targetIndex < single.list.size()) {
			AccountBookDto removedDto = single.list.remove(targetIndex);
			System.out.println(" [" + removedDto.getTitle() + "] 내역이 정상적으로 삭제되었습니다.");
		} else {
			System.out.println(" 잘못된 번호입니다. 삭제에 실패했습니다.");
		}
	}
	
	// 3. 가계부 내역 조건 검색
	@Override
	public void search() {
		Singleton single = Singleton.getInstance();
		if (single.list.isEmpty()) {
			System.out.println(" 검색할 데이터가 가계부에 존재하지 않습니다.\n");
			return;
		}

		System.out.println("\n=====  가계부 검색 =====");
		System.out.println("1. 제목 키워드로 검색");
		System.out.println("2. 날짜로 검색");
		System.out.print("검색 방식을 선택하세요 >> ");
		int searchMenu = sc.nextInt();
		
		boolean isFind = false;
		
		if (searchMenu == 1) {
			System.out.print("검색할 제목(키워드)을 입력하세요: ");
			String searchTitle = sc.next();
			
			for (int i = 0; i < single.list.size(); i++) {
				AccountBookDto dto = single.list.get(i);
				if (dto.getTitle().contains(searchTitle)) {
					System.out.println("[찾은 내역 - " + (i + 1) + "번] " + dto.toString());
					isFind = true;
				}
			}
			if (!isFind) {
				System.out.println(" '" + searchTitle + "' 키워드가 포함된 내역을 찾지 못했습니다.");
			}
			
		} else if (searchMenu == 2) {
			System.out.print("검색할 날짜를 입력하세요(예: 2026-06-08): ");
			String searchDate = sc.next();
			
			for (int i = 0; i < single.list.size(); i++) {
				AccountBookDto dto = single.list.get(i);
				if (dto.getAdate().contains(searchDate)) {
					System.out.println("[찾은 내역 - " + (i + 1) + "번] " + dto.toString());
					isFind = true;
				}
			}
			if (!isFind) {
				System.out.println(" '" + searchDate + "' 날짜에 해당하는 내역을 찾지 못했습니다.");
			}
		} else {
			System.out.println(" 잘못된 번호입니다. 1번 또는 2번만 선택해주세요.");
		}
		System.out.println();
	}
	
	// 4. 가계부 데이터 수정
	@Override
	public void update() {
		System.out.println("\n=====  가계부 내역 수정 =====");
		allprint();
		
		Singleton single = Singleton.getInstance();
		if (single.list.isEmpty()) return;
		
		System.out.print("수정할 내역의 번호를 입력하세요 >> ");
		int selectNo = sc.nextInt();
		int targetIndex = selectNo - 1;
		
		if(targetIndex >= 0 && targetIndex < single.list.size()) {
			AccountBookDto dto = single.list.get(targetIndex);
			
			System.out.print("새로운 제목 입력: ");
			dto.setTitle(sc.next());
			System.out.print("새로운 금액 입력: ");
			dto.setMoney(sc.nextInt());
			System.out.print("새로운 내용 입력: ");
			dto.setContent(sc.next());
			
			System.out.println(" 내역이 정상적으로 수정되었습니다.");
		} else {
			System.out.println(" 잘못된 번호입니다.");
		}
	}
	
	// 5. 모두 출력
	@Override
	public void allprint() {
		System.out.println("\n=====  가계부 전체 내역 조회 =====");
		
		Singleton single = Singleton.getInstance();
		if (single.list.isEmpty()) {
			System.out.println("접수한 가계부 내역이 하나도 없습니다.\n");
			return;
		}
		
		for(int i = 0; i < single.list.size(); i++) {
			AccountBookDto dto = single.list.get(i);
			System.out.println((i + 1) + "번방확인 -> " + dto.toString());
		}
		System.out.println();
	}

	// 설계도(인터페이스) 약속에 맞추기 위한 파일 저장/로드 메서드 추가
	
	@Override
	public void fileSave() {
		System.out.println(" 파일 저장을 실행합니다...");
		
		// Fileproc 객체를 새로 생성해서 싱글톤 창고의 데이터를 메모장에서 파일로 쓰기 처리!
		Fileproc fileproc = new Fileproc("accountBook");
		fileproc.save(); 
	}

	@Override
	public void fileLoad() {
		System.out.println(" 파일 불러오기를 실행합니다...");
		Fileproc fileproc = new Fileproc("accountBook");
		fileproc.load();
	}

}