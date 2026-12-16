package com.office.ex.member;

import java.util.Scanner;

import com.office.ex.CommonData;
import com.office.ex.MessageConstants;

public class MemberController {

	MemberService memberservice = new MemberService();
	
	public CommonData excute(CommonData commonData, MemberDao memberDao ,Scanner sc) {
		
		switch (commonData.getSelectedServiceMenu()) {
		case 0:
			int resultCallMemberMenu = runMemberMenu(memberDao, sc);
			
			if (resultCallMemberMenu > 0) {
				memberservice.setMemberMenu(resultCallMemberMenu, commonData);
			}
			
			break;
			
		case 1:
			int resultSignUp = runSignUp(memberDao, sc);
			
			if (resultSignUp > 0) {
				memberservice.setMenu(commonData);
			}
			
			break;
			
		case 2:
			int resultSignIn = runSignIn(commonData, memberDao, sc);
			
			if (resultSignIn > 0) {
				memberservice.setMenu(commonData);
			}
			
			break;
			
		case 3:
			int resultCallMemberEditMenu = runMemberEditMenu(memberDao, sc);
			
			if (resultCallMemberEditMenu > 0) {
				memberservice.setMemberEditMenu(resultCallMemberEditMenu, commonData);
			}
			
			break;
			
		case 4:
			int resultCallEditPw = editPw(memberDao, commonData.getUserName(), sc);
			
			if (resultCallEditPw > 0) {
				memberservice.setMenu(commonData);
			}
			
			break;
			
		case 5:
			int resultCallEditMail = editMail(memberDao, commonData.getUserName(), sc);
			
			if (resultCallEditMail > 0) {
				memberservice.setMenu(commonData);
			}
			
			break;
			
		case 6:
			int resultCallEditPhone = editPhone(memberDao, commonData.getUserName(), sc);
			
			if (resultCallEditPhone > 0) {
				memberservice.setMenu(commonData);
			}
			
			break;
			
		case 9:
			commonData.setUserName(null);
			memberservice.setMenu(commonData);
			
			break;
			
		case 10:
			
			break;
			
		default:
			break;
		}
		
		return commonData;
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

	private int runSignUp(MemberDao memberDao, Scanner sc) {
		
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
	
	private int runSignIn(CommonData commonData, MemberDao memberDao, Scanner sc) {
		
		System.out.println(MessageConstants.INPUT_ID);
		String memId = sc.next();
		System.out.println(MessageConstants.INPUT_PW);
		String memPw = sc.next();
		
		MemberDto memberDto = new MemberDto(memId, memPw, null, null);
		
		int result = memberservice.checkMember(memberDto, memberDao);
		
		if (result == 1) {
			System.out.println(MessageConstants.SIGNIN_SUCCESS);
			commonData.setUserName(memberDto.getMemId());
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

}
