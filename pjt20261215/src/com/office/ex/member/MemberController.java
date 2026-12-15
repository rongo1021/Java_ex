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
			int resultCallMemberMenu = runMemberMenu(memberDao, sc);
			
			if (resultCallMemberMenu > 0) {
				memberservice.setMemberMenu(resultCallMemberMenu, selectedService);
			}
			
			break;
			
		case 1:
			int resultSignUp = runSignUpMenu(memberDao, sc);
			
			if (resultSignUp > 0) {
				memberservice.setMenu(nowMemberId, selectedService);
			}
			
			break;
			
		case 2:
			int resultSignIn = runSignInMenu(memberDao, sc);
			
			if (resultSignIn > 0) {
				memberservice.setMenu(nowMemberId, selectedService);
			}
			
			break;
			
		case 3:
			int resultCallMemberEditMenu = runMemberEditMenu(memberDao, sc);
			
			if (resultCallMemberEditMenu > 0) {
				memberservice.setMemberEditMenu(resultCallMemberEditMenu, selectedService);
			}
			
			break;
			
		case 4:
			int resultCallEditPw = editPw(memberDao, getNowMemberId(), sc);
			
			if (resultCallEditPw > 0) {
				memberservice.setMenu(nowMemberId, selectedService);
			}
			
			break;
			
		case 5:
			int resultCallEditMail = editMail(memberDao, getNowMemberId(), sc);
			
			if (resultCallEditMail > 0) {
				memberservice.setMenu(nowMemberId, selectedService);
			}
			
			break;
			
		case 6:
			int resultCallEditPhone = editPhone(memberDao, getNowMemberId(), sc);
			
			if (resultCallEditPhone > 0) {
				memberservice.setMenu(nowMemberId, selectedService);
			}
			
			break;
			
		case 9:
			nowMemberId = null;
			memberservice.setMenu(nowMemberId, selectedService);
			
			break;
			
		case 10:
			
			break;
			
		default:
			break;
		}
		
		return selectedService;
	}
	
	private int runMemberMenu(MemberDao memberDao, Scanner sc) {
		
		System.out.println(MessageConstants.MENU_MEMBER);
		
		int result = sc.nextInt();
		
		return result;
	}
	
	private int runMemberEditMenu(MemberDao memberDao, Scanner sc) {
		
		System.out.println(MessageConstants.MENU_MEMBER_EDIT);
		
		int result = sc.nextInt();
		
		return result;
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
	
	private int runSignInMenu(MemberDao memberDao, Scanner sc) {
		
		System.out.println(MessageConstants.INPUT_ID);
		String memId = sc.next();
		System.out.println(MessageConstants.INPUT_PW);
		String memPw = sc.next();
		
		MemberDto memberDto = new MemberDto(memId, memPw, null, null);
		
		int result = memberservice.checkMember(memberDto, memberDao);
		
		if (result == 1) {
			System.out.println(MessageConstants.SIGNIN_SUCCESS);
			setNowMemberId(memId);
			return result;
		} else {
			System.out.println(MessageConstants.SIGNIN_FAIL);
			return result;
		}
	}
	
	private int editPw(MemberDao memberDao, String memId, Scanner sc) {
		
		System.out.println(MessageConstants.INPUT_PW);
		String memPw = sc.next();
		
		MemberDto memberDto = new MemberDto(memId, memPw, null, null);
		int result = memberservice.checkMember(memberDto, memberDao);
		
		if (result == 1) {
			
			System.out.println(MessageConstants.INPUT_NEW_PW);
			String newPw = sc.next();
			memberDto.setMemPw(newPw);
			
			result = memberservice.editPw(memberDto, memberDao);
			
		}
		
		return 1;
	}
	
	private int editMail(MemberDao memberDao, String memId, Scanner sc) {
		
		System.out.println(MessageConstants.INPUT_PW);
		String memPw = sc.next();
		
		MemberDto memberDto = new MemberDto(memId, memPw, null, null);
		int result = memberservice.checkMember(memberDto, memberDao);
		
		if (result == 1) {
			
			System.out.println(MessageConstants.INPUT_NEW_MAIL);
			String newMail = sc.next();
			memberDto.setMemMail(newMail);
			
			result = memberservice.editMail(memberDto, memberDao);
			
		}
		
		return 1;
	}
	
	private int editPhone(MemberDao memberDao, String memId, Scanner sc) {
		
		System.out.println(MessageConstants.INPUT_PW);
		String memPw = sc.next();
		
		MemberDto memberDto = new MemberDto(memId, memPw, null, null);
		int result = memberservice.checkMember(memberDto, memberDao);
		
		if (result == 1) {
			
			System.out.println(MessageConstants.INPUT_NEW_PHONE);
			String newPhone = sc.next();
			memberDto.setMemPhone(newPhone);
			
			result = memberservice.editPhone(memberDto, memberDao);
			
		}
		
		return 1;
	}
	
	

	public String getNowMemberId() {
		return nowMemberId;
	}

	public void setNowMemberId(String nowMemberId) {
		this.nowMemberId = nowMemberId;
	}

}
