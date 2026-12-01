/*
 * 문제
 * 학생의 국어, 영어, 수학 점수를 입력하면
 * 총점과 평균을 출력하는 프로그램을 만들자.
 * 
 * 입력
 * 첫째 줄에 국어 점수가 주어진다고 가정한다.
 * 둘째 줄에 영어 점수가 주어진다고 가정한다.
 * 셋째 줄에 수학 점수가 주어진다고 가정한다.
 * 
 * 출력
 * 첫째 줄에 총점과 평균을 출력한다.
 */


package com.office.ex.Example1130;

import java.util.Scanner;

public class Example113006 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("국어 점수를 입력하세요: ");
        int a = sc.nextInt();
		
        System.out.print("영어 점수를 입력하세요: ");
        int b = sc.nextInt();
        
        System.out.print("수학 점수를 입력하세요: ");
        int c = sc.nextInt();
        
        System.out.println("총점은 " + (a+b+c) + "점, 평균은 " + ((a+b+c)/3.0) + "점 입니다.");
        
		sc.close();
		
	}

}
