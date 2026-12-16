package com.office.ex.member;

import com.office.ex.CommonData;

public class MemberService {

	public int signUp(MemberDto memberDto, MemberDao memberDao) {

		int result = 1 - searchMemberById(memberDto, memberDao);
		
		if (result == 1) {
			result = memberDao.insertNewMember(memberDto);
		}
		
		return result;
		
	}
	
	public int checkMember(MemberDto memberDto, MemberDao memberDao) {
		
		int result = searchMemberById(memberDto, memberDao);
		
		if (result == 1) {
			result = searchMemberByPw(memberDto, memberDao);
		}
		
		return result;
		
	}
	
	public int editPw(MemberDto memberDto, MemberDao memberDao) {
		
		int result = memberDao.editPw(memberDto, memberDao);
		
		return result;
		
	}
	
	public int editMail(MemberDto memberDto, MemberDao memberDao) {
		
		int result = memberDao.editMail(memberDto, memberDao);
		
		return result;
		
	}

	public int editPhone(MemberDto memberDto, MemberDao memberDao) {
		
		int result = memberDao.editPhone(memberDto, memberDao);
		
		return result;
		
	}
	
	private int searchMemberById(MemberDto memberDto, MemberDao memberDao) {
		
		int result = memberDao.searchMemberById(memberDto.getMemId());
		
		return result;
		
	}
	
	private int searchMemberByPw(MemberDto memberDto, MemberDao memberDao) {
		
		int result = memberDao.searchMemberByPw(memberDto);
		
		return result;
		
	}

	public void setMenu(CommonData commonData) {
		
		String memId = commonData.getUserName();
		
		if (memId != null) {
			commonData.setUserName(memId);
		} else {
			commonData.setUserName(null);
		}
		
		commonData.setSelectedServiceName(0);
		commonData.setSelectedServiceMenu(0);
		
	}
	
	public void setMemberMenu(int selectedMenuNumber, CommonData commonData) {
		
		switch (selectedMenuNumber) {
		case 1:
			commonData.setSelectedServiceMenu(3);
			break;
		case 2:
			commonData.setSelectedServiceMenu(10);
			break;
		case 99:
			
			break;

		default:
			break;
		}
		
	}
	
	public void setMemberEditMenu(int selectedMenuNumber, CommonData commonData) {
		
		switch (selectedMenuNumber) {
		case 1:
			commonData.setSelectedServiceMenu(4);
			break;
		case 2:
			commonData.setSelectedServiceMenu(5);
			break;
		case 3:
			commonData.setSelectedServiceMenu(6);
			break;
		case 99:
			
			break;

		default:
			break;
		}
		
	}
}
