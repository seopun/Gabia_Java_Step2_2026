//#
package chapter19;

public class Day19_01_Thread extends Thread {

	@Override
	public void run() {

		// 프로세스가 독립적으로 실행
		for (int i = 0; i < 10; i++) {
			System.out.println((i + 1) + "번째 스레드 실행");
		}
		
	}

}
