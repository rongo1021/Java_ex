/*
 * 문제
 * 시험 통과 실패 구분하기
 * 사용자가 자신의 시험 성적을 입력한 후 점수가 80이상이면 통과 그렇지 않으면 실패를 출력합니다.
 * 
 * 입력
 * 첫째 줄에 정수 N이 주어진다. (0 <= N <= 100)
 * 
 * 출력
 * 첫째 줄에 시헙 통과 여부를 출력한다.
 */


package com.office.ex.Example1201;

import java.util.Scanner;

public class Example120103 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("점수를 입력하세요: ");
		int n = sc.nextInt();
		
		System.out.println(n >= 80 ? "통과": "실패");
		
		sc.close();
		
	}
	
}
