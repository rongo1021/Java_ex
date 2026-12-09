/*
 * 문제
 * 다음 요구사항을 충족하는 프로그램을 if~ elif문을 이용해서 만드시오.
 * 신장과 몸부게를 입력한다.
 * BMI 지수를 구한다.
 * BMI 지수가      ~ 18.5 ‘저체중’을 출력한다.
 * BMI 지수가 18.5 ~ 22.9 ‘정상’을 출력한다.
 * BMI 지수가 22.9 ~ 29.9 ‘비만1단계’를 출력한다.
 * BMI 지수가 29.9 ~ 34.9 ‘비만2단계’를 출력한다.
 * BMI 지수가 34.9 ~      ‘비만3단계’를 출력한다.
 * 
 * 입력
 * 첫째 줄에 신장 X가 주어진다. (120 <= X <= 200)
 * 둘째 줄에 체중 Y가 주어진다. (30 <= Y <= 150)
 * 
 * 출력
 * 첫째 줄에 BMI 단계를 출력한다.
 */


package com.office.ex.Example1201;

import java.util.Scanner;

public class Example120107 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("신장을 입력하세요(cm): ");
		float x = sc.nextInt();
		System.out.print("체중을 입력하세요(kg): ");
		int y = sc.nextInt();
		
		x /= 100;
				
		float bmi = y / (x*x);
		
		if (bmi >= 34.9) {
			System.out.println("비만3단계");
		} else if (bmi >= 29.9) {
			System.out.println("비만2단계");
		} else if (bmi >= 22.9) {
			System.out.println("비만1단계");
		} else if (bmi >= 18.5) {
			System.out.println("정상");
		} else {
			System.out.println("저체중");
		}
		
		sc.close();
		
	}
	
}
