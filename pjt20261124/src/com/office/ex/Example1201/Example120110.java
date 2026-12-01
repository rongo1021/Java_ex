/*
 * 문제
 * 구구단을 출력해보자
 * 
 * 입력
 * 없음
 * 
 * 출력
 * 구구단을 2단부터 9단까지, 9열 8행으로 출력해본다.
 *
 * 필요한 것
 * 2부터 9까지 총 8개의 기본값
 * 기본값을 반복적으로 총 1부터 9까지 곱한값을 출력한다.
 *
 */


package com.office.ex.Example1201;

public class Example120110 {

	public static void main(String[] args) {
		
		for (int i = 1; i <= 9; i++) {
			for (int o = 2; o <= 9; o++) {
					System.out.printf(o != 9 ? "%d x %d = %2d " : "%d x %d = %2d%n",o,i,o*i);	
			
			}
		
		}
		
	}
	
}