package com.office.ex.member;

public class MemberService {

	public int signUp(MemberDto memberDto) {

		MemberDao memberDao = new MemberDao();
		int result = memberDao.insertNewMember(memberDto);
		
		return result;
		
	}

	public MemberDto signIn(MemberDto memberDto) {
		
		MemberDao memberDao = new MemberDao();
		MemberDto selectedMemberDto = memberDao.selectMemberByMemIdAndMemPw(memberDto);
		
		return selectedMemberDto;
	}

	public int remove(MemberDto memberDto) {

		MemberDao memberDao = new MemberDao();
		MemberDto selectedMemberDto = memberDao.selectMemberByMemIdAndMemPw(memberDto);
		
		int result = memberDao.deleteMemberByMemIdAndMemPw(selectedMemberDto);
		
		return result;
	}

	public MemberDto selectedMemberforIdAndPw(MemberDto memberDto) {

		MemberDao memberDao = new MemberDao();
		MemberDto selectedMemberDto = memberDao.selectMemberByMemIdAndMemPw(memberDto);
		
		return selectedMemberDto;

	}

	public int modify(MemberDto memberDto) {
		
		MemberDao memberDao = new MemberDao();
		int result = memberDao.updateByMemId(memberDto);
		
		if (result > 0) {
			System.out.println("업데이트 성공");
			
		} else {
			System.out.println("업데이트 실패");
			
		}
		
		return result;
	}

}
