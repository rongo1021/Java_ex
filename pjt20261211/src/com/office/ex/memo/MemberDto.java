package com.office.ex.memo;

public class MemberDto {
	
	private String memPw;
	private String memPhone;
	private String memMail;

	public MemberDto(String memPw, String memMail, String memPhone) {
	    this.memPw = memPw;
	    this.memMail = memMail;
	    this.memPhone = memPhone;
	}

	public String getMemPw() {
		return memPw;
	}

	public void setMemPw(String memPw) {
		this.memPw = memPw;
	}

	public String getMemPhone() {
		return memPhone;
	}

	public void setMemPhone(String memPhone) {
		this.memPhone = memPhone;
	}

	public String getMemMail() {
		return memMail;
	}

	public void setMemMail(String memMail) {
		this.memMail = memMail;
	}
	
}
