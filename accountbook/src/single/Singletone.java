package single;

import java.util.ArrayList;
import java.util.List;

import dto.accountbookdto;

public class Singletone {
		// 1. 단 하나의 창고 주소를 담을 변수 (sc)
	    //List-> 타자 입력 =><AccountBookDto> ->import생성 =>
		//new ArrayList<AccountBook>-> import생성\아래 코드
		private static Singleton sc= null;
		// 2. 가계부 데이터 수백 개를 담을 진짜 바구니 (list)
		public List<AccountBookDto>list;
		
		private Singleton() {
			// 3. 창고가 처음 개설될 때, 이 바구니도 메모리에 딱 한 번 만들어집니다!
			list = new ArrayList<AccountBookDto>();
		}
		
		public static Singleton getInstance() {
			if(sc == null) {
				sc = new Singleton();
			}
			return sc;
		}
	}

}
