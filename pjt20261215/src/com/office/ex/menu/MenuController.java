package com.office.ex.menu;

import java.util.Scanner;

public class MenuController {
	
	public MenuDto nowMenu(int isLoggedIn, MenuDto selectedService ,Scanner sc) {
		
		MenuService menuService = new MenuService();
		
		selectedService = menuService.getSelectedMenu(isLoggedIn, selectedService, sc);
		
		return selectedService;
	}

}
