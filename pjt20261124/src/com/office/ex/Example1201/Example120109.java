/*
 * 문제
 * 출생연도 끝자리(endBirthYear)와 나이(age)를 입력하면
 * 다음 요구사항에 맞춰 마스크 구매 가능한 요일을 출력하는 프로그램을 만드시오
 * 출생연도 끝자리 1, 6 ==> 월
 * 출생연도 끝자리 2, 7 ==> 화
 * 출생연도 끝자리 3, 8 ==> 수
 * 출생연도 끝자리 4, 9 ==> 목
 * 출생연도 끝자리 5, 0 ==> 금
 * 
 * 입력
 * 첫째 줄에 출생연도 N이 주어진다. (1900 <= X <= 2030)
 * 
 * 출력
 * 첫째 줄에 마스크 구매 가능 요일을 출력한다.
 */


package com.office.ex.Example1201;

import java.util.Scanner;

public class Example120109 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("출생연도를 입력하세요: ");
		int n = sc.nextInt();
		n %= 10;
		
		if (n == 1 || n == 6) {
			System.out.println("월요일");
		} else if (n == 2 || n == 7){
			System.out.println("화요일");
		} else if (n == 3 || n == 8){
			System.out.println("수요일");
		} else if (n == 4 || n == 9){
			System.out.println("목요일");
		} else {
			System.out.println("금요일");
		}
		
		sc.close();
		
	}
	
}
