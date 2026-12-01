/*
 * 문제
 * 제한 속도가 50km/h인 도로에서 속도위반을 하는 자동차에 경고를 하는 프로그램을 만들어봅시다.
 * 사용자가 현재 속도를 입력하면 속도 위반인지 아닌지 출력합니다.
 * 
 * 입력
 * 첫째 줄에 현재 속력이 주어진다
 * 
 * 출력
 * 첫째 줄에 과속 여부를 출력한다.
 */


package com.office.ex.Example1201;

import java.util.Scanner;

public class Example120101 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("현재 속력을 입력하세요: ");
		int n = sc.nextInt();
		
		System.out.println(n > 50 ? "속도 위반입니다.": "규정 속도 이내입니다.");
		
		sc.close();
		
	}
	
}
