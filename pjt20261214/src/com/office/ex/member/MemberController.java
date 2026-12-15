package com.office.ex.member;

import java.util.Scanner;

public class MemberController {
	
	private Scanner scanner;
	
	public MemberController(Scanner scanner) {
		this.scanner = scanner;
	}
	
	public void execute( ) {
		
		boolean memberServiceFlag = true;
		
		while (memberServiceFlag) {
		
			System.out.println("1.signup    2.signout    3.signout    4.modify    99.memberserviceout");
			int memberServiceNum = scanner.nextInt();
			
			String memId;
			String memPw;
			String memMail;
			String memPhone;

			
			switch (memberServiceNum) {
			case 1:
				System.out.println("Input new member ID!!");
				memId = scanner.next();
				
				System.out.println("Input new member ID!!");
				memPw = scanner.next();
				
				System.out.println("Input new member ID!!");
				memMail = scanner.next();
				
				System.out.println("Input new member ID!!");
				memPhone = scanner.next();
				
				MemberDto memberDto = new MemberDto(memId, memPw, memMail, memPhone);
				
				memberService.signUp(memberDto);
				
				break;
				
			case 2:
				
				break;
				
			case 3:
				
				break;
				
			case 4:
				
				break;
				
			case 5:
				
				break;
				
			case 99:
				
				break;

			default:
				break;
			}
			
		}
		
		
	}

}
