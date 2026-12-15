package com.office.ex.menu;

public class MenuDto {

	private int isLoggedIn = 0;
	// 로그인 정보
	private int selectedServiceName = 0;    
	// 0. 메뉴 서비스    1. 메모 서비스    2. 회원 서비스    99. 종료
	private int selectedServiceMenu = 0;
	// 서비스별 상세 기능
	
	/* 회원 서비스
	 * 0. 회원 서비스 조회
	 * 1. 회원가입
	 * 2. 로그인
	 * 3. 정보 수정 서비스 조회
	 * 4. 비밀번호 수정
	 * 5. 이메일 수정
	 * 6. 전화번호 수정
	 * 9. 로그아웃
	 * 10. 회원탈퇴
	 * 
	 * 메모 서비스
	 * 0. 메모 서비스 조회
	 * 1. 메모 작성
	 * 2. 메모 조회
	 * 3. 메모 수정
	 * 4. 메모 삭제
	 */
	
	
	public int getIsLoggedIn() {
		return isLoggedIn;
	}
	public void setIsLoggedIn(int isLoggedIn) {
		this.isLoggedIn = isLoggedIn;
	}
	public int getSelectedServiceName() {
		return selectedServiceName;
	}
	public void setSelectedServiceName(int selectedServiceName) {
		this.selectedServiceName = selectedServiceName;
	}
	public int getSelectedServiceMenu() {
		return selectedServiceMenu;
	}
	public void setSelectedServiceMenu(int selectedServiceMenu) {
		this.selectedServiceMenu = selectedServiceMenu;
	}

}
