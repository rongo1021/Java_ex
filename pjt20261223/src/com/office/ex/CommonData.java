package com.office.ex;

public class CommonData {
	
	private int nowMemNo = 0;
	private int selectedServiceNo = 0; //호출해야 하는 서비스 저장
	private int selectedActionNo = 0; //실행해야 하는 동작 저장
	
	
	/* 0. 메인 메뉴(단일)
	 * 회원 넘버 미존재시 게스트 메뉴(비로그인, 초기 화면)
	 * 회원 넘버 존재시 회원 메뉴
	 * 
	 * 1. 멤버 서비스
	 * 1-1. 회원가입
	 * 1-2. 로그인
	 * 1-3. 회원메뉴
	 * 
	 * 1-30. 정보확인
	 * 
	 * 1-31. 회원 정보 변경 메뉴
	 * 1-311. 비밀번호 변경
	 * 1-312. 이메일 변경
	 * 1-313. 전화번호 변경
	 * 
	 * 1-90. 회원탈퇴
	 * 
	 * 99. 시스템 종료(단일)
	 */
	
	
	public int getNowMemNo() {
		return nowMemNo;
	}
	public void setNowMemNo(int nowMemNo) {
		this.nowMemNo = nowMemNo;
	}
	public int getSelectedServiceNo() {
		return selectedServiceNo;
	}
	public void setSelectedServiceNo(int selectedServiceNo) {
		this.selectedServiceNo = selectedServiceNo;
	}
	public int getSelectedActionNo() {
		return selectedActionNo;
	}
	public void setSelectedActionNo(int selectedActionNo) {
		this.selectedActionNo = selectedActionNo;
	}
	
}
