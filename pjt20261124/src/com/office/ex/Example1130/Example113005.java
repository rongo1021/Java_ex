/*
 * 문제
 * 사용자가 시간(hour), 분(minute), 초(seconde)를 입력하면
 * 초로 환산된 시간이 출력되는 프로그램을 만들자.
 * 
 * 입력
 * 첫째 줄에 시간이 주어진다고 가정한다.
 * 둘째 줄에 분이 주어진다고 가정한다.
 * 셋째 줄에 초가 주어진다고 가정한다.
 * 
 * 출력
 * 현재 시간을 초로 환산하여 출력한다.
 */


package com.office.ex.Example1130;

import java.util.Scanner;

public class Example113005 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("현재 시간을 입력하세요(시간): ");
        int a = sc.nextInt();
		
        System.out.print("현재 시간을 입력하세요(분): ");
        int b = sc.nextInt();
        
        System.out.print("현재 시간을 입력하세요(초): ");
        int c = sc.nextInt();
        
        System.out.println(a + "시간" + b + "분" + c + "초는 총 " + ((a*3600)+(b*60)+c) + " 초 입니다.");
        
		sc.close();
		
	}

}
