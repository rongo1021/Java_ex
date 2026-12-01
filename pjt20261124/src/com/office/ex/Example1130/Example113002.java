/*
 * 문제
 * 속도와 시간을 입력하면 자동차의 주행 거리를 구하는 프로그램을 만들자.
 * 
 * 입력
 * 첫째 줄에 속도를 입력한다고 가정한다.
 * 둘째 줄에 시간을 입력한다고 가정한다.
 * 
 * 출력
 * 첫째 줄에 주행거리를 출력한다.
 */


package com.office.ex.Example1130;

import java.util.Scanner;

public class Example113002 {
	
	public static void main(String[] args) {
				
		Scanner sc = new Scanner(System.in);
		
		int a, b;
		
		System.out.print("속도를 입력하세요(km/h): ");
		a = sc.nextInt();
		
		System.out.print("주행 시간을 입력하세요(h): ");
		b = sc.nextInt();
		
		System.out.println("주행거리는" + a*b + "km입니다.");
		
		sc.close();
		
	}

}
