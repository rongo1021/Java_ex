package com.office.ex;

/* 1. 연산자(Operator)
 *
 * - 값을 계산하거나 비교하는 등 특정 연산을 수행하는 기호
 * - 연산의 대상이 되는 값을 피연산자(Operand)라고 함
 *
 * - + : 연산자
 * - a, b : 피연산자
 * - 연산 결과는 하나의 값이 되어 result에 저장됨
 *
 *
 * 1-1. 연산자의 종류
 *
 * - 산술 연산자    : +  -  *  /  %
 * - 증감 연산자    : ++  --
 * - 대입 연산자    : =  +=  -=  *=  /=  %=
 * - 비교 연산자    : ==  !=  >  >=  <  <=
 * - 논리 연산자    : &&  ||  !
 * - 삼항 연산자    : 조건식 ? 값1 : 값2
 * - 문자열 연결    : +
 *
 *
 * 2. 산술 연산자(Arithmetic Operator)
 *
 * - +  : 더하기
 * - -  : 빼기
 * - *  : 곱하기
 * - /  : 나누기(몫)
 * - %  : 나머지
 *
 *
 * 2-1. 정수 나눗셈 주의
 *
 * - 정수 / 정수의 결과는 정수
 * - 소수점 아래는 반올림이 아니라 버려짐
 * - 실수 결과가 필요하면 피연산자 중 하나를 실수로 만들어야 함
 *
 *
 * 2-2. 나머지 연산자(%)
 *
 * - 나눗셈의 나머지를 구함
 * - 짝수/홀수 판별, 배수 판별, 단위 변환 등에 활용
 *
 *
 * 2-3. 0으로 나누기
 *
 * - 정수를 0으로 나누면 실행 중 오류(ArithmeticException) 발생
 * - 실수를 0으로 나누면 오류 대신 Infinity 또는 NaN이 됨
 *
 *
 * 3. 연산 중 형변환(Type Conversion)
 *
 * 3-1. 자동 형변환(Promotion)
 *
 * - 서로 다른 자료형끼리 연산하면 더 큰 자료형으로 자동 변환된 후 계산
 * - byte, short, char끼리의 연산 결과는 int
 *
 * 크기 순서:
 * byte → short → int → long → float → double
 *
 *
 * 3-2. 강제 형변환(Casting)
 *
 * - (자료형)값 형태로 원하는 자료형으로 직접 변환
 * - 큰 자료형 → 작은 자료형으로 바꿀 때 사용
 * - 실수 → 정수 변환 시 소수점 아래는 버려짐
 *
 *
 * 4. 증감 연산자(Increment / Decrement)
 *
 * - ++ : 값을 1 증가
 * - -- : 값을 1 감소
 *
 * 4-1. 전위와 후위
 *
 * - 전위(++a) : 먼저 증가시킨 후 값을 사용
 * - 후위(a++) : 현재 값을 먼저 사용한 후 증가
 * - 단독으로 쓸 때(a++; 또는 ++a;)는 결과가 같음
 *
 *
 * 5. 대입 연산자(Assignment Operator)
 *
 * - = : 오른쪽 값을 왼쪽 변수에 저장
 *
 * 5-1. 복합 대입 연산자
 *
 * - 연산과 대입을 한 번에 처리
 *
 * a += 3  →  a = a + 3
 * a -= 3  →  a = a - 3
 * a *= 3  →  a = a * 3
 * a /= 3  →  a = a / 3
 * a %= 3  →  a = a % 3
 *
 * - 복합 대입 연산자는 결과를 왼쪽 변수의 자료형으로 자동 형변환함
 * 
 *
 * 6. 비교 연산자(Comparison Operator)
 *
 * - 두 값을 비교하여 결과를 boolean(true / false)으로 반환
 *
 * - == : 같다
 * - != : 같지 않다
 * - >  : 크다
 * - >= : 크거나 같다
 * - <  : 작다
 * - <= : 작거나 같다
 *
 *
 * 7. 논리 연산자(Logical Operator)
 *
 * - boolean 값끼리 연산하여 boolean 결과를 반환
 *
 * - && (AND) : 둘 다 true일 때만 true
 * 				왼쪽이 false이면 오른쪽을 계산하지 않음 (결과가 이미 false)
 * - || (OR)  : 하나라도 true이면 true
 * 				왼쪽이 true이면 오른쪽을 계산하지 않음 (결과가 이미 true)
 * - !  (NOT) : true ↔ false 반전
 * 
 *
 * 8. 삼항 연산자(Ternary Operator)
 *
 * - 조건식의 결과에 따라 두 값 중 하나를 선택
 * - 피연산자가 3개라서 삼항 연산자라고 부름
 *
 * 형식:
 * 조건식 ? 참일 때 값 : 거짓일 때 값
 *
 *
 * 9. 문자열 연결 연산자(+)
 *
 * - 피연산자 중 하나라도 문자열이면 + 는 문자열 연결로 동작
 * - 왼쪽에서 오른쪽 순서로 계산되므로 위치에 따라 결과가 달라짐
 *
 * 예시:
 * "합계: " + 1 + 2    → "합계: 12"
 * 1 + 2 + " 합계"     → "3 합계"
 * "합계: " + (1 + 2)  → "합계: 3"
 *
 * - 숫자 계산 결과를 문자열과 함께 출력할 때는 괄호로 감싸기
 *
 *
 * 10. 연산자 우선순위(Precedence)
 *
 * - 여러 연산자가 함께 쓰이면 우선순위가 높은 것부터 계산
 *
 * 높음
 *  1. ( )                    괄호
 *  2. ++  --  !  (자료형)      단항 연산자
 *  3. *  /  %                곱셈, 나눗셈, 나머지
 *  4. +  -                   덧셈, 뺄셈
 *  5. >  >=  <  <=           대소 비교
 *  6. ==  !=                 동등 비교
 *  7. &&                     논리 AND
 *  8. ||                     논리 OR
 *  9. ? :                    삼항 연산자
 * 10. =  +=  -=  *=  /=  %=  대입 연산자
 * 낮음
 *
 * - 대입 연산자는 오른쪽에서 왼쪽으로 계산
 * - 우선순위가 헷갈리면 괄호로 명확하게 표시하는 것이 좋음
 */

