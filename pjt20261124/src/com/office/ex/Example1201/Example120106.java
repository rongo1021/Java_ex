/*
 * 문제
 * 국가재난지원금 수령액 조회하기 
 * 다음은 가구 인원수에 따른 국가재난지원금 수령액을 안내하는 프로그램입니다.
 * 표를 참고하여 프로그램을 만들어봅시다.
 * 1인 가구: 400,000원
 * 2인 가구: 600,000원
 * 3인 가구: 800,000원
 * 4인 가구 이상: 1,000,000원
 * 
 * 입력
 * 첫째 줄에 정수 N이 주어진다. (0 <= N <= 10)
 * 
 * 출력
 * 첫째 줄에 지원금을 출력한다.
 */


package com.office.ex.Example1201;

import java.util.Scanner;

public class Example120106 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("가구원의 수를 입력하세요: ");
		int n = sc.nextInt();
		
		switch (n) {
		case 1:
			System.out.println("400,000원");
			break;
		case 2:
			System.out.println("600,000원");
			break;
		case 3:
			System.out.println("800,000원");
			break;
		default:
			System.out.println("1,000,000원");
			break;
		}
		
		sc.close();
		
	}
	
}
