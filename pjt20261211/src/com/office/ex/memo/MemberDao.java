package com.office.ex.memo;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class MemberDao {
	
	Map<String, MemberDto> members = new HashMap<String, MemberDto>();
	
	public int insertNewMember(String memId, MemberDto memberDto) {
		members.put(memId, memberDto);
		return 1;
	}

	public int searchMemberById(String memId) {
		
		Iterator<String> iter = members.keySet().iterator();
		
		while (iter.hasNext()) {
			
			String key = iter.next();
			
			if (key.equals(memId)) {
				return 1;
			}
			
		}
		
		return 0;
	}

	public int searchMemberByPw(String memId, String memPw) {
		
		if (members.get(memId).getMemPw().equals(memPw)) {
			return 1;
		}
		
		return 0;
	}

	public int delMem(String memId) {
		members.remove(memId);
		return 1;
	}

	public int setMemPw(String memId, String memPw) {
		members.get(memId).setMemPw(memPw);
		return 1;
	}

	public int setMemMail(String memId, String memMail) {
		members.get(memId).setMemMail(memMail);
		return 1;
	}

	public int setMemPhone(String memId, String memPhone) {
		members.get(memId).setMemPhone(memPhone);
		return 1;
	}

}
