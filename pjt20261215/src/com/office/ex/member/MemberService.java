package com.office.ex.member;

import com.office.ex.menu.MenuDto;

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

	public void setMenu(String memId, MenuDto selectedService) {
		
		if (memId != null) {
			selectedService.setIsLoggedIn(1);
		} else {
			selectedService.setIsLoggedIn(0);
		}
		
		selectedService.setSelectedServiceName(0);
		selectedService.setSelectedServiceMenu(0);
		
	}
	
	public void setMemberMenu(int num, MenuDto selectedService) {
		
		switch (num) {
		case 1:
			selectedService.setSelectedServiceMenu(3);
			break;
		case 2:
			selectedService.setSelectedServiceMenu(10);
			break;
		case 99:
			
			break;

		default:
			break;
		}
		
	}
	
	public void setMemberEditMenu(int num, MenuDto selectedService) {
		
		switch (num) {
		case 1:
			selectedService.setSelectedServiceMenu(4);
			break;
		case 2:
			selectedService.setSelectedServiceMenu(5);
			break;
		case 3:
			selectedService.setSelectedServiceMenu(6);
			break;
		case 99:
			
			break;

		default:
			break;
		}
		
	}
}
