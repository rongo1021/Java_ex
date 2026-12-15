package com.office.ex.menu;

public class MenuService {
	
	public MenuDto setMenuForMember(MenuDto selectedService, int SelectedMenuNum) {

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
			selectedService.setSelectedServiceName(2);
			selectedService.setSelectedServiceMenu(9);
			break;
			
		case 99:
			selectedService.setSelectedServiceName(99);
			break;

		default:
			break;
			
		}
		
		return selectedService;
		
	}
	
	public MenuDto setMenuForGuest(MenuDto selectedService, int SelectedMenuNum) {

		switch (SelectedMenuNum) {
		case 1:
			selectedService.setSelectedServiceName(2);
			selectedService.setSelectedServiceMenu(1);
			break;
			
		case 2:
			selectedService.setSelectedServiceName(2);
			selectedService.setSelectedServiceMenu(2);
			break;
			
		case 99:
			selectedService.setSelectedServiceName(99);
			break;

		default:
			break;
			
		}
		
		return selectedService;
		
	}

}
