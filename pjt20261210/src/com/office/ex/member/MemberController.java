
//사용자 요청 분석하는 클래스

package com.office.ex.member;

import java.util.Scanner;

public class MemberController {

	public void execute() {

		Scanner sc = new Scanner(System.in);
		MemberService ms = new MemberService();
		MemberDao md = new MemberDao();

		boolean systemFlag = true;
		String memId;
		String memPw;
		String memMail;
		String memPhone;

		while (systemFlag) {

			System.out.println("1.회원가입    2.로그인    3.정보수정    4.회원탈퇴    99.종료");

			int selectedMenuNumber = sc.nextInt();

			switch (selectedMenuNumber) {
			case 1:
				System.out.println("ID 입력");
				memId = sc.next();
				System.out.println("PW 입력");
				memPw = sc.next();
				System.out.println("MAIL 입력");
				memMail = sc.next();
				System.out.println("PHONE 입력");
				memPhone = sc.next();
				
				MemberDto mdto = new MemberDto(memId, memPw, memMail, memPhone);
				
				int resultForSingUP = ms.singup(mdto, md); // 사용자의 요청을 분석한 후 업무를 멤버서비스에게 델리게이션

				if (resultForSingUP > 0) { // MMI: controller <--> service
					System.out.println("회원가입 성공");
				} else {
					System.out.println("회원가입 실패");
				}

				break;
			case 2:
				System.out.println("ID 입력");
				memId = sc.next();
				System.out.println("PW 입력");
				memPw = sc.next();
				
				MemberDto mdto2 = new MemberDto(memId, memPw, null, null);
				
				int resultForSingIn = ms.singIn(mdto2, md);
				
				if (resultForSingIn > 0) {
					System.out.println("로그인 성공");
				} else {
					System.out.println("로그인 실패");
				}
				
				break;
			case 3:
				System.out.println("ID 입력");
				memId = sc.next();
				System.out.println("PW 입력");
				memPw = sc.next();
				System.out.println("MAIL 입력");
				memMail = sc.next();
				System.out.println("PHONE 입력");
				memPhone = sc.next();
				
				MemberDto mdto3 = new MemberDto(memId, memPw, memMail, memPhone);
				
				int resultForMemExists = ms.MemExists(mdto3, md);
				
				if (resultForMemExists > 0) {
					System.out.println("1.아이디수정    2.비밀번호수정    3.이메일    4.전화번호수정    99.종료");
					int selectedMemEditInfo = sc.nextInt();
					switch (selectedMemEditInfo) {
					case 1:
						System.out.println("새로운 아이디 입력");
						memId = sc.next();
						int resultMemEditId = ms.editId(mdto3, memId, md);
						
						if (resultMemEditId > 0) {
							System.out.println("아이디 변경 성공");
						} else {
							System.out.println("아이디 변경 실패");
						}
						
						break;
					case 2:
						System.out.println("새로운 비밀번호 입력");
						memPw = sc.next();
						break;
					case 3:
						System.out.println("새로운 이메일 입력");
						memMail = sc.next();
						break;
					case 4:
						System.out.println("새로운 전화번호 입력");
						memPhone = sc.next();
						break;
					case 99:
						System.out.println("종료");
						break;

					default:
						break;
					}
				} else {

				}
				
				break;
			case 4:
				System.out.println("ID 입력");
				memId = sc.next();
				MemberDto mdto4 = new MemberDto(memId, null, null, null);
				
				int resultIdExists = ms.idExists(mdto4, md);
				
				if (resultIdExists ==  0) {
					System.out.println("존재하지 않는 아이디");
					break;
				}
				
				System.out.println("PW 입력");
				memPw = sc.next();
				
				int resultPwExists = ms.pwExists(mdto4, memPw, md);
				
				if (resultPwExists ==  0) {
					System.out.println("비밀번호 입력 오류");
					break;
				} 
				
				System.out.println("이메일 입력");
				memMail = sc.next();
				
				int resultMailExists = ms.mailExists(mdto4, memMail, md);
				
				if (resultMailExists ==  0) {
					System.out.println("이메일 입력 오류");
					break;
				} 
				
				System.out.println("전화번호 입력");
				memPhone = sc.next();
				
				int resultPhoneExists = ms.phoneExists(mdto4, memPhone, md);
				
				if (resultPhoneExists ==  0) {
					System.out.println("전화번호 입력 오류");
					break;
				} 
				
				int resultFordelMember = ms.delMember(mdto4, md);
				
				if (resultFordelMember > 0) {
					System.out.println("회원정보 삭제 완료");
				} else {
					System.out.println("회원정보 삭제 실패");
				}

				break;
			case 99:
				systemFlag = false;
				break;
			default:
				break;
			}

		}

		sc.close();

	}

}
