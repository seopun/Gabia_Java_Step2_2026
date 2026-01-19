//#substring #printf #printStackTrace
package chapter16;

import java.util.Scanner;

public class Day18_04_ThrowsMain {

// 문자열을 숫자로 바꾸어서 구구단 출력
	private void gugudan(String str) {
		int num = Integer.parseInt(str);
		for (int i = 1; i < 10; i++) {
			System.out.printf("%d * %d = %d\n", num, i, num * i);
		}

	}

// 입력한 값에서 첫번째 자리만 잘라내기
	public void getNumber(String str) throws Exception {
		String s = str.substring(0, 1); // 0번째 첨자에서 하나.
		gugudan(s);
	} // 문제가 생기면 Exception으로 넘긴다. 이 코드에서는 없어도 상관은 없다.

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		Day18_04_ThrowsMain te = new Day18_04_ThrowsMain();

		System.out.print("구구단 숫자 입력 > ");
		String s = scanner.next();

		te.gugudan(s);
		System.out.println();

		try {
			te.getNumber(s);
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("숫자를 입력하세요");
		}
		System.out.println("program end!!");
		scanner.close();
	}

}
// d가 데시멀? %가 타입? %d가 그래서 뭐인 거지
// throws가 뭐더라.  Exception은 뭐더라.

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day18_04_ThrowsMain.java
//주제: throws를 이용한 예외 전가와 printf 포맷 문자열
//작성일: 2026년 1월 14일
//============================================
//
//[코드 핵심 개념 - throws로 예외를 호출자에게 전가]
//→ throws는 메서드 선언부에 붙어, 이 메서드에서 발생할 수 있는 예외를 직접 처리하지 않고 호출한 쪽에 떠넘기는 키워드입니다.
//→ printf는 포맷 문자열을 사용해 변수 값을 지정된 형식으로 출력하는 메서드입니다.
//
//1. "d가 데시멀? %가 타입? %d가 그래서 뭐인 거지"
//→ 판단: (거칠지만 맞음)
//→ 설명: %d에서 %는 "여기에 값이 들어간다"는 플레이스홀더(placeholder) 기호이고,
// d는 decimal(10진수 정수)를 의미합니다.
// %d는 int, long 같은 정수 타입 값을 출력할 때 사용합니다.
// printf("%d * %d = %d\n", num, i, num * i);는
// "num * i = 결과값" 형태로 세 개의 정수를 차례로 채워 넣어 출력합니다.
// 실무에서는 %d(정수), %f(실수), %s(문자열), %n(줄바꿈)을 가장 많이 사용합니다.
// C언어 printf의 영향을 크게 받은 문법입니다.
//→ 관련 코드: System.out.printf("%d * %d = %d\n", num, i, num * i);
//
//2. "throws가 뭐더라. Exception은 뭐더라."
//→ 판단: (맞음)
//→ 설명: throws는 메서드가 예외를 직접 처리하지 않고, 이 메서드를 호출한 곳으로 예외 처리 책임을 넘기는 키워드입니다.
// public void getNumber(String str) throws Exception에서,
// getNumber() 안에서 예외가 발생하면 이 메서드는 try-catch 없이 바로 예외를 던지고,
// 호출한 main()에서 try-catch로 잡아 처리해야 합니다.
// Exception은 자바의 예외 클래스로, 개발자가 처리 가능한 오류 상황을 의미합니다.
// 실무에서는 throws를 사용해 예외 처리를 상위 레이어로 위임하는 패턴이 매우 일반적입니다.
// 특히 서비스 계층에서 DAO 계층의 예외를 받아 비즈니스 로직에서 처리하는 구조에서 자주 씁니다.
//→ 관련 코드: public void getNumber(String str) throws Exception
//
//3. "문제가 생기면 Exception으로 넘긴다. 이 코드에서는 없어도 상관은 없다."
//→ 판단: (맞음)
//→ 설명: 이 주석은 정확한 이해입니다.
// substring()이나 parseInt()는 잘못된 입력 시 예외를 발생시킬 수 있는 메서드이지만,
// 이 코드에서는 getNumber() 메서드 내부에 try-catch가 없기 때문에,
// throws Exception을 선언해 호출자(main)에게 예외 처리를 맡깁니다.
// "없어도 상관은 없다"는 말은, RuntimeException 계열 예외(예: NumberFormatException)는
// throws 선언 없이도 자동으로 호출자에게 전파되기 때문입니다.
// 하지만 명시적으로 throws를 붙이면 "이 메서드는 예외를 던질 수 있다"는 의도를 분명히 전달할 수 있습니다.
//→ 관련 코드: public void getNumber(String str) throws Exception
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• System.out.printf(format, args) - 포맷 문자열을 사용해 지정된 형식으로 출력
//└ 어원: print + formatted(형식화된)
//• %d - 10진수 정수(decimal integer)를 출력하는 포맷 지정자
//└ 어원: d는 decimal의 약자
//• %s - 문자열(String)을 출력하는 포맷 지정자
//• %f - 부동소수점 숫자(float)를 출력하는 포맷 지정자
//• %n 또는 \n - 줄바꿈(newline)
//• throws - 메서드 선언부에 붙어 예외 처리를 호출자에게 위임
//└ 어원: throw(던지다)의 3인칭 단수형, "이 메서드는 예외를 던진다"
//• Integer.parseInt(str) - 문자열을 int 타입으로 변환, 실패 시 NumberFormatException 발생
//• substring(start, end) - 문자열의 일부를 잘라내는 메서드
//• e.printStackTrace() - 예외 발생 위치와 호출 스택을 콘솔에 출력 (디버깅용)
//• Scanner.close() - Scanner가 사용한 자원을 해제, 프로그램 종료 전 권장
//
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//• main에서 te.gugudan(s)를 직접 호출할 때는 try-catch가 없습니다.
//- 만약 사용자가 "abc" 같은 문자를 입력하면 parseInt()에서 NumberFormatException이 발생하고,
//  프로그램이 비정상 종료됩니다.
//• te.getNumber(s)는 try-catch로 감싸져 있어, 예외 발생 시에도 프로그램이 계속 실행됩니다.
//• substring(0, 1)은 입력 문자열의 첫 번째 글자만 추출합니다.
//- 만약 빈 문자열("")을 입력하면 StringIndexOutOfBoundsException이 발생할 수 있습니다.
//
//============================================
//막혔던 부분
//============================================
//• "d가 데시멀? %가 타입? %d가 그래서 뭐인 거지"
//→ 검색어: "Java printf 포맷 지정자", "printf %d 의미", "System.out.printf 사용법"
//
//• "throws가 뭐더라. Exception은 뭐더라."
//→ 검색어: "Java throws 키워드", "throws vs try-catch 차이", "예외 전가 방법"
