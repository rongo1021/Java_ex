package com.office.ex.member;

import java.util.Scanner;

public class MemberController {

	public void execute() {
		
		Scanner scanner = new Scanner(System.in);
		
		/* 1. 데이터 생성
		 * System.out.println("Input new member ID!!"); String memId = scanner.next();
		 * 
		 * System.out.println("Input new member PW!!"); String memPw = scanner.next();
		 * 
		 * System.out.println("Input new member MAIL!!"); String memMail =
		 * scanner.next();
		 * 
		 * MemberDto memberDto = new MemberDto(memId, memPw, memMail); MemberService
		 * memberService = new MemberService(); int result =
		 * memberService.sinup(memberDto);
		 * 
		 * if (result > 0) { System.out.println("NEW MEMBER INSERT SUCCESS!!");
		 * 
		 * } else { System.out.println("NEW MEMBER INSERT FAIL!!");
		 * 
		 * }
		 */
		
		
		/*
		 * 2. 데이터 조회
		 * 
		 * 
		 * 
		 */
		
		System.out.println();
		String memId = scanner.next();
		
		System.out.println();
		String memPw = scanner.next();
		
		MemberDto memberDto = new MemberDto(memId, memPw, null);
		
		MemberService memberService = new MemberService();
		memberService.signIn(memberDto);
		
		
		
		scanner.close();
		
	}

}
