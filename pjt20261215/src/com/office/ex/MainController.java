package com.office.ex;

import java.util.Scanner;

import com.office.ex.member.MemberController;
import com.office.ex.member.MemberDao;
import com.office.ex.menu.MenuController;
import com.office.ex.menu.MenuDto;

public class MainController {

	public void excute() {
		
		MenuController menuController = new MenuController();
		MemberController memberController = new MemberController();
		Scanner sc = new Scanner(System.in);
		
		boolean systemFlag = true;
		MenuDto selectedService = new MenuDto();
		MemberDao memberDao = new MemberDao();
		
		while (systemFlag) {
			
			switch (selectedService.getSelectedServiceName()) {
			
			case 0:
				selectedService = menuController.excute(selectedService, sc);
				break;
				
			case 1:
				
				break;
				
			case 2:
				selectedService = memberController.excute(selectedService, memberDao, sc);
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

}
