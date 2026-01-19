//#
package chapter19;

public class Day19_09_DaemonThread implements Runnable {

	static boolean autoSave = false;

	public static void main(String[] args) {

		Day19_09_DaemonThread dm = new Day19_09_DaemonThread(); // 일반 객체
		Thread t = new Thread(dm); // 일반 객체를 스레드로 변환 -> run()을 start()로 변경
		t.setDaemon(true); // 스레드를 데몬 스레드로 변환(메인이 종료되면 자동 종료)
		t.start(); // 데몬스레드 실행

		for (int i = 0; i < 15; i++) {
			// 메인스레드
			try {
				Thread.sleep(1000); // 1초
			} catch (Exception e) {
				e.printStackTrace();
			}

			System.out.println(i); // 메인
			if (i == 3) {
				autoSave = true;
			}

		} // for
	}

	// ------------------------------------

	@Override
	public void run() {
		while (true) {
			try {
				Thread.sleep(3000); // 3초
			} catch (Exception e) {
				e.printStackTrace();
			} // try

			if (autoSave) {
				System.out.println("자동 저장됩니다.");
			}

		} // while
	}// run

}
// static이 아니니까 일단 객체 생성
// setDaemon이 뭔데?
// 처음에만 '자동 저장됩니다'가 늦게 나옴? 어째서?

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day19_09_DaemonThread.java
//주제: Daemon Thread를 이용한 자동 저장 기능
//작성일: 2026-01-15
//============================================
//
//[코드 핵심 개념 - Daemon Thread로 백그라운드 작업 처리]
//→ setDaemon(true)를 호출해서 백그라운드에서 자동 저장을 처리하는 쓰레드를 만듭니다.
//→ main 쓰레드가 종료되면 데몬 쓰레드도 자동으로 종료됩니다.
//
//1. "static이 아니니까 일단 객체 생성"
//→ 판단: 맞음
//→ 설명: Day19_09_DaemonThread 클래스는 Runnable을 구현했지만 static이 아니므로 
// main에서 사용하려면 객체를 생성해야 합니다.
// 생성한 객체를 Thread 생성자에 넣어서 쓰레드로 변환합니다.
//→ 관련 코드: Day19_09_DaemonThread dm = new Day19_09_DaemonThread();
//
//2. "setDaemon이 뭔데?"
//→ 설명: setDaemon(true)는 해당 쓰레드를 데몬(보조) 쓰레드로 설정하는 메서드입니다
// 데몬 쓰레드는 백그라운드에서 보조 작업을 수행하며, 모든 일반(사용자) 쓰레드가 종료되면 
// JVM이 자동으로 프로그램을 종료시키면서 데몬 쓰레드도 강제 종료합니다
// 반드시 start() 호출 전에 setDaemon(true)를 호출해야 합니다
// 데몬 쓰레드를 설정하지 않으면 main이 끝나도 while(true)가 계속 실행되어 프로그램이 종료되지 않습니다
//→ 관련 코드: t.setDaemon(true);
//
//3. "처음에만 '자동 저장됩니다'가 늦게 나옴? 어째서?"
//→ 설명: 타이밍 차이 때문입니다.
// - main 쓰레드: 1초마다 숫자 출력 (0, 1, 2, 3, ...)
// - 데몬 쓰레드: 3초마다 autoSave 확인 후 출력
// 
// 실행 순서:
// t=0초: 데몬 쓰레드 시작 → 3초 대기 시작
// t=0~3초: main이 0, 1, 2, 3 출력 (i==3일 때 autoSave=true로 변경)
// t=3초: 데몬 쓰레드 첫 확인 → autoSave가 true → "자동 저장됩니다" 출력
// t=3~6초: main이 4, 5, 6 출력
// t=6초: 데몬 쓰레드 두 번째 확인 → "자동 저장됩니다" 출력
// 
// 처음에는 데몬 쓰레드가 3초 대기 중이므로 main의 숫자 출력이 먼저 나옵니다.
// i==3일 때 autoSave가 true로 바뀌고, 데몬 쓰레드가 첫 3초를 완료한 시점부터 
// "자동 저장됩니다"가 출력되기 시작합니다.
//→ 관련 코드: Thread.sleep(3000); / if (i == 3) { autoSave = true; }
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• setDaemon(true) - 쓰레드를 데몬(보조) 쓰레드로 변경. 반드시 start() 전에 호출
//• 데몬 쓰레드 - 백그라운드에서 보조 작업을 수행하는 낮은 우선순위 쓰레드
//• JVM 종료 조건 - 모든 일반(사용자) 쓰레드가 종료되면 데몬 쓰레드 여부와 관계없이 종료
//• static 변수 공유 - autoSave를 static으로 선언해서 main과 데몬 쓰레드가 같은 값을 공유
//• Thread.sleep(밀리초) - 지정한 시간 동안 쓰레드 실행을 일시 정지
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//• 데몬 쓰레드의 실무 사례: 가비지 컬렉터, 자동 저장, 백그라운드 모니터링, 로그 기록
//• 데몬 쓰레드는 while(true) 무한 루프를 돌려도 main이 끝나면 자동 종료되므로 안전합니다
//• setDaemon(true)를 start() 후에 호출하면 IllegalThreadStateException 발생
//• main 쓰레드는 사용자 쓰레드이므로, main이 종료되어야 프로그램이 종료됩니다
//└ 검색어: "java daemon thread setDaemon", "java daemon thread auto save example"
