package com.office.ex.memo;

import java.util.Scanner;

public class MemoController {

	public void execute() {
		
		Scanner sc = new Scanner(System.in);
		
		MemberService memberService = new MemberService();
		MemberDao memberDao = new MemberDao();
		MemoService memoService = new MemoService();
		MemoDao memoDao = new MemoDao();
		
		String nowMemberId = null;
		
		String memId;
		String memPw;
		String memMail;
		String memPhone;
		
		String memoName;
		String memoBody;
		
		boolean systemFlag = true;
		
		while (systemFlag) {
		if (nowMemberId == null) {
			
			System.out.println("1.회원가입    2.로그인    99.종료");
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
				
				MemberDto memberDto = new MemberDto(memPw, memMail, memPhone);
				
				int resultForSingUP = memberService.signUp(memId, memberDto, memberDao);
				
				if (resultForSingUP > 0) {
					resultForSingUP = memoService.createNewMember(memId, memoDao);
				}
				
				if (resultForSingUP > 0) {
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
				
				int resultForSingIn = memberService.signIn(memId, memPw, memberDao);
				
				if (resultForSingIn > 0) {
					nowMemberId = memId;
					System.out.println("로그인 성공");
				} else {
					System.out.println("로그인 실패");
				}
				
				break;
				
			case 99:
				systemFlag = false;
				break;
				
			default:
				break;
			}
			
		} else {
			
			System.out.println("1.메모서비스    2.멤버서비스    3. 로그아웃    99.종료");
			int selectedMenuNumber = sc.nextInt();
			
			switch (selectedMenuNumber) {
			case 1:
				System.out.println("1.메모작성    2.메모조회    3.메모수정    4.메모삭제    99.종료");
				selectedMenuNumber = sc.nextInt();
				
				switch (selectedMenuNumber) {
				case 1:
					System.out.println("제목을 입력해주세요");
					memoName = sc.next();
					
					System.out.println("메모의 내용을 입력해주세요");
					memoBody = sc.next();
					
					MemoDto newMemo = new MemoDto(nowMemberId, memoName, memoBody);
					int resultNewMemo = memoService.createNewMemo(newMemo, memoDao);
					
					if (resultNewMemo > 0) {
						System.out.println("저장 성공");
					} else {
						System.out.println("저장 실패");
					}
					
					break;
				case 2:
					int resultGetMemoListNum = memoService.searchMemberById(nowMemberId, memoDao);
					
					if (resultGetMemoListNum > 0) {
						System.out.println(memoService.getMemolist(nowMemberId));
					} else {
						System.out.println("조회 실패");
					}
					
					break;
				case 3:
					
					break;
				case 4:
					
					break;
				case 99:
					systemFlag = false;
					break;

				default:
					break;
				}
				
				break;
				
			case 2:
				System.out.println("1.정보수정    2.회원탈퇴    99.종료");
				selectedMenuNumber = sc.nextInt();
				
				switch (selectedMenuNumber) {
				case 1:
					
					System.out.println("PW 입력");
					memPw = sc.next();
					
					int resultForEditMemInfo = memberService.searchMemberByPw(nowMemberId, memPw, memberDao);
					
					if (resultForEditMemInfo == 0) {
						System.out.println("비밀번호 오류");
						break;
					}
					
					System.out.println("1.비밀번호변경    2.메일변경    3.전화번호변경    99.종료");
					selectedMenuNumber = sc.nextInt();
					
					switch (selectedMenuNumber) {
					
					case 1:
						System.out.println("신규 비밀번호 입력");
						memPw = sc.next();
						
						resultForEditMemInfo = memberService.setMemPw(nowMemberId, memPw, memberDao);
						
						if (resultForEditMemInfo > 0) {
							System.out.println("변경 성공");
							break;
						} else {
							System.out.println("변경 실패");
						}
						
						break;
						
					case 2:
						System.out.println("신규 메일 입력");
						memMail = sc.next();
						
						resultForEditMemInfo = memberService.setMemMail(nowMemberId, memMail, memberDao);
						
						if (resultForEditMemInfo > 0) {
							System.out.println("변경 성공");
							break;
						} else {
							System.out.println("변경 실패");
						}
						
						break;
						
					case 3:
						System.out.println("신규 전화번호 입력");
						memPhone = sc.next();
						
						resultForEditMemInfo = memberService.setMemPhone(nowMemberId, memPhone, memberDao);
						
						if (resultForEditMemInfo > 0) {
							System.out.println("변경 성공");
							break;
						} else {
							System.out.println("변경 실패");
						}
						
						break;
						
					case 99:
						systemFlag = false;
						break;

					default:
						break;
					}
					
					break;
				case 2:
					
					System.out.println("PW 입력");
					memPw = sc.next();
					
					int resultForDelMem = memberService.searchMemberByPw(nowMemberId, memPw, memberDao);
					
					if (resultForDelMem == 0) {
						System.out.println("비밀번호 오류");
						break;
					}
					
					resultForDelMem = memberService.delMem(nowMemberId, memPw, memberDao);
					
					if (resultForDelMem > 0) {
						nowMemberId = null;
						System.out.println("탈퇴 성공");
					} else {
						System.out.println("탈퇴 실패");
					}
					
					break;
				case 99:
					
					systemFlag = false;
					break;

				default:
					break;
				}
				
				break;
				
			case 3:
				System.out.println("로그아웃");
				nowMemberId = null;
				break;
				
			case 99:
				systemFlag = false;
				break;
				
			default:
				break;
			}
		}			
		}
		
		System.out.println("시스템 종료");
		sc.close();
		
	}
	
}
