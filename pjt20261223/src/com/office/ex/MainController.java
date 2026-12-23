package com.office.ex;

import java.util.Scanner;

import com.office.ex.member.MemberController;

public class MainController {

	public void excute() {
		
		boolean systemFlag = true;
		
		CommonData commonData = new CommonData();
		Scanner sc = new Scanner(System.in);
		
		while (systemFlag) {
			
			switch (commonData.getSelectedServiceNo()) {
			case 0:
				selectedMenu(commonData, sc);
				break;
				
			case 1:
				MemberController.excute(commonData, sc);
				break;
				
			case 2:
				
				break;
				
			case 99:
				
				systemFlag = false;
				break;

			default:
				break;
			}
			
		}
		
		sc.close();
		
	}


	private void selectedMenu(CommonData commonData, Scanner sc) {
		
		int result;
		
		MenuService meunService = new MenuService();
		
		if (commonData.getNowMemNo() == 0) {
			
			System.out.println(MessageConstants.MENU_GUEST);
			result = sc.nextInt();
			
			meunService.setServiceAndActionForMenuGuest(commonData, result);
			
		} else {
			
			System.out.println(MessageConstants.MENU_MAIN);
			result = sc.nextInt();
			
			meunService.setServiceAndActionForMenuMain(commonData, commonData.getNowMemNo(), result);
		}
		
	}
	
}
