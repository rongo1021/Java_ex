package com.office.ex.menu;

import java.util.Scanner;

import com.office.ex.MessageConstants;

public class MenuService {

	public MenuDto getSelectedMenu(int isLoggedIn, MenuDto selectedService, Scanner sc) {
		if (isLoggedIn == 1) {
			menuMember(selectedService, sc);
		} else {
			menuGeast(selectedService, sc);
		}
		
		return selectedService;
	}
	
	public void menuMember(MenuDto selectedService, Scanner sc) {
		System.out.println(MessageConstants.MENU_MAIN);
		int SelectedMenuNum = sc.nextInt();
		
		switch (SelectedMenuNum) {
		case 1:
			selectedService.setSelectedServiceName(1);
			selectedService.setSelectedServiceMenu(0);
			break;
			
		case 2:
			selectedService.setSelectedServiceName(2);
			selectedService.setSelectedServiceMenu(0);
			break;
			
		case 3:
			selectedService.setSelectedServiceName(1);
			selectedService.setSelectedServiceMenu(9);
			break;
			
		case 99:
			selectedService.setSelectedServiceName(99);
			break;

		default:
			break;
			
		}
		
	}
	
	public void menuGeast(MenuDto selectedService, Scanner sc) {
		System.out.println(MessageConstants.MENU_GUEST);
		int SelectedMenuNum = sc.nextInt();
		
		switch (SelectedMenuNum) {
		case 1:
			selectedService.setSelectedServiceName(1);
			selectedService.setSelectedServiceMenu(1);
			break;
			
		case 2:
			selectedService.setSelectedServiceName(1);
			selectedService.setSelectedServiceMenu(2);
			break;
			
		case 99:
			selectedService.setSelectedServiceName(99);
			break;

		default:
			break;
			
		}
		
	}

}
