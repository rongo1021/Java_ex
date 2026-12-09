package com.office.calculator;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Calculator calculator = new Calculator();
		
		System.out.println("첫 번째 숫자 입력");
		calculator.setA(sc.nextInt());
		
		System.out.println("두 번째 숫자 입력");
		calculator.setB(sc.nextInt());
		
		System.out.println("연산자 입력");
		calculator.reslult(sc.next());
		
		
		sc.close();
		
	}
	
}
