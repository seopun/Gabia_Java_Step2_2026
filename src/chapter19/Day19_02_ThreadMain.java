//#
package chapter19;

public class Day19_02_ThreadMain {

	public static void main(String[] args) {

		Day19_02_Thread t1 = new Day19_02_Thread(); // 0~9까지의 요소가 temp배열방에 생성
		
		t1.start(); // Thread1: 소요시간 10초
		
		try {
			Thread.sleep(11000); //11초
			System.out.println("프로그램이 종료됩니다.");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

}
//The method start() is undefined for the type Thread_02
//동시에 실행되기 때문에 11초는 Thread1이 끝나고 바로 1초 뒤에 나온다.

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day19_02_Thread.java / Day19_02_ThreadMain.java
//주제: Thread.sleep(), 쓰레드 지연 실행
//작성일: 2026-01-15
//============================================
//
//[코드 핵심 개념 - Thread.sleep()으로 실행 일시 정지]
//→ Thread.sleep(밀리초)로 쓰레드 실행을 일정 시간 멈추고, 
// 여러 쓰레드가 동시 실행될 때 실행 시점을 조절하는 예시입니다.
//→ main 쓰레드와 t1 쓰레드가 독립적으로 실행되므로, 
// t1이 10초 걸릴 때 main도 동시에 11초를 기다려서 총 11초 후 종료됩니다.
//
//1. "Thread.sleep?"
//→ 설명: Thread.sleep(밀리초)는 현재 쓰레드를 지정한 시간만큼 일시 정지시키는 static 메서드입니다.
// 1000밀리초 = 1초이므로, Thread.sleep(1000)은 1초 대기입니다.
// sleep 중에는 다른 쓰레드에게 CPU를 양보하고, 시간이 지나면 다시 실행됩니다.
// InterruptedException을 던지므로 try-catch로 감싸야 합니다.
//→ 관련 코드: Thread.sleep(1000)
//
//2. "The method start() is undefined for the type Thread_02"
//→ 설명: Day19_02_Thread가 Thread를 상속받지 않았거나, 
// 클래스명을 잘못 썼거나, 임포트가 안 되어 있을 때 나는 오류입니다.
// 코드를 보면 extends Thread가 있으므로, 
// 아마 파일명이나 클래스명이 Thread_02로 잘못 되어 있었을 가능성이 있습니다.
// Day19_02_Thread로 통일하면 해결됩니다.
//→ 관련 코드: public class Day19_02_Thread extends Thread
//
//3. "동시에 실행되기 때문에 11초는 Thread1이 끝나고 바로 1초 뒤에 나온다."
//→ 판단: 불완전
//→ 설명: 정확하게는 "t1과 main이 동시에 시작되므로, t1이 10초 걸리는 동안 main도 11초를 기다리고 있어서, 
// 전체 프로그램은 11초 후에 종료된다"입니다.
// "Thread1이 끝나고 1초 뒤"라는 표현은 순차적으로 들리는데, 
// 실제로는 t1(10초)과 main(11초)이 동시에 진행되므로 총 11초가 걸립니다.
// 만약 main이 sleep(5000)이었으면, t1은 아직 실행 중인데 main이 먼저 종료 메시지를 출력했을 겁니다.
//→ 관련 코드: t1.start() / Thread.sleep(11000)
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• Thread.sleep(long millis) - 현재 쓰레드를 밀리초만큼 일시 정지시키는 static 메서드. 1000밀리초 = 1초
//└ 어원: sleep = "잠자다" → 쓰레드를 일정 시간 재우는 것
//• InterruptedException - sleep 중에 다른 쓰레드가 깨우려 할 때 발생하는 예외. try-catch 필수
//• e.printStackTrace() - 예외 발생 시 에러 메시지와 호출 스택을 콘솔에 출력
//└ 어원: print(출력) + stack(쌓다) + trace(추적) → 에러 발생 경로를 출력
//• 향상된 for문 (for-each) - for(int i : temp) 형태로, 배열이나 컬렉션의 모든 요소를 순회
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//• Thread.sleep()은 static 메서드이므로 "현재 실행 중인 쓰레드"를 멈춥니다.
//t1.sleep(1000)이라고 써도 실제로는 현재 쓰레드(main 또는 t1)가 멈추므로, 
//Thread.sleep(1000)으로 쓰는 게 명확합니다.
//• sleep 중인 쓰레드는 CPU를 사용하지 않으므로, 
//여러 쓰레드가 번갈아가며 실행될 수 있습니다.
//• main 쓰레드가 종료되어도 다른 쓰레드(t1)가 실행 중이면 프로그램은 계속 돌아갑니다.
//단, 데몬 쓰레드는 예외입니다.
//└ 검색어: "java Thread.sleep usage", "java InterruptedException", 
//          "java thread 동시 실행 시간 계산", "java daemon thread"
