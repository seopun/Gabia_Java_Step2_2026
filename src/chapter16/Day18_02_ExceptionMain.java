//#NumberFormatException #ArithmeticException
package chapter16;

public class Day18_02_ExceptionMain {

	public static void main(String[] args) {

		int var = 50;
		int data = 0;
		
		try {
			System.out.println(var/data);
		} catch (NumberFormatException | ArithmeticException nae) {
			System.out.println("0이 아닌 숫자로만 입력하세요");
		} catch (Exception e) {
			System.out.println("예외 발생");
		}
		System.out.println("program end");
	}

}
// catch에 커스텀 문자를 넣을 수도 있음
// NumberFormatException은 뭐야 왜 이리 길어
// ArithmeticException는 또 뭐고

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day18_02_ExceptionMain.java
//주제: 다중 catch와 멀티 catch 블록 (| 연산자 활용)
//작성일: 2026년 1월 14일
//============================================
//
//[코드 핵심 개념 - 멀티 catch와 예외 처리 순서]
//→ catch 블록은 여러 개 작성할 수 있으며, 발생한 예외 타입과 일치하는 catch가 실행됩니다.
//→ | 연산자로 여러 예외를 한 catch 블록에서 동시에 처리할 수 있습니다(Java 7부터 지원).
//→ 이 코드는 0으로 나눗셈을 시도하므로 ArithmeticException이 발생합니다.
//
//1. "catch에 커스텀 문자를 넣을 수도 있음"
//→ 판단: (맞음)
//→ 설명: catch 블록 안에 System.out.println()으로 원하는 메시지를 자유롭게 작성할 수 있습니다.
// "0이 아닌 숫자로만 입력하세요"처럼 사용자에게 친절한 안내 문구를 넣는 것이 실무에서 권장됩니다.
// e.getMessage()는 시스템 기본 예외 메시지를 반환하지만, 
// 일반 사용자가 이해하기 어려울 수 있으므로 커스텀 메시지로 보완하는 것이 좋습니다.
//→ 관련 코드: System.out.println("0이 아닌 숫자로만 입력하세요");
//
//2. "NumberFormatException은 뭐야 왜 이리 길어"
//→ 판단: (맞음)
//→ 설명: NumberFormatException은 문자열을 숫자로 변환할 때 발생하는 예외입니다.
// 예를 들어 Integer.parseInt("abc")처럼 숫자가 아닌 문자열을 정수로 바꾸려 할 때 발생합니다.
// 자바 예외 클래스명은 관례적으로 "무엇이 잘못됐는지+Exception" 형태로 길게 작성되어 있습니다.
// 이 코드에서는 실제로 NumberFormatException이 발생하지 않지만, 
// 멀티 catch에 포함시킨 것은 확장성을 고려한 것으로 보입니다.
// 실무에서는 사용자 입력을 parseInt()로 변환할 때 자주 발생합니다.
//→ 관련 코드: catch (NumberFormatException | ArithmeticException nae)
//
//3. "ArithmeticException는 또 뭐고"
//→ 판단: (맞음)
//→ 설명: ArithmeticException은 산술 연산 중 오류가 발생할 때 던져지는 예외입니다.
// 대표적으로 정수를 0으로 나눌 때 발생합니다(실수는 0으로 나눠도 Infinity가 되어 예외 발생 안 함).
// 이 코드에서는 var/data 즉 50/0을 실행하려 하므로 ArithmeticException이 발생하고, 
// 첫 번째 catch 블록이 실행되어 "0이 아닌 숫자로만 입력하세요"가 출력됩니다.
// 실무에서는 나눗셈 전에 분모가 0인지 if문으로 체크하거나, try-catch로 예외를 잡아 처리합니다.
//→ 관련 코드: System.out.println(var/data); / catch (NumberFormatException | ArithmeticException nae)
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• ArithmeticException - 산술 연산 오류 시 발생 (예: 0으로 나누기)
//└ 어원: arithmetic(산술) + exception(예외)
//• NumberFormatException - 문자열을 숫자로 변환 실패 시 발생
//└ 어원: number format(숫자 형식) + exception(예외)
//• 멀티 catch (|) - 여러 예외를 한 catch 블록에서 처리 (Java 7+)
//└ 예: catch (ExceptionA | ExceptionB e)
//• catch 순서 - 구체적인 예외를 먼저, 포괄적인 예외(Exception)를 나중에 배치
//└ 순서가 바뀌면 컴파일 에러 발생 (unreachable code)
//• System.out.println() - 콘솔에 사용자 정의 메시지 출력
//
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//• 이 코드는 실행 시 ArithmeticException이 발생하므로 첫 번째 catch가 실행됩니다.
//• NumberFormatException은 이 코드에서는 발생하지 않지만, 
//나중에 사용자 입력을 parseInt()로 처리하는 로직이 추가될 경우를 대비한 것으로 보입니다.
//• catch (Exception e)는 위 catch들에서 잡히지 않은 모든 예외를 처리하는 안전망 역할입니다.
//• "program end"가 출력되므로, 예외가 발생해도 프로그램이 정상적으로 종료됩니다.
//
//============================================
//막혔던 부분
//============================================
//• "NumberFormatException은 뭐야 왜 이리 길어"
//→ 검색어: "Java NumberFormatException 예제", "parseInt 예외 처리", "문자열 숫자 변환 오류"
//
//• "ArithmeticException는 또 뭐고"
//→ 검색어: "Java ArithmeticException", "0으로 나누기 예외", "산술 연산 오류 처리"
//
//• "catch에 커스텀 문자를 넣을 수도 있음"
//→ 검색어: "Java catch 블록 메시지 출력", "예외 처리 사용자 정의 메시지"
