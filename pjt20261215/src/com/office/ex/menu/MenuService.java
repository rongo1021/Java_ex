package com.office.ex.menu;

import com.office.ex.CommonData;

public class MenuService {
	
	public CommonData setMenuForMember(CommonData commonData, int SelectedMenuNum) {

		switch (SelectedMenuNum) {
		case 1:
			commonData.setSelectedServiceName(1);
			commonData.setSelectedServiceMenu(0);
			break;
			
		case 2:
			commonData.setSelectedServiceName(2);
			commonData.setSelectedServiceMenu(0);
			break;
			
		case 3:
			commonData.setSelectedServiceName(2);
			commonData.setSelectedServiceMenu(9);
			break;
			
		case 99:
			commonData.setSelectedServiceName(99);
			break;

		default:
			break;
			
		}
		
		return commonData;
		
	}
	
	public CommonData setMenuForGuest(CommonData commonData, int SelectedMenuNum) {

		switch (SelectedMenuNum) {
		case 1:
			commonData.setSelectedServiceName(2);
			commonData.setSelectedServiceMenu(1);
			break;
			
		case 2:
			commonData.setSelectedServiceName(2);
			commonData.setSelectedServiceMenu(2);
			break;
			
		case 99:
			commonData.setSelectedServiceName(99);
			break;

		default:
			break;
			
		}
		
		return commonData;
		
	}

}
