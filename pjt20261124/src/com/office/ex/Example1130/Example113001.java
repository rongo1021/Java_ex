/*
 * 문제
 * 해수면에서 10m 내려갈 때만다 수온이 0.7도씩 내려간다고 가정할 때, 
 * 사용자가 수심을 입력하면 수온을 출력하는 프로그램을 만들어 보자.
 * (단, 해수면의 온도는 20도이다.)
 * 
 * 입력
 * 첫째 줄에 현재의 수심 N(0 ≤ N ≤ 1000)이 주어진다고 가정한다.
 * 수온은 최소 0℃ 까지 내려간 후 변화가 없다고 가정한다.
 * 
 * 출력
 * 첫째 줄에 현재의 수심과 온도를 출력한다.
 */


package com.office.ex.Example1130;

import java.util.Scanner;

public class Example113001 {

	public static void main(String[] args) {
		
		float temp = 20;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("현재 수심을 입력하세요: ");
		int n = sc.nextInt();
		
		temp -= ((n/10)*0.7);
		
		System.out.println(temp > 0 ? "수심" + n + "m의 수온은" + temp + "℃ 입니다." : "수심" + n + "m의 수온은0℃ 입니다.");
		
		sc.close();
		
	}
	
}
