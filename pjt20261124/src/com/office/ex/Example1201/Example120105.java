/*
 * 문제
 * 자동 주문 시스템 만들기
 * 다국어를 지원하는 식당에서 사용할 자동 주문 시스템을 만들고자 합니다.
 * 1번을 누르면 한국어로, 2번을 누르면 영어로, 3번을 누르면 중국어로, 
 * 그 외 번호는 영어로 주문을 받는 프로그램을 만들어봅시다.
 * 
 * 입력
 * 첫째 줄에 정수 N이 주어진다. (0 <= N <= 10)
 * 
 * 출력
 * 첫째 줄에 언어를 출력한다.
 */


package com.office.ex.Example1201;

import java.util.Scanner;

public class Example120105 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("번호를 입력하세요: ");
		int n = sc.nextInt();
		
		switch (n) {
		case 1:
			System.out.println("한국어");
			break;
		case 3:
			System.out.println("중국어");
			break;
		default:
			System.out.println("영어");
			break;
		}
		
		sc.close();
		
	}
	
}
