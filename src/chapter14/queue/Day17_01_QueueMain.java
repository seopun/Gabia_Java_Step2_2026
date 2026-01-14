//2026.01.13. 첫 class
//#Queue #FIFO
package chapter14.queue;

public class Day17_01_QueueMain{

	public static void main(String[] args) {

		Day17_01_MyQueue queue = new Day17_01_MyQueue();
		
		queue.enQueue("A"); //추가메서드
		queue.enQueue("B");
		queue.enQueue("C");
		
		System.out.println(queue);
		
		
		System.out.println(queue.deQueue());
		System.out.println(queue.deQueue());
		System.out.println(queue.deQueue());

		
		System.out.println(queue);
		
	}

	
	
}
//1. MyQueue가 대문자로 시작함을 보고 MyQueue라는 클래스가 필요함을 파악함.
//2. MyQueue 내에서 ArrayList를 사용. 스트링을 넣는다.
//3. MyQueue 내에 enQueue, deQueue 메서드를 제작함.
//4. 나는 deQueue가 []까지 보여주는 메서드인 줄 알았는데, 그냥 지운 값만 보여주면 됐군
//생각해보니 [] 자체가 toString의 구조라면, toString이 없으면 [] 반환 자체가 불가능했나.

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day17_01_QueueMain.java
//주제: Queue 자료구조 구현 (ArrayList 기반)
//작성일: 2026년 1월 13일
//============================================
//
//[코드 핵심 개념 - Queue 자료구조와 FIFO]
//→ Queue는 FIFO(First In First Out) 방식으로 동작하는 자료구조입니다.
//→ ArrayList를 내부 저장소로 활용하여 enQueue(삽입), deQueue(제거) 동작을 구현하는 방식을 학습하셨습니다.
//
//1. "MyQueue가 대문자로 시작함을 보고 MyQueue라는 클래스가 필요함을 파악함."
//→ 판단: (맞음)
//→ 설명: 자바 네이밍 컨벤션에서 클래스명은 PascalCase(대문자 시작)를 사용합니다. 
//       변수/메서드는 camelCase, 상수는 UPPER_SNAKE_CASE를 사용하는 것이 표준입니다.
//       실무에서는 이 규칙을 지키지 않으면 코드 리뷰에서 수정 요청을 받게 됩니다.
//→ 관련 코드: Day17_01_MyQueue 클래스 선언
//
//2. "MyQueue 내에서 ArrayList를 사용. 스트링을 넣는다."
//→ 판단: (맞음)
//→ 설명: ArrayList는 동적 배열로, Queue의 내부 구조로 자주 사용됩니다.
//       String 타입을 제네릭으로 지정하여 타입 안정성을 확보하는 방식입니다.
//       실무에서는 ArrayList<String> 또는 LinkedList<String>를 상황에 따라 선택합니다.
//       (LinkedList는 앞쪽 삭제가 O(1)이지만, ArrayList는 remove(0) 시 O(n) 비용 발생)
//→ 관련 코드: MyQueue 내부 필드 선언
//
//3. "MyQueue 내에 enQueue, deQueue 메서드를 제작함."
//→ 판단: (맞음)
//→ 설명: enQueue는 큐의 뒤에 요소를 추가(add), deQueue는 큐의 앞에서 요소를 제거(remove)하는 동작입니다.
//       실무에서는 Java Collections의 Queue 인터페이스를 구현할 때 offer/poll 네이밍도 많이 사용됩니다.
//       (offer는 삽입 실패 시 false 반환, poll은 비어있을 때 null 반환)
//→ 관련 코드: enQueue, deQueue 메서드
//
//4. "나는 deQueue가 []까지 보여주는 메서드인 줄 알았는데, 그냥 지운 값만 보여주면 됐군"
//→ 판단: (맞음)
//→ 설명: deQueue의 역할은 '제거된 값을 반환'하는 것입니다. 큐의 현재 상태를 보여주는 것은 별도의 역할입니다.
//       실무에서도 메서드는 단일 책임 원칙(SRP)에 따라 하나의 명확한 동작만 수행해야 합니다.
//       값 제거 + 상태 출력을 동시에 하면 디버깅과 테스트가 어려워집니다.
//→ 관련 코드: deQueue 메서드
//
//5. "생각해보니 [] 자체가 toString의 구조라면, toString이 없으면 [] 반환 자체가 불가능했나."
//→ 판단: (거칠지만 맞음)
//→ 설명: []는 ArrayList의 toString() 메서드가 반환하는 형식입니다.
//       만약 MyQueue 클래스에 toString()을 오버라이드하지 않으면, 
//       Object 클래스의 기본 toString()이 호출되어 "Day17_01_MyQueue@해시코드" 형태로 출력됩니다.
//       MyQueue에서 toString()을 구현하고 내부 ArrayList의 toString()을 그대로 반환하면
//       [A, B, C] 같은 형식으로 출력됩니다. 이는 실무에서 디버깅 로그 출력 시 매우 유용합니다.
//→ 관련 코드: toString() 메서드 오버라이드
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• enQueue - 큐의 끝에 요소를 추가하는 메서드
//└ 어원: en(안으로) + Queue(대기열) = 대기열에 넣다
//• deQueue - 큐의 앞에서 요소를 제거하고 반환하는 메서드
//└ 어원: de(밖으로) + Queue(대기열) = 대기열에서 꺼내다
//• toString - 객체를 문자열로 표현하는 메서드 (Object 클래스에서 상속)
//└ 용도: 디버깅, 로깅 시 객체의 현재 상태를 사람이 읽을 수 있는 형식으로 변환
//• FIFO (First In First Out) - 먼저 들어간 것이 먼저 나오는 자료구조 원칙
//└ 실무 예시: 프린터 작업 대기열, 메시지 큐(Kafka, RabbitMQ), BFS 알고리즘
//============================================
//보충 개념
//============================================
//• ArrayList vs LinkedList for Queue
//- ArrayList: 인덱스 접근 빠름(O(1)), 앞쪽 삭제 느림(O(n))
//- LinkedList: 앞/뒤 삽입삭제 빠름(O(1)), 중간 인덱스 접근 느림(O(n))
//→ 실무에서 Queue 구현 시 LinkedList를 더 선호하는 이유가 바로 deQueue의 효율성 때문입니다.
//
//• Java Collections Framework의 Queue 인터페이스
//- add/offer: 요소 삽입 (offer는 용량 제한 시 false 반환)
//- remove/poll: 요소 제거 후 반환 (poll은 빈 큐일 때 null 반환)
//- element/peek: 제거 없이 조회 (peek은 빈 큐일 때 null 반환)
//→ 실무에서는 이 인터페이스를 구현하거나 ArrayDeque, LinkedList를 직접 사용합니다.