public class Operator {

	public static void main(String[] args) {

		// 2. 산술 연산자
		int a = 7;
		int b = 2;

		System.out.println("===== 2. 산술 연산자 =====");
		System.out.println("a + b = " + (a + b));
		System.out.println("a - b = " + (a - b));
		System.out.println("a * b = " + (a * b));
		System.out.println("a / b = " + (a / b));         // 3 (정수 나눗셈)
		System.out.println("a / 2.0 = " + (a / 2.0));     // 3.5
		System.out.println("a % b = " + (a % b));         // 1

		// 2-2. 나머지 연산자로 분, 초 계산
		int totalSec = 3725;
		System.out.println(totalSec + "초 = " + (totalSec / 60) + "분 " + (totalSec % 60) + "초");

		// 3. 연산 중 형변환
		float f1 = 3.14f;
		int i1 = 3;

		System.out.println("\n===== 3. 형변환 =====");
		System.out.println("f1 + i1 = " + (f1 + i1));     // float 결과 (6.1400003, 실수 오차)
		System.out.println("(int)f1 = " + (int)f1);       // 3 (소수점 버림)
		System.out.println("(double)a / b = " + ((double)a / b));

		// 4. 증감 연산자
		int x = 5;
		int y = ++x;   // 전위: 먼저 증가
		int p = 5;
		int q = p++;   // 후위: 나중에 증가

		System.out.println("\n===== 4. 증감 연산자 =====");
		System.out.println("전위: x = " + x + ", y = " + y);   // x = 6, y = 6
		System.out.println("후위: p = " + p + ", q = " + q);   // p = 6, q = 5

		// 5. 복합 대입 연산자
		float temp = 20;
		temp -= 0.7;   // temp = temp - 0.7; 로 쓰면 컴파일 오류

		int num = 10;
		num += 5;      // 15
		num *= 2;      // 30
		num %= 7;      // 2

		System.out.println("\n===== 5. 대입 연산자 =====");
		System.out.println("temp = " + temp);
		System.out.println("num = " + num);

		// 6. 비교 연산자
		System.out.println("\n===== 6. 비교 연산자 =====");
		System.out.println("a == b : " + (a == b));
		System.out.println("a != b : " + (a != b));
		System.out.println("a > b  : " + (a > b));
		System.out.println("a <= b : " + (a <= b));

		// 7. 논리 연산자
		int height = 150;

		System.out.println("\n===== 7. 논리 연산자 =====");
		System.out.println("true && false : " + (true && false));
//		System.out.println("true || false : " + (true || false));
		System.out.println("!true : " + (!true));
		System.out.println("120 이상 170 미만 : " + (height >= 120 && height < 170));

		// 8. 삼항 연산자
		int score = 75;
		String result = (score >= 60) ? "합격" : "불합격";

		System.out.println("\n===== 8. 삼항 연산자 =====");
		System.out.println(score + "점은 " + result);
		System.out.println(a + "은(는) " + (a % 2 == 0 ? "짝수" : "홀수"));

		// 9. 문자열 연결 연산자
		System.out.println("\n===== 9. 문자열 연결 =====");
		System.out.println("합계: " + 1 + 2);     // 합계: 12
		System.out.println(1 + 2 + " 합계");      // 3 합계
		System.out.println("합계: " + (1 + 2));   // 합계: 3

		// 10. 연산자 우선순위
		System.out.println("\n===== 10. 우선순위 =====");
		System.out.println("2 + 3 * 4 = " + (2 + 3 * 4));       // 14
		System.out.println("(2 + 3) * 4 = " + ((2 + 3) * 4));   // 20

	}

}
