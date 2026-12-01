/*
 * 문제
 * 짝/홀 구분하기
 * 사용자가 정수를 입력하면 짝수 인지 홀수 인지 출력합니다..
 * 
 * 입력
 * 첫째 줄에 정수 N이 주어진다. (-100,000 <= N <= 100,000)
 * 
 * 출력
 * 첫째 줄에 N이 홀수인지 짝수인지 출력한다.
 */


package com.office.ex.Example1201;

import java.util.Scanner;

public class Example120102 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("정수를 입력하세요: ");
		int n = sc.nextInt();
		
		System.out.println(n % 2 == 0 ? "짝수입니다.": "홀수입니다.");
		
		sc.close();
		
	}
	
}
