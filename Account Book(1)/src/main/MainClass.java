package main;

import java.util.Scanner;
import dao.AccountDaoImp;
import dao.AccountBookDao;
import file.Fileproc;
import dto.AccountBookDto;
import single.Singleton;

public class MainClass {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		AccountBookDao dao = new AccountDaoImp();
		Fileproc fileproc = new Fileproc("accountBook");

		// 1. 프로그램 구동 시 파일 연동 자동 복원
		fileproc.load();

		// 2. 만약 복원된 데이터가 아예 없는 초기 상태라면 더미 데이터 3건 충전
		Singleton single = Singleton.getInstance();
		if (single.list.isEmpty()) { 
			single.list.add(new AccountBookDto("수입", 3000000, "월급", "6월 정기 급여","2026-06-11"));
			single.list.add(new AccountBookDto("지출", 12000, "식비", "김치찌개랑 커피","2026-06-11"));
			single.list.add(new AccountBookDto("지출", 35000, "교육/교재", "수학 문제집","2026-06-11"));
			System.out.println("📢 [안내] 초기 테스트용 가계부 더미 데이터 3건이 탑재되었습니다.");
			
		}

		// 3. 메인 무한 루프 제어 메뉴판
		while (true) {
			System.out.println("\n<<<< 가계부 관리 시스템 >>>>");
			System.out.println("1. 데이터 추가 (유동적 명목 선택)");
			System.out.println("2. 데이터 삭제");
			System.out.println("3. 데이터 검색 (제목/날짜)");
			System.out.println("4. 데이터 정보 수정");
			System.out.println("5. 전체내역 출력");
			System.out.println("6. 전체내역 저장");
			System.out.println("7. 프로그램 종료");

			System.out.print("번호 입력 >> ");
			int choice = sc.nextInt();

			switch (choice) {
			case 1:
				dao.insert();
				break;
			case 2:
				dao.delete();
				break;
			case 3:
				dao.search();
				break;
			case 4:
				dao.update();
				break;
			case 5:
				dao.allprint();
				break;
			case 6:
				dao.fileSave();
				break;
			case 7:
				System.out.println("프로그램을 안전하게 종료합니다.");
				sc.close();
				System.exit(0);
				break;
			default:
				System.out.println("잘못된 번호입니다. 1~7번 사이의 숫자만 입력해 주세요.\n");
				break;
			}
		}
	}
}