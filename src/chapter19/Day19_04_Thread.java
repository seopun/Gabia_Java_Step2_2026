//#synchronized 
package chapter19;

class Counter {
	private int count = 0;

	// synchronized: 공유 자원에 대해 한 번에 하나의 스레드만 접근하게 함
	synchronized void increment() {
		count++;
	}

	public int getCount() {
		return count;
	}

}

public class Day19_04_Thread {

	public static void main(String[] args) {

		Counter counter = new Counter();

		Runnable task = () -> {
			for (int i = 0; i < 1000; i++) {
				counter.increment();
			}
		}; // Runnable

		Thread thread1 = new Thread(task);
		Thread thread2 = new Thread(task);

		// 동시 실행이 되어도 충돌이 없음
		thread1.start(); // Runnable task
		thread2.start();

		try {
			thread1.join(); // thread1이 끝날 때까지 기다림
			thread2.join();

		} catch (Exception e) {
			e.printStackTrace();
		}

		System.out.println(counter.getCount());
	}// main

}
//synchronized?
//매개변수가 없는 상태에서의 람다?
//Runnable task = ... };//Runnable은 왜 ;가 필요하지?
//counter.getCount()라는 것도 있군. 뭐지 이게?
//join() 기다려. -> join이 없으니 값이 2000이 안 나오고 랜덤으로 나오더라.
//synchronized가 없어도 답이 랜덤으로 나옴.
//흠. 이해가 안 되는군. 결국 Runnable의 역할은 뭐인 거지? counter.increment();는 또 뭐고

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day19_04_Thread.java
//주제: synchronized, Runnable, join(), 공유 자원 동기화
//작성일: 2026-01-15
//============================================
//
//[코드 핵심 개념 - 공유 자원 동기화와 쓰레드 대기]
//→ 두 쓰레드가 같은 Counter 객체를 공유하면서 count를 동시에 증가시킬 때, 
// synchronized로 충돌을 막고, join()으로 쓰레드 완료를 기다리는 패턴입니다.
//→ Runnable 인터페이스로 작업을 정의하고, Thread 객체로 실행하는 방식을 보여줍니다.
//
//1. "synchronized?"
//→ 설명: synchronized는 메서드나 블록에 붙여서 "한 번에 하나의 쓰레드만 접근"하도록 만드는 키워드입니다.
// 여러 쓰레드가 같은 객체의 synchronized 메서드를 동시에 호출하면, 
// 하나가 끝날 때까지 다른 쓰레드는 대기합니다.
// synchronized가 없으면 thread1과 thread2가 동시에 count++을 실행해서 값이 꼬입니다.
//→ 관련 코드: synchronized void increment()
//
//2. "매개변수가 없는 상태에서의 람다?"
//→ 설명: 람다식은 매개변수가 없어도 됩니다.
// Runnable의 run()은 매개변수가 없고 void를 리턴하므로, () -> { ... } 형태로 씁니다.
// 괄호()는 "매개변수 없음"을 표시하는 겁니다.
//→ 관련 코드: Runnable task = () -> { ... }
//
//3. "Runnable task = ... };//Runnable은 왜 ;가 필요하지?"
//→ 설명: 람다식은 "식(expression)"이므로 문장 끝에 세미콜론이 필요합니다.
// { ... }는 람다의 바디이고, 전체는 변수 선언문이므로 ;로 끝나야 합니다.
// 일반 메서드 정의와 다르게, 람다는 변수에 할당되는 값이라서 세미콜론이 붙습니다.
//→ 관련 코드: Runnable task = () -> { ... };
//
//4. "counter.getCount()라는 것도 있군. 뭐지 이게?"
//→ 설명: getCount()는 Counter 객체의 private 변수 count 값을 읽어오는 getter 메서드입니다.
// count는 private이라서 외부에서 직접 접근 못 하므로, getCount()로 값을 가져옵니다.
// 실무에서는 이런 식으로 필드를 private으로 숨기고 getter/setter로 접근하는 게 일반적입니다.
//→ 관련 코드: public int getCount() { return count; }
//
//5. "join() 기다려. -> join이 없으니 값이 2000이 안 나오고 랜덤으로 나오더라."
//→ 판단: 맞음
//→ 설명: join()은 "해당 쓰레드가 끝날 때까지 현재 쓰레드(main)를 기다리게" 만드는 메서드입니다.
// thread1.join()을 호출하면 main은 thread1이 끝날 때까지 멈춥니다.
// join()이 없으면 main이 바로 counter.getCount()를 출력해서, 
// thread1과 thread2가 아직 작업 중인데 중간값이 출력됩니다.
//→ 관련 코드: thread1.join() / thread2.join()
//
//6. "synchronized가 없어도 답이 랜덤으로 나옴."
//→ 판단: 맞음
//→ 설명: synchronized가 없으면 thread1과 thread2가 동시에 count++을 실행할 때 "읽기-증가-쓰기" 과정이 겹쳐서 값이 꼬입니다.
// 예를 들어 count가 100일 때 두 쓰레드가 동시에 읽으면 둘 다 100을 읽고, 
// 각자 101로 만들어서 총 2번 증가했는데 결과는 101이 됩니다 (본래는 102여야 함).
// synchronized를 쓰면 한 쓰레드가 끝날 때까지 다른 쓰레드가 기다려서 정확히 2000이 나옵니다.
//→ 관련 코드: synchronized void increment()
//
//7. "흠. 이해가 안 되는군. 결국 Runnable의 역할은 뭐인 거지? counter.increment();는 또 뭐고"
//→ 설명: Runnable은 "쓰레드가 실행할 작업"을 정의하는 인터페이스입니다.
// run() 메서드 안에 "쓰레드가 할 일"을 씁니다.
// 여기서는 for문으로 1000번 counter.increment()를 호출하는 게 작업입니다.
// counter.increment()는 Counter 객체의 count를 1 증가시키는 메서드입니다.
// thread1과 thread2는 같은 counter 객체를 공유하므로, 
// 각자 1000번씩 증가시키면 총 2000이 되어야 하는데, synchronized가 없으면 충돌로 값이 꼬입니다.
//→ 관련 코드: Runnable task = () -> { for(...) counter.increment(); }
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• synchronized - 메서드/블록에 붙여서 한 번에 하나의 쓰레드만 접근하게 만드는 키워드. 공유 자원 보호용
//└ 어원: synchronize(동기화하다) = 여러 것을 같은 시간에 맞추다 → 쓰레드 접근 순서를 맞춤
//• Runnable - 쓰레드가 실행할 작업을 정의하는 함수형 인터페이스. run() 메서드 하나만 가짐
//└ 어원: runnable = "실행 가능한" → 실행할 수 있는 작업
//• Thread(Runnable target) - Runnable 객체를 받아서 쓰레드를 만드는 생성자
//• join() - 해당 쓰레드가 끝날 때까지 현재 쓰레드를 대기시키는 메서드. InterruptedException 발생 가능
//└ 어원: join(합류하다) = 쓰레드가 끝나고 main에 합류할 때까지 기다림
//• getter 메서드 - private 필드 값을 읽어오는 메서드. getXxx() 형태
//• 공유 자원 - 여러 쓰레드가 동시에 접근하는 변수나 객체. 동기화 없이는 충돌 발생
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//• Runnable과 Thread 차이:
//- extends Thread: 쓰레드 기능과 작업이 한 클래스에 합쳐짐. 다른 클래스를 상속받을 수 없음
//- implements Runnable: 작업만 정의하고 Thread 객체로 실행. 다른 클래스 상속 가능, 재사용성 높음
//• synchronized가 없으면 "race condition(경쟁 조건)"이 발생해서 값이 예측 불가능하게 됩니다.
//• join()이 없으면 main이 먼저 끝나버려서 쓰레드 작업 중간값이 출력됩니다.
//• Runnable은 함수형 인터페이스라서 람다식으로 간결하게 쓸 수 있습니다.
//└ 검색어: "java synchronized keyword", "java Runnable vs Thread", 
//          "java thread join method", "java race condition example"
