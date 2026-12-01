/*
 * 문제
 * DW 놀이동산은 어린이용 범퍼카의 사용 기준을 ‘신장이 120cm 이상이고 170cm 미만인 어린이’
 * 라고 규정하였습니다. 어린이용 범퍼카를 탑승할 수 있는지 여부를 알려주는 프로그램을 만들어봅시다
 * (탑승 가능은 true, 탑승 불가능은 false를 출력합니다).
 * 
 * 입력
 * 첫째 줄에 신장을 입력한다.
 * 
 * 출력
 * 첫째 줄에 탑승가능 여부를 출력한다.
 */


package com.office.ex;

import java.util.Scanner;

public class Example112410 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("신장을 입력하세요: ");
        int n = sc.nextInt();	
        
        System.out.println(n >= 120 && 170 > n  ? "true" : "false");
        
		sc.close();
		
	}

}