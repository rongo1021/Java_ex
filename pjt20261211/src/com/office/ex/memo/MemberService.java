package com.office.ex.memo;

public class MemberService {

	public int signUp(String memId, MemberDto memberDto, MemberDao memberDao) {
		int result = searchMemberById(memId, memberDao);
		
		if (result == 1) {
			return 0;
		}
		
		result = memberDao.insertNewMember(memId, memberDto);
		
		return result;
	}

	public int signIn(String memId, String memPw, MemberDao memberDao) {
		int result = checkMember(memId, memPw, memberDao);
		return result;
	}

	public int delMem(String memId, String memPw, MemberDao memberDao) {
		int result = checkMember(memId, memPw, memberDao);
		
		if (result == 0) {
			return result;
		}
		
		result = memberDao.delMem(memId);
		
		return result;
	}

	public int checkMember(String memId, String memPw, MemberDao memberDao) {
		int result = searchMemberById(memId, memberDao);

		if (result == 0) {
			return result;
		}

		result = searchMemberByPw(memId, memPw, memberDao);

		return result;
	}
	
	public int searchMemberById(String memId, MemberDao memberDao) {
		int result = memberDao.searchMemberById(memId);
		
		return result;
	}
	
	public int searchMemberByPw(String memId, String memPw, MemberDao memberDao) {
		int result = memberDao.searchMemberByPw(memId, memPw);
		
		return result;
		
	}

	public int setMemPw(String memId, String memPw, MemberDao memberDao) {
		int result = searchMemberById(memId, memberDao);

		if (result == 0) {
			return result;
		}

		result = memberDao.setMemPw(memId, memPw);
		return result;
	}

	public int setMemMail(String memId, String memMail, MemberDao memberDao) {
		int result = searchMemberById(memId, memberDao);

		if (result == 0) {
			return result;
		}

		result = memberDao.setMemMail(memId, memMail);
		return result;
	}

	public int setMemPhone(String memId, String memPhone, MemberDao memberDao) {
		int result = searchMemberById(memId, memberDao);

		if (result == 0) {
			return result;
		}

		result = memberDao.setMemPhone(memId, memPhone);
		return result;
	}
	
}
