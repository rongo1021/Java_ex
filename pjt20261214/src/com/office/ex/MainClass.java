package com.office.ex;

import java.util.Scanner;

import com.office.ex.member.MemberController;

public class MainClass {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		boolean systemFlag = true;
		
		while (systemFlag) {
		
		System.out.println("1.Member    2.Memo    99.Shutdown");
		int selctedMenuNum = sc.nextInt();

		switch (selctedMenuNum) {
		case 1:
			
			MemberController memberController = new MemberController(sc);
			
			break;
			
		case 2:
			
			break;
			
		case 99:
			systemFlag = false;
			System.out.println("GoodBye");
			break;

		default:
			break;
		}
		
		}
		
		sc.close();
	}
	
}
