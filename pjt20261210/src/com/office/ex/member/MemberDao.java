
//DB통신업무를 담당하는 클래스

package com.office.ex.member;

import java.util.ArrayList;
import java.util.List;

public class MemberDao {

	List<MemberDto> members = new ArrayList<MemberDto>();

	public int insertNewMember(MemberDto mdto) {

		for (int i = 0; i < members.size(); i++) {
			if (members.get(i).getMemId().equals(mdto.getMemId())) {
				return 0;
			}
		}

		members.add(mdto);
		return 1;
	}

	public int searchMemberByMemIDAndMemPW(MemberDto mdto2) {

		for (int i = 0; i < members.size(); i++) {

			if (members.get(i).getMemId().equals(mdto2.getMemId())
					&& members.get(i).getMemPw().equals(mdto2.getMemPw())) {
				return 1;

			}

		}

		return 0;
	}

	public int searchMemberByMemID(MemberDto mdto4) {

		for (int i = 0; i < members.size(); i++) {

			if (members.get(i).getMemId().equals(mdto4.getMemId())) {
				return 1;
			}

		}

		return 0;
	}

	public int searchMemberByMemPW(MemberDto mdto4, String memPw) {

		for (int i = 0; i < members.size(); i++) {

			if (members.get(i).getMemId().equals(mdto4.getMemId())
					&& (members.get(i).getMemPw().equals(memPw))) {
				return 1;
			}

		}
		
		return 0;
	}

	public int searchMemberByMemMail(MemberDto mdto4, String memMail) {

		for (int i = 0; i < members.size(); i++) {

			if (members.get(i).getMemId().equals(mdto4.getMemId())
					&& (members.get(i).getMemMail().equals(memMail))) {
				return 1;
			}

		}
		
		return 0;
	}

	public int searchMemberByMemPhone(MemberDto mdto4, String memPhone) {

		for (int i = 0; i < members.size(); i++) {

			if (members.get(i).getMemId().equals(mdto4.getMemId())
					&& (members.get(i).getMemPhone().equals(memPhone))) {
				return 1;
			}

		}
		
		return 0;
	}

	public int deleteMember(MemberDto mdto4) {
		for (int i = 0; i < members.size(); i++) {
			if (members.get(i).getMemId().equals(mdto4.getMemId())) {
				members.remove(i);
				
				return 1;
			}
		}


		return 0;
	}

	public int memExists(MemberDto mdto3) {
		for (int i = 0; i < members.size(); i++) {
			if (members.get(i).getMemId().equals(mdto3.getMemId())
					&& (members.get(i).getMemPw().equals(mdto3.getMemPw()))) {
				return 1;
			}
		}

		return 0;
	}

	public int memEditId(MemberDto mdto3, String memId) {
		int memIdIdx = -1;
		for (int i = 0; i < members.size(); i++) {
			if (members.get(i).getMemId().equals(memId))
					 {
				return 0;
			}
			if (members.get(i).getMemId().equals(mdto3.getMemId())) {
				memIdIdx = i;
			}
			
		}
		if (memIdIdx != -1) {
			members.get(memIdIdx).setMemId(memId);
			return 1;
		}
		return 0;
	}


}
