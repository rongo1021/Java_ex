
//비즈니스 업무를 처리하는 클래스

package com.office.ex.member;

public class MemberService {

	public int singup(MemberDto mdto, MemberDao md) {
		
		int result = md.insertNewMember(mdto);
			
		return result;
		
	}
		
	public int singIn(MemberDto mdto2, MemberDao md) {
		
		int result = md.searchMemberByMemIDAndMemPW(mdto2);
		
		return result;
	}
		
	public int idExists(MemberDto mdto4, MemberDao md) {
		
		int result = md.searchMemberByMemID(mdto4);
		
		return result;
	}

	public int pwExists(MemberDto mdto4, String memPw, MemberDao md) {
		int result = md.searchMemberByMemPW(mdto4,memPw);
		return result;
	}
	
	public int mailExists(MemberDto mdto4, String memMail, MemberDao md) {
		int result = md.searchMemberByMemMail(mdto4,memMail);
		return result;
	}
	
	public int phoneExists(MemberDto mdto4, String memPhone, MemberDao md) {
		int result = md.searchMemberByMemPhone(mdto4,memPhone);
		return result;
	}

	public int delMember(MemberDto mdto4, MemberDao md) {
		int result = md.deleteMember(mdto4);
		return result;
	}

	public int MemExists(MemberDto mdto3, MemberDao md) {
		int result = md.memExists(mdto3);
		return result;
	}

	public int editId(MemberDto mdto3, String memId, MemberDao md) {
		int result = md.memEditId(mdto3, memId);
		return result;
	}


}
