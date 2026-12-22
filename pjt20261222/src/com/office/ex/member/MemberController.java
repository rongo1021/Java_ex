package com.office.ex.member;

import java.util.Scanner;

public class MemberController {

	int nowMemNo;
	boolean isLogIn = false;
	boolean systemflag = true;
	
	public void execute() {
		
		Scanner sc = new Scanner(System.in);
		
		while (systemflag) {
			
			if (isLogIn) {
				menu_member(sc);
			} else {
				menu_guest(sc);
			}
			
		}
		
		sc.close();
		
	}

	private void menu_member(Scanner sc) {
		
		System.out.println("1.정보수정    2.로그아웃    3.회원탈퇴    99.종료");
		int selectedMenuNum = sc.nextInt();
		
		switch (selectedMenuNum) {
		
		case 1:
			
			menuEditMember(sc);
			break;
			
		case 2:
			
			System.out.println("로그아웃");
			isLogIn = false;
			nowMemNo = 0;
			break;
			
		case 3:
			
			System.out.println("ID를 입력해주세요");
			String memId = sc.next();
			System.out.println("PW를 입력해주세요");
			String memPw = sc.next();
			
			MemberDto memberDto3 = new MemberDto(memId, memPw, null, null);
			MemberService memberService3 = new MemberService();
			
			int resultDelMem = memberService3.remove(memberDto3);
			
			if (resultDelMem > 0) {
				System.out.println("탈퇴 성공");
				isLogIn = false;
				nowMemNo = 0;
			} else {
				System.out.println("탈퇴 실패");
			}
			
			break;
		
		case 99:
			System.out.println("종료");
			systemflag = false;
			break;

		default:
			break;
			
		}
	}
	
	private void menuEditMember(Scanner sc) {
		
		int result;
		String memId;
		String memPw;
		
		System.out.println("ID를 입력해주세요");
		memId = sc.next();
		System.out.println("PW를 입력해주세요");
		memPw = sc.next();
		
		MemberDto memberDto = new MemberDto(memId, memPw, null, null);
		MemberService memberService = new MemberService();
		
		MemberDto selectedMemberDto = memberService.selectedMemberforIdAndPw(memberDto);
		
		System.out.println("1.PW변경    2.이메일변경    3.전화번호변경    4.돌아가기    99.종료");
		int selectedMenuNum = sc.nextInt();
		
		switch (selectedMenuNum) {
		case 1:
			
			System.out.println("새로운 PW를 입력해주세요");
			selectedMemberDto.setMemPw(sc.next());
			result = memberService.modify(selectedMemberDto);
			
			if (result > 0) {
				System.out.println("수정 성공");
			} else {
				System.out.println("수정 실패");
			}
			
			break;
		case 2:
			
			System.out.println("새로운 이메일를 입력해주세요");
			selectedMemberDto.setMemMail(sc.next());
			result = memberService.modify(selectedMemberDto);

			if (result > 0) {
				System.out.println("수정 성공");
			} else {
				System.out.println("수정 실패");
			}
			
			break;
		case 3:
			
			System.out.println("새로운 전화번호를 입력해주세요");
			selectedMemberDto.setMemPhone(sc.next());
			result = memberService.modify(selectedMemberDto);

			if (result > 0) {
				System.out.println("수정 성공");
			} else {
				System.out.println("수정 실패");
			}
			
			break;
		case 4:
			
			break;
		
		case 99:
			System.out.println("종료");
			systemflag = false;
			break;

		default:
			break;
		}
	}

	private void menu_guest(Scanner sc) {
		
		System.out.println("1.회원가입    2.로그인    99.종료");
		int selectedMenuNum = sc.nextInt();
		
		String memId;
		String memPw;
		String memMail;
		String memPhone;
		
		switch (selectedMenuNum) {
		
		case 1:
			
			System.out.println("ID를 입력해주세요");
			memId = sc.next();
			System.out.println("PW를 입력해주세요");
			memPw = sc.next();
			System.out.println("이메일을 입력해주세요");
			memMail = sc.next();
			System.out.println("전화번호를 입력해주세요");
			memPhone = sc.next();
			
			MemberDto memberDto1 = new MemberDto(memId, memPw, memMail, memPhone);
			MemberService memberService1 = new MemberService();
			
			int resultSignUp = memberService1.signUp(memberDto1);
			
			if (resultSignUp > 0) {
				System.out.println("회원가입 성공");
			} else {
				System.out.println("회원가입 실패");
			}
			
			break;
			
		case 2:
			
			System.out.println("ID를 입력해주세요");
			memId = sc.next();
			System.out.println("PW를 입력해주세요");
			memPw = sc.next();
			
			MemberDto memberDto2 = new MemberDto(memId, memPw, null, null);
			MemberService memberService2 = new MemberService();
			
			MemberDto selectedMemberDto = memberService2.signIn(memberDto2);
			
			if (selectedMemberDto != null) {
				System.out.println("로그인 성공");
				isLogIn = true;
				nowMemNo = selectedMemberDto.getMemNo();
			} else {
				System.out.println("로그인 실패");
			}
			
			break;
		
		case 99:
			System.out.println("종료");
			systemflag = false;
			break;

		default:
			break;
			
		}
	}


}
