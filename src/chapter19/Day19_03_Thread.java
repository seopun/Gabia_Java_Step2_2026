//#
package chapter19;

class MyThread extends Thread{

	@Override
	public void run() {
		for (int i = 0; i < 5; i++) {
			System.out.println("Thread " + Thread.currentThread().getName()+": "+i);
			try {
				Thread.sleep(500); //0.5초
			} catch (Exception e) {
				e.printStackTrace();
			}//try
		}//for
	}
	
}

public class Day19_03_Thread {

	public static void main(String[] args) {
		
		MyThread thread1 = new MyThread();
		MyThread thread2 = new MyThread();
		
		thread1.start(); //Thread.currentThread().getName() -> Thread-0
		thread2.start(); //Thread.currentThread().getName() -> Thread-1
		
	}
}
//Thread.currentThread().getName()?
//동시에 실행이 되어도 충돌이 안 나는 건 동기화가 되기 때문.

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day19_03_Thread.java
//주제: 여러 쓰레드 동시 실행, Thread.currentThread().getName()
//작성일: 2026-01-15
//============================================
//
//[코드 핵심 개념 - 여러 쓰레드의 독립적 실행]
//→ 같은 클래스(MyThread)로 만든 두 개의 쓰레드 객체를 동시에 실행하여, 
// 각 쓰레드가 독립적으로 0~4까지 출력하는 예시입니다.
//→ Thread.currentThread().getName()으로 현재 실행 중인 쓰레드의 이름을 확인할 수 있습니다.
//
//1. "Thread.currentThread().getName()?"
//→ 설명: Thread.currentThread()는 현재 실행 중인 쓰레드 객체를 반환하는 static 메서드입니다.
// getName()은 쓰레드의 이름을 문자열로 반환합니다.
// 쓰레드 이름을 따로 지정하지 않으면 "Thread-0", "Thread-1" 같은 기본 이름이 자동으로 붙습니다.
// 실무에서는 디버깅이나 로깅할 때 "어느 쓰레드가 실행 중인지" 확인하려고 씁니다.
//→ 관련 코드: Thread.currentThread().getName()
//
//2. "동시에 실행이 되어도 충돌이 안 나는 건 동기화가 되기 때문."
//→ 판단: 틀림
//→ 설명: 이 코드에서 충돌이 안 나는 이유는 동기화 때문이 아니라, 
// 각 쓰레드가 독립적인 변수(지역변수 i)를 사용하기 때문입니다.
// 동기화(synchronized)는 여러 쓰레드가 "같은 자원(공유 변수, 객체)"을 동시에 접근할 때 충돌을 막기 위한 장치입니다.
// 여기서는 thread1과 thread2가 각자의 run() 메서드 안에서 각자의 i를 쓰므로, 
// 서로 간섭할 일이 없어서 충돌이 안 나는 겁니다.
// 만약 두 쓰레드가 같은 전역 변수를 동시에 수정하면 동기화 없이는 충돌이 발생합니다.
//→ 관련 코드: for (int i = 0; i < 5; i++) - 각 쓰레드의 지역 변수
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• Thread.currentThread() - 현재 실행 중인 쓰레드 객체를 반환하는 static 메서드
//└ 어원: current(현재의) + thread(쓰레드) → 지금 실행 중인 쓰레드
//• getName() - 쓰레드의 이름을 문자열로 반환. 기본 이름은 "Thread-0", "Thread-1" 형식
//└ 어원: get(가져오다) + name(이름)
//• setName(String name) - 쓰레드의 이름을 지정. thread1.setName("작업1") 같은 식으로 사용
//• 지역 변수 - 메서드 안에서 선언된 변수로, 각 쓰레드마다 독립적으로 존재
//• 동기화(Synchronization) - 여러 쓰레드가 공유 자원에 동시 접근할 때 충돌을 막는 기법. synchronized 키워드 사용
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//• 쓰레드 이름은 setName("이름")으로 직접 지정할 수 있습니다.
//thread1.setName("작업1")처럼 쓰면 출력할 때 "Thread 작업1: 0" 같은 형태로 나옵니다.
//• 지역 변수는 각 쓰레드의 스택 영역에 독립적으로 생성되므로 충돌이 안 나지만, 
//static 변수나 인스턴스 변수는 여러 쓰레드가 공유하므로 동기화가 필요합니다.
//• thread1.start()와 thread2.start()는 거의 동시에 시작되지만, 
//실제 실행 순서는 CPU 스케줄러가 결정하므로 출력 순서는 매번 달라질 수 있습니다.
//└ 검색어: "java Thread.currentThread", "java thread setName", 
//          "java synchronized keyword", "java thread 지역 변수 vs 공유 변수"
