package com.office.ex.member;

import java.util.Scanner;

import com.office.ex.CommonData;
import com.office.ex.MenuService;
import com.office.ex.MessageConstants;

public class MemberController {

	public static void excute(CommonData commonData, Scanner sc) {
		
		int result;
		
		String memId;
		String memPw;
		String memMail;
		String memPhone;
		
		MemberService memberService = new MemberService();
		
		switch (commonData.getSelectedActionNo()) {
		case 1:
			
			memId = inputId(sc);
			memPw = inputPw(sc);
			memMail = inputMail(sc);
			memPhone = inputPhone(sc);
			
			MemberDto memberDto = new MemberDto(memId, memPw, memMail, memPhone);
			result = memberService.signUp(memberDto);
			
			if (result > 0) {
				System.out.println("NEW MEMBER INSERT SUCCESS!!");
				
			} else {
				System.out.println("NEW MEMBER INSERT FAIL!!");
				
			}
			
			MenuService.setServiceAndActionForSignUp(commonData);
			
			break;
			
		case 2:
			
			memId = inputId(sc);
			memPw = inputPw(sc);
			
			MemberDto memberDto2 = new MemberDto(memId, memPw, null, null);
			MemberDto selectedMemberDto = memberService.SignIn(memberDto2);
			
			if (selectedMemberDto != null) {
				System.out.println("SIGN IN SUCCESS BY " + memId);
			} else {
				System.out.println("Sorry! SIGN IN FAIL");
				
			}
			
			MenuService.setServiceAndActionForSignIn(commonData, selectedMemberDto.getMemNo());
			
			break;
			
		case 3:
			
			System.out.println(MessageConstants.MENU_MEMBER);
			result = sc.nextInt();
			
			MenuService.setServiceAndActionForMenuMember(commonData, result);
			
			break;
			
		case 30:
			
			break;
			
		case 31:
			
			System.out.println(MessageConstants.MENU_MEMBER_EDIT);
			result = sc.nextInt();
			
			MenuService.setServiceAndActionForMenuMemberEdit(commonData, result);
			
			break;
			
		case 311:
			
			memId = inputId(sc);
			memPw = inputPw(sc);
			
			MemberDto memberDto311 = new MemberDto(memId, memPw, null, null);
			MemberDto selectedMemberDto311 = memberService.SignIn(memberDto311);
			
			System.out.println(MessageConstants.INPUT_NEW_PW);
			selectedMemberDto311.setMemPw(sc.next());
			result = memberService.modify(selectedMemberDto311);
			
			MenuService.setServiceAndActionForEditMenu(commonData);
			
			break;
			
		case 312:
			
			memId = inputId(sc);
			memPw = inputPw(sc);
			
			MemberDto memberDto312 = new MemberDto(memId, memPw, null, null);
			MemberDto selectedMemberDto312 = memberService.SignIn(memberDto312);
			
			System.out.println(MessageConstants.INPUT_NEW_MAIL);
			selectedMemberDto312.setMemMail(sc.next());
			result = memberService.modify(selectedMemberDto312);
			
			MenuService.setServiceAndActionForEditMenu(commonData);
			
			break;
			
		case 313:
					
			memId = inputId(sc);
			memPw = inputPw(sc);
			
			MemberDto memberDto313 = new MemberDto(memId, memPw, null, null);
			MemberDto selectedMemberDto313 = memberService.SignIn(memberDto313);
			
			System.out.println(MessageConstants.INPUT_NEW_PHONE);
			selectedMemberDto313.setMemPhone(sc.next());
			result = memberService.modify(selectedMemberDto313);
			
			MenuService.setServiceAndActionForEditMenu(commonData);
			
			break;
			
		case 90:
			
			memId = inputId(sc);
			memPw = inputPw(sc);
			
			MemberDto memberDto9 = new MemberDto(memId, memPw, null, null);
			MemberDto selectedMemberDto9 = memberService.SignIn(memberDto9);
			
			result = memberService.remove(selectedMemberDto9.getMemId());
			
			MenuService.setServiceAndActionFordelMem(commonData, result);
			
			if (result > 0) {
				System.out.println("REMOVE MEMBER SUCCESS!!");
				
			} else {
				System.out.println("SORRY!! REMOVE MEMBER FAIL!!");
				
			}
			
			break;

		default:
			break;
		}
		
	}

	private static String inputId(Scanner sc) {
		System.out.println(MessageConstants.INPUT_ID);
		String result = sc.next();
		return result;
	}
	
	private static String inputPw(Scanner sc) {
		System.out.println(MessageConstants.INPUT_PW);
		String result = sc.next();
		return result;
	}
	
	private static String inputMail(Scanner sc) {
		System.out.println(MessageConstants.INPUT_MAIL);
		String result = sc.next();
		return result;
	}
	
	private static String inputPhone(Scanner sc) {
		System.out.println(MessageConstants.INPUT_PHONE);
		String result = sc.next();
		return result;
	}
	
	

}
