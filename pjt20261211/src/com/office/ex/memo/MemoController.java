package com.office.ex.memo;

import java.util.List;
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
		List<String> memolist;
		
		boolean systemFlag = true;
		
		while (systemFlag) {
			if (nowMemberId == null) {

				System.out.println(MemoMessage.MENU_GUEST);
				int selectedMenuNumber = sc.nextInt();

				switch (selectedMenuNumber) {
				case 1:
					System.out.println(MemoMessage.INPUT_ID);
					memId = sc.next();
					System.out.println(MemoMessage.INPUT_PW);
					memPw = sc.next();
					System.out.println(MemoMessage.INPUT_MAIL);
					memMail = sc.next();
					System.out.println(MemoMessage.INPUT_PHONE);
					memPhone = sc.next();

					MemberDto memberDto = new MemberDto(memPw, memMail, memPhone);

					int resultForSingUP = memberService.signUp(memId, memberDto, memberDao);

					if (resultForSingUP > 0) {
						resultForSingUP = memoService.createNewMember(memId, memoDao);
					}

					if (resultForSingUP > 0) {
						System.out.println(MemoMessage.SIGNUP_SUCCESS);
					} else {
						System.out.println(MemoMessage.SIGNUP_FAIL);
					}

					break;

				case 2:
					System.out.println(MemoMessage.INPUT_ID);
					memId = sc.next();
					System.out.println(MemoMessage.INPUT_PW);
					memPw = sc.next();

					int resultForSingIn = memberService.signIn(memId, memPw, memberDao);

					if (resultForSingIn > 0) {
						nowMemberId = memId;
						System.out.println(MemoMessage.SIGNIN_SUCCESS);
					} else {
						System.out.println(MemoMessage.SIGNIN_FAIL);
					}

					break;

				case 99:
					systemFlag = false;
					break;

				default:
					break;
				}

			} else {

				System.out.println(MemoMessage.MENU_MAIN);
				int selectedMenuNumber = sc.nextInt();

				switch (selectedMenuNumber) {
				case 1:
					System.out.println(MemoMessage.MENU_MEMO);
					selectedMenuNumber = sc.nextInt();

					switch (selectedMenuNumber) {
					case 1:
						System.out.println(MemoMessage.INPUT_MEMO_TITLE);
						memoName = sc.next();

						System.out.println(MemoMessage.INPUT_MEMO_BODY);
						memoBody = sc.next();

						MemoDto newMemo = new MemoDto(nowMemberId, memoName, memoBody);
						int resultNewMemo = memoService.createNewMemo(newMemo, memoDao);

						if (resultNewMemo > 0) {
							System.out.println(MemoMessage.SAVE_SUCCESS);
						} else {
							System.out.println(MemoMessage.SAVE_FAIL);
						}

						break;

					case 2:
						memolist = memoService.getMemolist(nowMemberId, memoDao);

						if (memolist != null) {
							if (memolist.isEmpty()) {
								System.out.println(MemoMessage.EMPTY_MEMO);
								break;
							}

							for (int i = 0; i < memolist.size(); i++) {
								System.out.println((i + 1) + ". " + memolist.get(i));
							}

							System.out.println(MemoMessage.INPUT_VIEW_MEMO_NUM);
							int targetNum = sc.nextInt();
							if (targetNum == 99) {
								break;
							}

							MemoDto selectedMemo = memoService.getMemo(nowMemberId, targetNum, memoDao);
							System.out.println(MemoMessage.LABEL_MEMO_TITLE + selectedMemo.getMemoName());
							System.out.println(MemoMessage.LABEL_MEMO_BODY + selectedMemo.getMemoBody());
						} else {
							System.out.println(MemoMessage.SEARCH_FAIL);
						}

						break;

					case 3:
						memolist = memoService.getMemolist(nowMemberId, memoDao);

						if (memolist != null) {
							if (memolist.isEmpty()) {
								System.out.println(MemoMessage.EMPTY_MEMO);
								break;
							}

							for (int i = 0; i < memolist.size(); i++) {
								System.out.println((i + 1) + ". " + memolist.get(i));
							}

							System.out.println(MemoMessage.INPUT_EDIT_MEMO_NUM);
							int editNum = sc.nextInt();
							System.out.println(MemoMessage.INPUT_NEW_MEMO_TITLE);
							memoName = sc.next();
							System.out.println(MemoMessage.INPUT_NEW_MEMO_BODY);
							memoBody = sc.next();

							int editResult = memoService.editMemo(nowMemberId, editNum, memoName, memoBody, memoDao);
							if (editResult > 0) {
								System.out.println(MemoMessage.EDIT_SUCCESS);
							} else {
								System.out.println(MemoMessage.EDIT_FAIL);
							}
						} else {
							System.out.println(MemoMessage.SEARCH_FAIL);
						}

						break;

					case 4:
						memolist = memoService.getMemolist(nowMemberId, memoDao);

						if (memolist != null) {
							if (memolist.isEmpty()) {
								System.out.println(MemoMessage.EMPTY_MEMO);
								break;
							}

							for (int i = 0; i < memolist.size(); i++) {
								System.out.println((i + 1) + ". " + memolist.get(i));
							}

							System.out.println(MemoMessage.INPUT_DEL_MEMO_NUM);
							int delNum = sc.nextInt();

							int delResult = memoService.delMemo(nowMemberId, delNum, memoDao);
							if (delResult > 0) {
								System.out.println(MemoMessage.DEL_SUCCESS);
							} else {
								System.out.println(MemoMessage.DEL_FAIL);
							}
						} else {
							System.out.println(MemoMessage.SEARCH_FAIL);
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
					System.out.println(MemoMessage.MENU_MEMBER);
					selectedMenuNumber = sc.nextInt();

					switch (selectedMenuNumber) {
					case 1:
						System.out.println(MemoMessage.INPUT_PW);
						memPw = sc.next();

						int resultForEditMemInfo = memberService.checkMember(nowMemberId, memPw, memberDao);

						if (resultForEditMemInfo == 0) {
							System.out.println(MemoMessage.PW_ERROR);
							break;
						}

						System.out.println(MemoMessage.MENU_MEMBER_EDIT);
						selectedMenuNumber = sc.nextInt();

						switch (selectedMenuNumber) {
						case 1:
							System.out.println(MemoMessage.INPUT_NEW_PW);
							memPw = sc.next();

							resultForEditMemInfo = memberService.setMemPw(nowMemberId, memPw, memberDao);

							if (resultForEditMemInfo > 0) {
								System.out.println(MemoMessage.CHANGE_SUCCESS);
							} else {
								System.out.println(MemoMessage.CHANGE_FAIL);
							}

							break;

						case 2:
							System.out.println(MemoMessage.INPUT_NEW_MAIL);
							memMail = sc.next();

							resultForEditMemInfo = memberService.setMemMail(nowMemberId, memMail, memberDao);

							if (resultForEditMemInfo > 0) {
								System.out.println(MemoMessage.CHANGE_SUCCESS);
							} else {
								System.out.println(MemoMessage.CHANGE_FAIL);
							}

							break;

						case 3:
							System.out.println(MemoMessage.INPUT_NEW_PHONE);
							memPhone = sc.next();

							resultForEditMemInfo = memberService.setMemPhone(nowMemberId, memPhone, memberDao);

							if (resultForEditMemInfo > 0) {
								System.out.println(MemoMessage.CHANGE_SUCCESS);
							} else {
								System.out.println(MemoMessage.CHANGE_FAIL);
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
						System.out.println(MemoMessage.INPUT_PW);
						memPw = sc.next();

						int resultForDelMem = memberService.delMem(nowMemberId, memPw, memberDao);

						if (resultForDelMem > 0) {
							resultForDelMem = memoService.delMember(nowMemberId, memoDao);
						}

						if (resultForDelMem > 0) {
							nowMemberId = null;
							System.out.println(MemoMessage.WITHDRAW_SUCCESS);
						} else {
							System.out.println(MemoMessage.WITHDRAW_FAIL);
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
					System.out.println(MemoMessage.SIGNOUT);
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
		
		System.out.println(MemoMessage.SYSTEM_EXIT);
		sc.close();
		
	}
	
}
