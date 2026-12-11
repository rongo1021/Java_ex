package com.office.ex.memo;

public class MemoService {

	public int createNewMember(String memId, MemoDao memoDao) {
		int result = memoDao.createNewMember(memId);
		return result;
	}

	public int createNewMemo(MemoDto newMemo, MemoDao memoDao) {
		String memId = newMemo.getMemberName();
		int result = memoDao.setNewMemo(memId, newMemo);
		return result;
	}

	public int searchMemberById(String memId, MemoDao memoDao) {
		int result = memoDao.searchMemberById(memId);
		return result;
	}

	public char[] getMemolist(String memId) {
		
		return null;
	}
}
