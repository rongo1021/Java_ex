package com.office.ex.memo;

import java.util.List;

public class MemoService {

	public int createNewMember(String memId, MemoDao memoDao) {
		int result = searchMemberById(memId, memoDao);

		if (result == 1) {
			return 0;
		}

		result = memoDao.createNewMember(memId);
		return result;
	}

	public int createNewMemo(MemoDto newMemo, MemoDao memoDao) {
		String memId = newMemo.getMemberName();
		int result = searchMemberById(memId, memoDao);

		if (result == 0) {
			return 0;
		}

		result = memoDao.setNewMemo(memId, newMemo);
		return result;
	}

	public int searchMemberById(String memId, MemoDao memoDao) {
		int result = memoDao.searchMemberById(memId);
		return result;
	}

	public List<String> getMemolist(String memId, MemoDao memoDao) {
		int result = searchMemberById(memId, memoDao);

		if (result == 0) {
			return null;
		}

		return memoDao.getMemolist(memId);
	}

	public MemoDto getMemo(String memId, int memoNum, MemoDao memoDao) {
		int result = searchMemberById(memId, memoDao);

		if (result == 0) {
			return null;
		}

		return memoDao.getMemo(memId, memoNum - 1);
	}

	public int editMemo(String memId, int memoNum, String memoName, String memoBody, MemoDao memoDao) {
		int result = searchMemberById(memId, memoDao);

		if (result == 0) {
			return 0;
		}

		return memoDao.editMemo(memId, memoNum - 1, memoName, memoBody);
	}

	public int delMemo(String memId, int memoNum, MemoDao memoDao) {
		int result = searchMemberById(memId, memoDao);

		if (result == 0) {
			return 0;
		}

		return memoDao.delMemo(memId, memoNum - 1);
	}

	public int delMember(String memId, MemoDao memoDao) {
		int result = searchMemberById(memId, memoDao);

		if (result == 0) {
			return 0;
		}

		return memoDao.delMember(memId);
	}

}
