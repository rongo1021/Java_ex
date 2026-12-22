package com.office.ex.member;

public class MemberService {

	public int sinup(MemberDto memberDto) {
		
		MemberDao memberDao = new MemberDao();
		int result = memberDao.insertNewMember(memberDto);
		
		return result;
		
	}

	public void signIn(MemberDto memberDto) {

		MemberDao memberDao = new MemberDao();
		memberDao.selectMemberByMemIdAndMemPw(memberDto);
		
		
		
		
	}

}
