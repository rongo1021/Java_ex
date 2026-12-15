package com.office.ex.menu;

import java.util.Scanner;

import com.office.ex.MessageConstants;

public class MenuController {
	
	MenuService menuService = new MenuService();
	
	public MenuDto excute(MenuDto selectedService ,Scanner sc) {
		
		if (selectedService.getIsLoggedIn() == 1) {
			selectedService = menuMember(selectedService, sc);
		} else {
			selectedService = menuGeast(selectedService, sc);
		}
		
		return selectedService;
	}
	
	public MenuDto menuMember(MenuDto selectedService, Scanner sc) {
		System.out.println(MessageConstants.MENU_MAIN);
		int SelectedMenuNum = sc.nextInt();
		
		selectedService = menuService.setMenuForMember(selectedService, SelectedMenuNum);
		
		return selectedService;
		
	}
	
	public MenuDto menuGeast(MenuDto selectedService, Scanner sc) {
		System.out.println(MessageConstants.MENU_GUEST);
		int SelectedMenuNum = sc.nextInt();
		
		selectedService = menuService.setMenuForGuest(selectedService, SelectedMenuNum);
		
		return selectedService;
		
	}

}
