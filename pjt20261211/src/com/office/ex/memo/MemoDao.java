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

	public List<String> getMemolist(String memId) {
		List<String> result = new ArrayList<String>();
		List<MemoDto> memberMemos = memos.get(memId);

		for (MemoDto memo : memberMemos) {
			result.add(memo.getMemoName());
		}

		return result;
	}

	public MemoDto getMemo(String memId, int index) {
		return memos.get(memId).get(index);
	}

	public int editMemo(String memId, int index, String memoName, String memoBody) {
		MemoDto target = memos.get(memId).get(index);
		target.setMemoName(memoName);
		target.setMemoBody(memoBody);
		return 1;
	}

	public int delMemo(String memId, int index) {
		memos.get(memId).remove(index);
		return 1;
	}

	public int delMember(String memId) {
		memos.remove(memId);
		return 1;
	}

}
