package com.office.ex;

import java.util.Scanner;

import com.office.ex.member.MemberController;
import com.office.ex.member.MemberDao;
import com.office.ex.menu.MenuController;

public class MainController {

	public void excute() {
		
		MenuController menuController = new MenuController();
		MemberController memberController = new MemberController();
		Scanner sc = new Scanner(System.in);
		
		boolean systemFlag = true;
		CommonData commonData = new CommonData();
		MemberDao memberDao = new MemberDao();
		
		while (systemFlag) {
			
			switch (commonData.getSelectedServiceName()) {
			
			case 0:
				commonData = menuController.excute(commonData, sc);
				break;
				
			case 1:
				
				break;
				
			case 2:
				commonData = memberController.excute(commonData, memberDao, sc);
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
