package com.office.ex.menu;

import java.util.Scanner;

import com.office.ex.CommonData;
import com.office.ex.MessageConstants;

public class MenuController {
	
	MenuService menuService = new MenuService();
	
	public CommonData excute(CommonData commonData ,Scanner sc) {
		
		if (commonData.getUserName() != null) {
			commonData = menuMember(commonData, sc);
		} else {
			commonData = menuGeast(commonData, sc);
		}
		
		return commonData;
	}
	
	public CommonData menuMember(CommonData commonData, Scanner sc) {
		System.out.println(MessageConstants.MENU_MAIN);
		int SelectedMenuNum = sc.nextInt();
		
		commonData = menuService.setMenuForMember(commonData, SelectedMenuNum);
		
		return commonData;
		
	}
	
	public CommonData menuGeast(CommonData commonData, Scanner sc) {
		System.out.println(MessageConstants.MENU_GUEST);
		int SelectedMenuNum = sc.nextInt();
		
		commonData = menuService.setMenuForGuest(commonData, SelectedMenuNum);
		
		return commonData;
		
	}

}
