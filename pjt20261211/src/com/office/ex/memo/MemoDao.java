package com.office.ex.memo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class MemoDao {

	Map<String, List<MemoDto>> memos = new HashMap<String, List<MemoDto>>();

	public int createNewMember(String memId) {
		memos.put(memId, new ArrayList<MemoDto>());
		return 1;
	}

	public int setNewMemo(String memId, MemoDto newMemo) {
		memos.get(memId).add(newMemo);
		return 1;
	}

	public int searchMemberById(String memId) {

		Iterator<String> iter = memos.keySet().iterator();
		
		while (iter.hasNext()) {
			
			String key = iter.next();
			
			if (key.equals(memId)) {
				return 1;
			}
			
		}
		
		return 0;
	}
		
	
}
