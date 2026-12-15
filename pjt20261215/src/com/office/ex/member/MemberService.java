package com.office.ex.member;

public class MemberService {

	private String nowMemberId = null;

	private String getNowMemberId() {
		return nowMemberId;
	}

	private void setNowMemberId(String nowMemberId) {
		this.nowMemberId = nowMemberId;
	}

	public int isLoggedIn() {
		
		if (getNowMemberId() != null) {
			return 1;
		}
		
		return 0;
	}
	
	
}
