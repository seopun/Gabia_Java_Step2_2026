//#
package chapter19;

public class Day19_07_Thread_Runnable implements Runnable{

	public static void main(String[] args) {
		//일반 실행
		System.out.println("메인 메서드 시작!");
		Day19_07_Thread_Runnable t1 = new Day19_07_Thread_Runnable();
		t1.run();
		System.out.println("--------------------------------------");
		
		Thread mThread = new Thread(t1); //t1객체를 스레드로 변환
		mThread.start();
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
// 일반 객체도 스레드화 해서 돌릴 수 있다.
// run이 먼저 실행된 건가 start가 먼저 실행된 건가

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day19_07_Thread_Runnable.java
//주제: Runnable 구현, run() vs start() 실행 순서
//작성일: 2026-01-15
//============================================
//
//[코드 핵심 개념 - Runnable을 Thread로 변환하여 실행]
//→ Runnable 인터페이스를 구현한 객체를 Thread 생성자에 넣어서 쓰레드로 만드는 방식입니다.
//→ t1.run()을 직접 호출한 경우와 Thread로 감싸서 start()한 경우의 실행 순서 차이를 보여줍니다.
//
//1. "일반 객체도 스레드화 해서 돌릴 수 있다."
//→ 판단: 맞음
//→ 설명: Runnable을 구현한 일반 클래스는 Thread 생성자에 넣어서 쓰레드로 변환할 수 있습니다.
// new Thread(Runnable target) 형태로 Runnable 객체를 Thread로 감싸면, 
// 해당 객체의 run() 메서드가 독립적인 쓰레드에서 실행됩니다.
// 이 방식은 extends Thread보다 유연하고, 다른 클래스를 상속받을 수 있어서 실무에서 더 자주 씁니다.
//→ 관련 코드: Thread mThread = new Thread(t1);
//
//2. "run이 먼저 실행된 건가 start가 먼저 실행된 건가"
//→ 설명: 코드 실행 순서는 이렇습니다.
// 1. "메인 메서드 시작!" 출력
// 2. t1.run() 직접 호출 → run(), first(), second() 순차 실행 (main 쓰레드에서 실행)
// 3. "------" 출력
// 4. mThread.start() 호출 → 새 쓰레드 생성 후 run(), first(), second() 실행 (독립 쓰레드에서 실행)
// 5. "메인스레드 종료!" 출력 (main과 mThread가 동시 실행 중이므로 순서는 보장 안 됨)
// 
// 핵심은 t1.run()은 main 쓰레드에서 순차적으로 실행되고, 
// mThread.start()는 새 쓰레드에서 동시에 실행되므로 "메인스레드 종료!"가 먼저 나올 수 있다는 점입니다.
//→ 관련 코드: t1.run() / mThread.start()
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• implements Runnable - Runnable 인터페이스를 구현해서 쓰레드 작업을 정의하는 방식
//• Thread(Runnable target) - Runnable 객체를 받아서 Thread 객체로 변환하는 생성자
//• run() 직접 호출 - 새 쓰레드가 생성되지 않고, 현재 쓰레드(main)에서 일반 메서드처럼 실행됨
//• start() 호출 - 새 쓰레드를 생성하고 그 안에서 run()을 실행. 현재 쓰레드와 동시 실행
//• 메서드 체이닝 실행 - run() → first() → second() 순서로 메서드가 연쇄 호출됨
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//• t1.run()을 직접 호출하면 main 쓰레드에서 동기적으로 실행되므로, 
//run()이 끝날 때까지 다음 코드(구분선 출력)가 실행되지 않습니다.
//• mThread.start()는 새 쓰레드를 만들어서 비동기로 실행하므로, 
//"메인스레드 종료!"가 run() 메서드보다 먼저 출력될 수 있습니다.
//• Runnable 방식은 다른 클래스를 상속받을 수 있고, 
//같은 Runnable 객체를 여러 Thread에 넣어서 재사용할 수 있어서 extends Thread보다 유연합니다.
//└ 검색어: "java Runnable interface", "java Thread constructor Runnable", 
//          "java run vs start execution order"
