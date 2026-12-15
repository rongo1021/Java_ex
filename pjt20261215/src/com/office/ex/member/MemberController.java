package com.office.ex.member;

public class MemberController {

	MemberService memberservice = new MemberService();
	
	public int isLoggedIn() {
		int result = memberservice.isLoggedIn();
		return result;
	}

}
