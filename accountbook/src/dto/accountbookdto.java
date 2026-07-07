package dto;

public class accountbookdto {
	private String title;
	private String iokind;
	private int money;
	private String adate;
	public accountbookdto(String title, String iokind, int money, String adate) {
		super();
		this.title = title;
		this.iokind = iokind;
		this.money = money;
		this.adate = adate;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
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
	public String getAdate() {
		return adate;
	}
	public void setAdate(String adate) {
		this.adate = adate;
	}
	@Override
	public String toString() {
		return "accountbookdto [title=" + title + ", iokind=" + iokind + ", money=" + money + ", adate=" + adate + "]";
	}
	
}
