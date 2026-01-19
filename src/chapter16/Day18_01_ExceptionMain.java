//#try-catch
package chapter16;

public class Day18_01_ExceptionMain {
	public static void main(String[] args) {
		
		String[] sarr = {"soldesk", "developer", "course"};
		
		for(int i=0;i<sarr.length;i++) {
			
			try {
				System.out.println(sarr[i]);
			} catch (Exception e) {
				System.out.println("예외 발생");
				System.out.println(e.getMessage());
			}//try
		}
		
		
	}
}
// Exception이 뭐지
// 이게 트라이캐치구나. try catch 안 배웠을 때는 예외처리 어떻게 하더라?

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day18_01_ExceptionMain.java
//주제: try-catch 블록을 이용한 예외 처리
//작성일: 2026년 1월 14일
//============================================
//
//[코드 핵심 개념 - try-catch를 이용한 예외 처리]
//→ Exception은 프로그램 실행 중 발생할 수 있는 예외 상황을 나타내는 클래스입니다.
//→ try-catch는 예외가 발생할 가능성이 있는 코드를 감싸서, 예외 발생 시 프로그램이 중단되지 않고 catch 블록으로 제어 흐름을 이동시킵니다.
//
//1. "Exception이 뭐지"
//→ 판단: (맞음)
//→ 설명: Exception은 개발자가 예측하고 처리할 수 있는 수준의 오류를 의미합니다.
// 자바의 모든 예외 클래스는 java.lang.Exception을 상속받으며, 
// 예외가 발생하면 Exception 객체가 생성되어 JVM에 전달됩니다.
// Exception은 크게 Checked Exception(컴파일 시점에 처리 강제)과 
// Unchecked Exception(RuntimeException 계열, 처리 선택)으로 나뉩니다.
// Error는 시스템 레벨의 심각한 문제(메모리 부족 등)이고, 
// Exception은 개발자가 코드로 복구 가능한 문제입니다.
// 실무에서는 catch (Exception e)처럼 최상위 Exception을 잡기보다는 
// 구체적인 예외(ArrayIndexOutOfBoundsException 등)를 잡는 것이 권장됩니다.
//→ 관련 코드: catch (Exception e)
//
//2. "이게 트라이캐치구나. try catch 안 배웠을 때는 예외처리 어떻게 하더라?"
//→ 판단: (맞음)
//→ 설명: try-catch를 배우기 전에는 예외 처리를 하지 않았거나, 
// if문으로 미리 조건을 검사해서 예외 상황을 회피했을 것입니다.
// 예: if (i < sarr.length) { ... } 같은 방어 코드
// 하지만 if문은 예외를 '예방'하는 것이고, try-catch는 예외가 '발생한 후' 처리하는 것입니다.
// try-catch가 없으면 예외 발생 시 프로그램이 즉시 비정상 종료되며, 
// 콘솔에 "Exception in thread 'main'..." 같은 에러 메시지가 출력됩니다.
// 실무에서는 파일 입출력, 네트워크 통신, DB 연결 등 외부 자원을 다룰 때 
// try-catch가 필수적으로 사용됩니다.
//→ 관련 코드: try { ... } catch (Exception e) { ... }
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• Exception - 프로그램 실행 중 발생 가능한 예외를 표현하는 클래스
//└ 어원: exception은 "예외, 예외적인 상황"
//• try - 예외가 발생할 가능성이 있는 코드를 감싸는 블록
//• catch - try 블록에서 예외가 발생했을 때 실행되는 블록
//└ 어원: catch는 "잡다", 예외를 잡아서 처리한다는 의미
//• getMessage() - Exception 객체에서 예외 메시지를 문자열로 반환
//└ 예외가 왜 발생했는지 간단한 설명을 제공
//• printStackTrace() - 예외 발생 위치와 호출 스택을 출력 (디버깅용)
//• throws - 메서드 선언부에서 예외를 호출한 쪽으로 던지는 키워드
//• throw - 강제로 예외를 발생시키는 키워드
//
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//• 이 코드에서는 sarr.length가 3이고, 배열 범위를 벗어나지 않으므로 
//실제로는 예외가 발생하지 않습니다.
//• 만약 i<4로 바꾸면 ArrayIndexOutOfBoundsException이 발생하고, 
//catch 블록이 실행됩니다.
//• e.getMessage()는 예외에 대한 간단한 메시지를 반환하지만, 
//이 예제에서는 예외가 발생하지 않으므로 실행되지 않습니다.
//
//============================================
//막혔던 부분
//============================================
//• "Exception이 뭐지"
//→ 검색어: "Java Exception 개념", "예외 처리란", "Exception vs Error 차이"
//
//• "이게 트라이캐치구나. try catch 안 배웠을 때는 예외처리 어떻게 하더라?"
//→ 검색어: "Java try catch 사용법", "예외 처리 if문 차이", "예외 처리 안 하면"
