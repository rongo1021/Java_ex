/*
 * 문제
 * 기계의 온도를 감지하여 팬을 자동으로 구동하는 장치를 만들려고 합니다.
 * 다음 요구사항을 참고하여 프로그램을 만들어봅시다.
 * - 기계 온도를 입력한다.
 * - 기계 온도가 40 이상이면 ‘팬(Fan) 가동’을 출력한다.
 * - 기계 온도가 40 미만이면 ‘팬(Fan) 중지’를 출력한다.
 * 
 * 입력
 * 첫째 줄에 정수 N이 주어진다. (0 <= N <= 100)
 * 
 * 출력
 * 첫째 줄에 팬의 가동 여부를 출력한다.
 */


package com.office.ex.Example1201;

import java.util.Scanner;

public class Example120104 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("기계 온도를 입력하세요: ");
		int n = sc.nextInt();
		
		System.out.println(n >= 40 ? "팬(Fan) 가동": "팬(Fan) 중지");
		
		sc.close();
		
	}
	
}
