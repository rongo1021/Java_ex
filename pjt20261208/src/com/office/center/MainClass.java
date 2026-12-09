package com.office.center;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		boolean systemFlag = true;
		
		CenterDB centerDB = new CenterDB();
		
		while (systemFlag) {
			
			System.out.println("1.회원 등록    2.회원 조회    99.시스템 종료");
			int selMenuNum = sc.nextInt();
			
			String memId;
			String memPw;
			String memMail;
			String memPhone;
			
			switch (selMenuNum) {
			case 1:
				System.out.println("ID를 입력해주세요.");
				memId = sc.next();
				System.out.println("PW를 입력해주세요.");
				memPw = sc.next();
				System.out.println("MAIL을 입력해주세요.");
				memMail = sc.next();
				System.out.println("PHONE을 입력해주세요.");
				memPhone = sc.next();
				
				Member newMember = new Member(memId, memPw, memMail, memPhone);
				
				centerDB.addNewMenber(newMember);
				
				// 배열: 크기가 한번 정해지면 절대 수정 불가
				// 단점을 보환하기 위한 클래스: ArrayList
				
				break;

			case 2:
				System.out.println("조회할 ID를 입력해주세요");
				memId = sc.next();
				
				System.out.println("조회할 PW를 입력해주세요");
				memPw = sc.next();
				
				Member currentMember = new Member(memId, memPw, null, null); 
				
				centerDB.searchMember(currentMember);
				
				break;
			
			
			case 99:
				System.out.println("수구븜");
				systemFlag = false;
				break;
				
			}
			
		}
		
		sc.close();
		
	}
	
}
