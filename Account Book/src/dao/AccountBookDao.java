package dao;


//💡 기존의 public class를 'public interface'로 변경하여 완벽한 설계도로 만듭니다.
public interface AccountBookDao {
	
	public void insert();   // 추가
	public void delete();   // 삭제
	public void search();   // 검색 (제목 또는 날짜)
	public void update();   // 수정
	public void allprint(); // 모두 출력
	public void fileSave(); // 파일 저장 (Imp에서 반드시 구현해야 함)
	public void fileLoad(); // 파일 불러오기 (Imp에서 반드시 구현해야 함)
	
	

}
