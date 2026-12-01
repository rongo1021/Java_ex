/*
 * 문제
 * A회사는 3대의 컴퓨터로 8시간을 일하면 하루 업무를 처리할 수 있다.
 * 단축 근무를 하게 되어 근무 시간이 줄게 되었다면 몇 대의 컴퓨터가 더 필요한가? 
 * 근무 시간을 입력하면 필요한 컴퓨터 수량을 파악하는 프로그램을 만들자.
 * 
 * 입력
 * 첫째 줄에 근무시간을 입력한다고 가정한다.
 * 
 * 출력
 * 첫째 줄에 추가로 필요한 컴퓨터 수량을 입력한다.
 */


package com.office.ex.Example1130;

import java.util.Scanner;

public class Example113003 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("변경된 근무 시간을 입력하세요: ");
        float a = sc.nextInt();
		
        a = (int)Math.ceil(24/a);
        
        System.out.println(a-3 > 0 ? "추가로 필요한 컴퓨터는 " + (int)(a-3) + "대 입니다." : "컴퓨터가 추가로 필요하지 않습니다.");
        
		sc.close();
		
	}

}
