/*
 * 문제
 * DW마트는 수입과 지출을 입력하면 흑자인지 적자인지 판별하는 프로그램을 도입하려고 합니다.
 * 마트 수익 결과를 알려주는 프로그램을 만들어봅시다. (단, 손익이 0일때는 적자로 취급한다)
 * 
 * 입력
 * 첫째 줄에 수입을 입력한다.
 * 두번째 줄에 지출읍 입력한다.
 * 
 * 출력
 * 첫째 줄에 수익 결과를 출력한다.
 */


package com.office.ex.Example1130;

import java.util.Scanner;

public class Example113009 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("수입을 입력하세요: ");
        int a = sc.nextInt();
		
        System.out.print("지출을 입력하세요: ");
        int b = sc.nextInt();
        
        System.out.println(a > b ? "흑자입니다." : "적자입니다.");
        
		sc.close();
		
	}

}