package com.office.ex.member;

public class MemberDto {

	private int memNo;
	private String memId;
	private String memPw;
	private String memMail;
	private String memRegDate;
	
	public MemberDto() {
		
	}

	public MemberDto(int memNo, String memId, String memPw, String memMail, String memRegDate) {
		this.memNo = memNo;
		this.memId = memId;
		this.memPw = memPw;
		this.memMail = memMail;
		this.memRegDate = memRegDate;
	}
	
	public MemberDto(String memId, String memPw, String memMail) {
		this.memId = memId;
		this.memPw = memPw;
		this.memMail = memMail;
	}

	public int getMemNo() {
		return memNo;
	}

	public void setMemNo(int memNo) {
		this.memNo = memNo;
	}

	public String getMemId() {
		return memId;
	}

	public void setMemId(String memId) {
		this.memId = memId;
	}

	public String getMemPw() {
		return memPw;
	}

	public void setMemPw(String memPw) {
		this.memPw = memPw;
	}

	public String getMemMail() {
		return memMail;
	}

	public void setMemMail(String memMail) {
		this.memMail = memMail;
	}

	public String getMemRegDate() {
		return memRegDate;
	}

	public void setMemRegDate(String memRegDate) {
		this.memRegDate = memRegDate;
	}
	
}
