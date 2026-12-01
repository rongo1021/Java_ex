package com.office.ex;


import java.util.Scanner;

/* 1. 출력(Output)
 *
 * - 프로그램에서 처리한 결과나 데이터를 콘솔에 표시하는 기능
 * - Java에서는 System.out을 사용하여 콘솔에 출력
 *
 *
 * 1-1. System.out.print()
 *
 * - 소괄호 안에 전달한 내용을 콘솔에 출력
 * - 출력 후 자동으로 줄바꿈하지 않음
 * - 다음 출력 내용이 같은 줄에 이어서 표시됨
 *
 * 예시:
 * System.out.print("Hello");
 * System.out.print("Java");
 *
 * 출력 결과:
 * HelloJava
 *
 *
 * 1-2. System.out.println()
 *
 * - 소괄호 안에 전달한 내용을 콘솔에 출력
 * - 출력이 끝나면 자동으로 줄바꿈
 * - 다음 출력 내용은 새로운 줄에서 시작
 *
 * 예시:
 * System.out.println("Hello");
 * System.out.println("Java");
 *
 * 출력 결과:
 * Hello
 * Java
 *
 * - 줄바꿈 문자: \n
 *
 *
 * 1-3. System.out.printf()
 *
 * - 지정한 형식에 맞춰 데이터를 출력하는 메서드
 * - 여러 종류의 데이터를 원하는 형태로 표현할 때 사용
 * - print()나 println()과 달리 자동으로 줄바꿈하지 않음
 *
 * 2. 입력(Input)
 *
 * - 사용자가 프로그램에 데이터를 전달하는 기능
 * - Java에서는 Scanner 클래스를 이용하여 콘솔 입력을 처리할 수 있음
 *
 *
 * 2-1. Scanner 클래스
 *
 * - 사용자로부터 입력받은 데이터를 읽어오는 클래스
 * - java.util 패키지에 포함되어 있음
 *
 * Scanner 사용 과정:
 *
 * 1. Scanner 클래스 불러오기
 *    import java.util.Scanner;
 *
 * 2. Scanner 객체 생성
 *    Scanner sc = new Scanner(System.in);
 *
 * 3. 입력 메서드를 사용하여 데이터 입력받기
 *
 * 4. 사용이 끝나면 자원 해제
 *    sc.close();
 *
 * - import: 다른 패키지에 있는 클래스를 사용할 수 있도록 불러오는 구문
 * - new: 객체를 생성하는 연산자
 * - System.in: 키보드 입력을 받는 표준 입력 스트림
 * - sc: Scanner 객체를 참조하는 변수
 * - close(): Scanner가 사용하는 입력 자원을 닫는 메서드
 *
 * ※ System.in을 사용하는 Scanner를 닫으면 표준 입력 스트림도
 *    함께 닫히므로 이후 입력을 받을 수 없다는 점에 주의
 *
 *
 * 2-2. Scanner 입력 메서드
 *
 * [문자열 입력]
 *
 * - next()
 *   : 공백이나 줄바꿈을 기준으로 문자열을 입력받음
 *   : 공백이 포함된 문자열은 공백 앞까지만 입력
 *
 * - nextLine()
 *   : 한 줄 전체를 문자열로 입력받음
 *   : 공백을 포함한 문자열 입력 가능
 *   : Enter를 입력할 때까지 입력받음
 *
 *
 * [정수 입력]
 *
 * - nextByte()
 *   : byte형 정수 입력
 *
 * - nextShort()
 *   : short형 정수 입력
 *
 * - nextInt()
 *   : int형 정수 입력
 *
 * - nextLong()
 *   : long형 정수 입력
 *
 *
 * [실수 입력]
 *
 * - nextFloat()
 *   : float형 실수 입력
 *
 * - nextDouble()
 *   : double형 실수 입력
 *
 *
 * [논리형 입력]
 *
 * - nextBoolean()
 *   : boolean형 논리값 입력
 *   : true 또는 false 입력
 *
 *
 * [문자 입력]
 *
 * - Scanner에는 char형 문자를 직접 입력받는 메서드가 없음
 * - next()로 문자열을 입력받은 뒤 charAt()으로 특정 위치의 문자 추출
 *
 *
 * 2-3. 입력 메서드 사용 시 주의사항
 *
 * - nextInt(), nextFloat() 등은 입력한 값만 읽고
 *   줄바꿈 문자는 입력 버퍼에 남겨둘 수 있음
 * - 이후 nextLine()을 호출하면 남아 있는 줄바꿈을
 *   읽어 빈 문자열이 입력된 것처럼 동작할 수 있음
 * - 숫자 입력 후 nextLine()을 사용할 때는
 *   입력 버퍼에 남은 줄바꿈을 처리해야 함
 *
 *
 * 3. 입출력 관련 주요 구성 요소
 *
 * - System.out
 *   : 콘솔에 데이터를 출력하기 위한 표준 출력 스트림
 *
 * - System.in
 *   : 키보드로부터 데이터를 입력받기 위한 표준 입력 스트림
 *
 * - Scanner
 *   : 입력 스트림으로부터 데이터를 읽어오는 클래스
 *
 */

public class InputOutput {

    public static void main(String[] args) {

        // 출력 예시
        System.out.print("Hello ");
        System.out.println("Java");

        // Scanner 객체 생성
        Scanner sc = new Scanner(System.in);

        // 문자열 입력
        System.out.print("이름 입력: ");
        String name = sc.nextLine();

        // 정수 입력
        System.out.print("나이 입력: ");
        int age = sc.nextInt();

        // 입력 결과 출력
        System.out.println("이름: " + name);
        System.out.println("나이: " + age);

        sc.close();

    }

}

