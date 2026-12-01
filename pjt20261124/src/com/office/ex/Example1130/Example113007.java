/*
 * 문제
 * 밤 최저 기온과 낮 최고 기온을 입력하면 일교차를 출력하는 프로그램을 만드시오.
 * 
 * 입력
 * 첫째 최저 기온이 주어진다고 가정한다.
 * 둘째 줄에 최고 기온이 주어진다고 가정한다.
 * 
 * 출력
 * 첫째 줄에 일교차를 출력한다.
 */


package com.office.ex.Example1130;

import java.util.Scanner;

public class Example113007 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("최저 기온을 입력하세요: ");
        double a = sc.nextDouble();
		
        System.out.print("최고 기온을 입력하세요: ");
        double b = sc.nextDouble();
        
        System.out.println("일교차는 " + (double)(b-a) + "°C 입니다.");
        
		sc.close();
		
	}

}