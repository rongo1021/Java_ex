package com.office.ex.member;

import java.util.Scanner;

import com.office.ex.MessageConstants;
import com.office.ex.menu.MenuDto;

public class MemberController {

	MemberService memberservice = new MemberService();
	private String nowMemberId = null;
	
	public MenuDto excute(MenuDto selectedService, MemberDao memberDao ,Scanner sc) {
		
		switch (selectedService.getSelectedServiceMenu()) {
		case 0:
			
			break;
			
		case 1:
			int resultSignUp = runSignUpMenu(memberDao, sc);
			
			if (resultSignUp > 0) {
				memberservice.setMenuForSignUp(selectedService);
			}
			
			break;
			
		case 2:
			int resultSignIn = runSignInMenu(memberDao, selectedService, sc);
			
			if (resultSignIn > 0) {
				memberservice.setMenuForSignIn(selectedService);
			}
			
			break;
			
		case 3:
			
			break;
			
		case 9:
			
			break;
			
		default:
			break;
		}
		
		return selectedService;
	}

	private int runSignUpMenu(MemberDao memberDao, Scanner sc) {
		
		System.out.println(MessageConstants.INPUT_ID);
		String memId = sc.next();
		System.out.println(MessageConstants.INPUT_PW);
		String memPw = sc.next();
		System.out.println(MessageConstants.INPUT_MAIL);
		String memMail = sc.next();
		System.out.println(MessageConstants.INPUT_PHONE);
		String memPhone = sc.next();
		
		MemberDto memberDto = new MemberDto(memId, memPw, memMail, memPhone);
		
		int result = memberservice.signUp(memberDto, memberDao);
		
		if (result == 1) {
			System.out.println(MessageConstants.SIGNUP_SUCCESS);
			return result;
		} else {
			System.out.println(MessageConstants.SIGNUP_FAIL);
			return result;
		}
		
	}
	
	private int runSignInMenu(MemberDao memberDao, MenuDto selectedService, Scanner sc) {
		
		System.out.println(MessageConstants.INPUT_ID);
		String memId = sc.next();
		System.out.println(MessageConstants.INPUT_PW);
		String memPw = sc.next();
		
		MemberDto memberDto = new MemberDto(memId, memPw, null, null);
		
		int result = memberservice.signIn(memberDto, memberDao);
		
		if (result == 1) {
			System.out.println(MessageConstants.SIGNIN_SUCCESS);
			selectedService.setIsLoggedIn(1);
			this.nowMemberId = memId;
			return result;
		} else {
			System.out.println(MessageConstants.SIGNIN_FAIL);
			return result;
		}
	}

}
