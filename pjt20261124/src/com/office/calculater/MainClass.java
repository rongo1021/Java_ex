package com.office.calculater;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		Calculater calculater = new Calculater();
		
		System.out.println("첫 번째 숫자 입력: ");
		calculater.firstNum = scanner.nextInt();
		
		System.out.println("연산자 입력: ");
		calculater.operator = scanner.next();
		
		System.out.println("두 번째 숫자 입력: ");
		calculater.secondNum = scanner.nextInt();
		
		scanner.close();
	}
	
}
