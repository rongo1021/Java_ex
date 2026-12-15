package com.office.ex.member;

import com.office.ex.menu.MenuDto;

public class MemberService {

	public int signUp(MemberDto memberDto, MemberDao memberDao) {

		int result = searchMemberById(memberDto, memberDao);
		
		if (result == 0) {
			result = memberDao.insertNewMember(memberDto);
		}
		
		return result;
		
	}
	
	public int signIn(MemberDto memberDto, MemberDao memberDao) {
		
		int result = searchMemberById(memberDto, memberDao);
		
		if (result == 1) {
			result = searchMemberByPw(memberDto, memberDao);
		}
		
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

	public void setMenuForSignUp(MenuDto selectedService) {
		
		selectedService.setSelectedServiceName(0);
		selectedService.setSelectedServiceMenu(0);
		
	}
	
public void setMenuForSignIn(MenuDto selectedService) {
		
		selectedService.setSelectedServiceName(0);
		selectedService.setSelectedServiceMenu(0);
		
	}

}
