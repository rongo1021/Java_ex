/*
 * 문제
 * 사용자가 길이(cm)를 입력하면 inch로 환산하는 프로그램을 만드시오(단, 1cm는 0.39inch로 한다).
 * 
 * 입력
 * 첫째 줄에 길이를 입력한다.
 * 
 * 출력
 * 첫째 줄에 인치를를 출력한다.
 */


package com.office.ex.Example1130;

import java.util.Scanner;

public class Example113008 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("변환하려는 길이를 입력하세요(cm): ");
        int a = sc.nextInt();
		
        double b = a*0.39;
        
        System.out.println("\"" + a + "cm\"는 \"" + b +"inch\"입니다.");
        
		sc.close();
		
	}

}