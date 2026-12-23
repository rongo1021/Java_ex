package com.office.ex;

public class MenuService {

	public void setServiceAndActionForMenuGuest(CommonData commonData, int result) {
		
		int serviceNum;
		int actionNum;
		
		switch (result) {
		
		case 1:
			serviceNum = 1;
			actionNum = 1;
			setCommonData(commonData, 0, serviceNum, actionNum);
			break;
			
		case 2:
			serviceNum = 1;
			actionNum = 2;
			setCommonData(commonData, 0, serviceNum, actionNum);
			break;
			
		case 99:
			serviceNum = 99;
			setCommonData(commonData, 0, serviceNum, 0);
			break;

		default:
			break;
		}
		
	}
	
	public void setServiceAndActionForMenuMain(CommonData commonData, int nowMemNo, int result) {
		
		int serviceNum;
		int actionNum;
		
		switch (result) {
		
		case 1:
			
			System.out.println("서비스 예정");
			
			serviceNum = 0;
			actionNum = 0;
			setCommonData(commonData, nowMemNo, serviceNum, actionNum);
			break;
			
		case 2:
			serviceNum = 1;
			actionNum = 3;
			setCommonData(commonData, nowMemNo, serviceNum, actionNum);
			break;
			
		case 3:
			serviceNum = 0;
			actionNum = 0;
			setCommonData(commonData, 0, serviceNum, actionNum);
			break;
			
		case 99:
			serviceNum = 99;
			setCommonData(commonData, 0, serviceNum, 0);
			break;

		default:
			break;
		}
		
	}

	public static void setServiceAndActionForSignUp(CommonData commonData) {
		
		setCommonData(commonData, 0, 0, 0);
		
	}
	
	public static void setServiceAndActionForSignIn(CommonData commonData, int nowMemNo) {

		setCommonData(commonData, nowMemNo, 0, 0);
		
	}
	
	public static void setServiceAndActionForMenuMember(CommonData commonData, int result) {
		
		int nowMemNo = commonData.getNowMemNo();
		int serviceNum;
		int actionNum;
		
		switch (result) {
		
		case 1:
			
			serviceNum = 1;
			actionNum = 30;
			setCommonData(commonData, nowMemNo, serviceNum, actionNum);
			break;
			
		case 2:
			
			serviceNum = 1;
			actionNum = 31;
			setCommonData(commonData, nowMemNo, serviceNum, actionNum);
			break;
			
		case 3:
			
			serviceNum = 1;
			actionNum = 90;
			setCommonData(commonData, nowMemNo, serviceNum, actionNum);
			break;
			
		case 99:
			serviceNum = 99;
			setCommonData(commonData, 0, serviceNum, 0);
			break;

		default:
			break;
		}
		
	}
	
	public static void setServiceAndActionForMenuMemberEdit(CommonData commonData, int result) {
		
		int nowMemNo = commonData.getNowMemNo();
		int serviceNum;
		int actionNum;
		
		switch (result) {
		
		case 1:
			
			serviceNum = 1;
			actionNum = 311;
			setCommonData(commonData, nowMemNo, serviceNum, actionNum);
			break;
			
		case 2:
			
			serviceNum = 1;
			actionNum = 312;
			setCommonData(commonData, nowMemNo, serviceNum, actionNum);
			break;
			
		case 3:
			
			serviceNum = 1;
			actionNum = 313;
			setCommonData(commonData, nowMemNo, serviceNum, actionNum);
			break;
			
		case 99:
			serviceNum = 99;
			setCommonData(commonData, 0, serviceNum, 0);
			break;

		default:
			break;
		}
		
	}
	
	public static void setServiceAndActionFordelMem(CommonData commonData, int result) {

		setCommonData(commonData, 0, 0, 0);
		
	}

	public static void setServiceAndActionForEditMenu(CommonData commonData) {

		setCommonData(commonData, commonData.getNowMemNo(), 0, 0);
		
	}
	
	private static void setCommonData(CommonData commonData, int nowMemNo ,int serviceNum, int actionNum) {
		
		commonData.setNowMemNo(nowMemNo);
		commonData.setSelectedServiceNo(serviceNum);
		commonData.setSelectedActionNo(actionNum);
		
	}

}
