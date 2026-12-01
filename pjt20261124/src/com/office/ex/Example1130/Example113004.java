/*
 * 문제
 * 사용자가 가로와 세로의 길이를 입력하면 
 * 사각형과 삼각형의 넓이를 출력하는 프로그램을 만들자.
 * 
 * 입력
 * 첫째 줄에 가로의 길이가 주어진다고 가정한다.
 * 두번째 줄에 세로의 길이가 주어진다고 가정한다.
 * 
 * 출력
 * 첫째 줄에 두 길이로 만들 수 있는 사각형의 크기를 출력한다.
 * 셋째 줄에 두 길이로 만들 수 있는 직각삼각형의 크기를 출력한다.
 */


package com.office.ex.Example1130;

import java.util.Scanner;

public class Example113004 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("가로의 길이를 입력하세요: ");
        int a = sc.nextInt();
		
        System.out.print("세로의 길이를 입력하세요: ");
        int b = sc.nextInt();
        
        System.out.println("사각형의 넓이는 " + a*b + " 입니다.");
        System.out.println("삼각형의 넓이는 " + (a*b)/2.0 + " 입니다.");
        
		sc.close();
		
	}

}
