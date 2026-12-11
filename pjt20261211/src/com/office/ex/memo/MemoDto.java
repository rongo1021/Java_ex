package com.office.ex.memo;

public class MemoDto {

	private String memoName;
	private String memberName;
	private String memoBody;
	
	public MemoDto(String memId) {
		this.memberName = memId;
	}

	public MemoDto(String memId, String memoName, String memoBody) {
		this.memoName = memoName;
		this.memberName = memId;
		this.memoBody = memoBody;
	}

	public String getMemoName() {
		return memoName;
	}
	
	public void setMemoName(String memoName) {
		this.memoName = memoName;
	}

	public String getMemberName() {
		return memberName;
	}
	
	public void setMemberName(String memberName) {
		this.memberName = memberName;
	}
	
	public String getMemoBody() {
		return memoBody;
	}
	
	public void setMemoBody(String memoBody) {
		this.memoBody = memoBody;
	}
	
}
