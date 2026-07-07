package dto;

public class AccountBookDto {
	private String iokind; //수입/지출
	private int money;
	private String title; //제목
	private String content; // 내용
	private String adate; //날짜
	public AccountBookDto() {
	}//일반 생성자 .타자로 ctrl+enter
	public AccountBookDto(String iokind, int money, String title, String content, String adate) {
		super();
		this.iokind = iokind;
		this.money = money;
		this.title = title;
		this.content = content;
		this.adate = adate;
	} //생성자 Constructor using Fields 만들기
	// => 총 생성자 2개 만들어야함
	
	public String getIokind() {
		return iokind;
	}
	public void setIokind(String iokind) {
		this.iokind = iokind;
	}
	public int getMoney() {
		return money;
	}
	public void setMoney(int money) {
		this.money = money;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public String getAdate() {
		return adate;
	}
	public void setAdate(String adate) {
		this.adate = adate;
	}
	@Override
	public String toString() {
		return "가계부 [수입/지출=" + iokind + ", 금액=" + money + ", 목적=" + title + ", 내용=" + content
				+ ", 날짜=" + adate + "]";
	}
	
	
	
	
}
