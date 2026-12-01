/*
 * 문제
 * 버스 전용차로 단속 프로그램 만들기
 * 다음 요구사항을 참고하여 버스 전용차로 단속 프로그램을 만들어봅시다.
 * - 버스 전용차로에 버스가 아닌 승용차가 주행할 경우 단속한다
 * - 단 토요일 및 공휴일은 단속을 하지 않는다.
 * 
 * 입력
 * 첫째 줄에 오늘이 어떤요일인지 주어진다.
 * 둘째 줄에 현재 주행중인 차량의 차종이 아래와 같이 주어진다.
 * - 1번은 버스, 2번은 승용차, 그 외의 번호는 기타 특수 차종.
 * 
 * 출력
 * 첫째 줄에 단속 여부를 출력한다.
 */


package com.office.ex.Example1201;

import java.util.Scanner;

public class Example120108 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("요일을 입력하세요: ");
		String n = sc.nextLine();
		
		if ("토요일".equals(n) || "일요일".equals(n)) {
			System.out.print("토요일 및 공휴일은 단속하지 않습니다.");
		} else {
			System.out.print("차종을 번호에 맞게 입력하세요: ");
			int i = sc.nextInt();
			if (i == 1) {
				System.out.print("단속 대상이 아닙니다.");
			} else {
				System.out.print("단속 대상입니다.");
			}
		}
		
		sc.close();
		
	}
	
}
