//#
package chapter19;

public class Day19_08_Thread_Runnable implements Runnable{

	public static void main(String[] args) {
		//일반 실행
		System.out.println("메인 메서드 시작!");
		Day19_08_Thread_Runnable t1 = new Day19_08_Thread_Runnable();
		Thread mThread = new Thread(t1); //t1객체를 스레드로 변환
		mThread.start();
		
		
		try {
			mThread.join();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		System.out.println("메인스레드 종료!");
		
		
	}
//============================================
	@Override
	public void run() {
		System.out.println("run() 메서드 실행");
		first(); // 메서드 호출
	}
	
	private void first() {
		System.out.println("first() 메서드 실행");
		second();
	}//first
	
	private void second() {
		System.out.println("second() 메서드 실행");
	}//second
	

}
//============================================
//코드 리뷰 및 분석 리포트
//파일: Day19_08_Thread_Runnable.java
//주제: Runnable과 join()으로 쓰레드 완료 대기
//작성일: 2026-01-15
//============================================
//
//[코드 핵심 개념 - join()으로 쓰레드 실행 순서 제어]
//→ mThread.join()을 호출해서 main 쓰레드가 mThread가 끝날 때까지 기다리도록 만듭니다.
//→ 이전 코드(Day19_07)와 달리 join() 덕분에 "메인스레드 종료!"가 반드시 마지막에 출력됩니다.
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• join() - 해당 쓰레드가 종료될 때까지 현재 쓰레드(main)를 대기시키는 메서드
//└ 어원: join(합류하다) = 쓰레드가 끝나고 메인에 합류할 때까지 기다림
//• 실행 순서 보장 - join() 덕분에 mThread의 run() → first() → second()가 모두 끝난 후에 "메인스레드 종료!" 출력
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//• join()이 없으면 main 쓰레드와 mThread가 동시 실행되어 "메인스레드 종료!"가 먼저 나올 수 있지만, 
//join()을 쓰면 main이 mThread를 기다리므로 실행 순서가 보장됩니다.
//• 실무에서는 여러 쓰레드의 작업이 모두 끝난 후 결과를 취합할 때 join()을 씁니다.
//└ 검색어: "java thread join example", "java thread execution order control"

