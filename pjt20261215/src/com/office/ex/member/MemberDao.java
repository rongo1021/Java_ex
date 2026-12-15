package com.office.ex.member;

import java.util.HashMap;
import java.util.Map;

public class MemberDao {

	Map<String, MemberDto> members = new HashMap<String, MemberDto>();

	public int insertNewMember(MemberDto memberDto) {
		members.put(memberDto.getMemId(), memberDto);
		return 1;
	}
	
	public int searchMemberById(String memId) {
		
		if (members.containsKey(memId)) {
			return 1;
		}
		
		return 0;
	}
	
	public int searchMemberByPw(MemberDto memberDto) {
		
		if (members.get(memberDto.getMemId()).getMemPw().equals(memberDto.getMemPw())) {
			return 1;
		}
		
		return 0;
	}

	public int editPw(MemberDto memberDto, MemberDao memberDao) {
		
		members.get(memberDto.getMemId()).setMemPw(memberDto.getMemPw());
		
		if (members.get(memberDto.getMemId()).getMemPw().equals(memberDto.getMemPw())) {
			return 1;
		}
		
		return 0;
	}

	public int editMail(MemberDto memberDto, MemberDao memberDao) {
		
		members.get(memberDto.getMemId()).setMemMail(memberDto.getMemMail());
		
		if (members.get(memberDto.getMemId()).getMemMail().equals(memberDto.getMemMail())) {
			return 1;
		}
		
		return 0;
		
	}

	public int editPhone(MemberDto memberDto, MemberDao memberDao) {
		
		members.get(memberDto.getMemId()).setMemPhone(memberDto.getMemPhone());
		
		if (members.get(memberDto.getMemId()).getMemPhone().equals(memberDto.getMemPhone())) {
			return 1;
		}
		
		return 0;
		
	}
	
}
