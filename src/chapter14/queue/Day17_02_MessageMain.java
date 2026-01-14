//#poll #offer #element
package chapter14.queue;

import java.util.LinkedList;
import java.util.Queue;

public class Day17_02_MessageMain {

	public static void main(String[] args) {

		Queue<Day17_02_Message> messageQueue = new LinkedList<Day17_02_Message>();
		
		Day17_02_Message lee = new Day17_02_Message("sendMail", "이호준");
		messageQueue.offer(lee);
		messageQueue.offer(new Day17_02_Message("sendSNS", "김지영"));
		messageQueue.offer(new Day17_02_Message("sendKaKaotalk", "김민주"));
		
		while(!messageQueue.isEmpty()) {
			Day17_02_Message message = messageQueue.poll(); //출력 Queue -> 선입선출POPI
			
			switch (message.command) {
			case "sendMail": {
				System.out.println(message.to + "님에게 메일을 보냈습니다.");
				break;
			} case "sendSNS": {
				System.out.println(message.to + "님에게 SNS를 보냈습니다.");
				break;
			} case "sendKaKaotalk": {
				System.out.println(message.to + "님에게 카카오톡을 보냈습니다.");
				break;
			}
			default:
			}//switch
			
			
		}//while
		
	}//main

}
// 뭐야 Queue를 LinkedList로 받네. 나는 Queue로 받을 줄.
// 검색과 업데이트가 많을 때 Queue가 적합하다.
// stack은 push, queue는 offer
// stack은 pop, queue는 poll
// stack에서 peak 역할을 하는 건 queue엔 없나?
// switch문에 message.command 같은 걸 넣어도 되는구나. 저런 걸 뭐라고 하지?
// 근데 equals가 없어도 switch문이 되네.

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day17_02_MessageMain.java
//주제: Queue 인터페이스 활용과 메시지 처리 시스템
//작성일: 2026년 1월 13일
//============================================
//
//[코드 핵심 개념 - Queue 인터페이스와 다형성]
//→ Queue 인터페이스를 LinkedList로 구현하여 메시지 처리 시스템을 설계했습니다.
//→ offer/poll 메서드를 사용해 FIFO 방식으로 메시지를 처리하고, switch문으로 명령을 분기했습니다.
//
//1. "뭐야 Queue를 LinkedList로 받네. 나는 Queue로 받을 줄."
//→ 판단: (거칠지만 맞음)
//→ 설명: Queue는 인터페이스이므로 직접 객체를 생성할 수 없습니다.
//       Queue 인터페이스를 구현한 클래스(LinkedList, ArrayDeque, PriorityQueue 등)를 사용해야 합니다.
//       코드의 Queue<...> messageQueue = new LinkedList<...>()는
//       "인터페이스 타입으로 선언하고, 구현체로 생성한다"는 다형성(Polymorphism) 원칙입니다.
//       실무에서는 왼쪽(선언부)을 인터페이스로, 오른쪽(생성부)을 구현체로 작성하는 것이 표준입니다.
//       이렇게 하면 나중에 LinkedList를 ArrayDeque로 교체해도 다른 코드 수정이 최소화됩니다.
//→ 관련 코드: Queue<Day17_02_Message> messageQueue = new LinkedList<...>()
//
//2. "검색과 업데이트가 많을 때 Queue가 적합하다."
//→ 판단: (틀림/오해)
//→ 설명: Queue는 검색이나 업데이트에 적합한 자료구조가 아닙니다.
//       
//       [오류 원인]
//       Queue의 핵심은 "순서 보장 + FIFO 처리"입니다.
//       검색(특정 요소 찾기)이나 업데이트(중간 요소 수정)는 Queue의 설계 목적이 아닙니다.
//       
//       [올바른 멘탈 모델]
//       - Queue: 작업 대기열, 메시지 처리, BFS 알고리즘 등 순차 처리가 필요할 때
//       - Map: 키-값 기반 검색과 업데이트가 많을 때 (O(1) 성능)
//       - List: 인덱스 기반 검색이 필요할 때
//       
//       [실무 사례]
//       프린터 작업 대기열은 Queue를 사용합니다. 먼저 요청된 문서가 먼저 인쇄되어야 하기 때문입니다.
//       만약 중간에 특정 문서를 찾아서 수정하거나 우선순위를 바꾸려면 PriorityQueue나 별도 관리 구조가 필요합니다.
//→ 관련 코드: Queue 자료구조 선택
//
//3. "stack은 push, queue는 offer"
//→ 판단: (맞음)
//→ 설명: Stack은 push(삽입), Queue는 offer(삽입)를 사용합니다.
//       offer는 add와 비슷하지만, 용량 제한이 있는 큐에서 실패 시 false를 반환하고 예외를 던지지 않습니다.
//       실무에서는 offer/poll 조합을 선호합니다. 안전한 예외 처리가 가능하기 때문입니다.
//→ 관련 코드: messageQueue.offer(...)
//
//4. "stack은 pop, queue는 poll"
//→ 판단: (맞음)
//→ 설명: Stack은 pop(제거+반환), Queue는 poll(제거+반환)을 사용합니다.
//       poll은 큐가 비어있으면 null을 반환하고, remove는 예외를 던집니다.
//       실무에서는 poll + null 체크 패턴이 더 안전합니다.
//→ 관련 코드: messageQueue.poll()
//
//5. "stack에서 peak 역할을 하는 건 queue엔 없나?"
//→ 판단: (틀림/오해)
//→ 설명: Queue에도 peek() 메서드가 있습니다. 스펠링은 peak가 아니라 peek입니다.
//       
//       [개념 정리]
//       - peek(): 큐의 맨 앞 요소를 제거하지 않고 조회만 합니다. 비어있으면 null 반환.
//       - element(): peek과 동일하지만 비어있으면 NoSuchElementException 발생.
//       
//       [실무 사례]
//       작업 큐에서 "다음 처리할 작업이 뭔지 확인만 하고 아직 처리하지 않을 때" peek()을 사용합니다.
//       예: 작업 우선순위를 확인해서 조건에 맞으면 poll()로 꺼내고, 아니면 그냥 두기.
//→ 관련 코드: Queue.peek() 메서드
//
//6. "switch문에 message.command 같은 걸 넣어도 되는구나. 저런 걸 뭐라고 하지?"
//→ 판단: (맞음)
//→ 설명: switch문의 괄호 안에는 변수나 표현식을 넣을 수 있습니다.
//       message.command는 "객체의 필드에 접근하는 표현식"입니다.
//       switch는 Java 7부터 String 타입을 지원하므로 문자열 비교가 가능합니다.
//       실무에서는 이 패턴을 명령 분기 처리에 자주 사용합니다.
//       하지만 더 현대적인 설계는 Strategy 패턴이나 Command 패턴을 사용해 switch를 제거하는 것입니다.
//→ 관련 코드: switch(message.command)
//
//7. "근데 equals가 없어도 switch문이 되네."
//→ 판단: (거칠지만 맞음)
//→ 설명: switch문은 내부적으로 자동으로 equals()를 사용합니다.
//       정확히는 String의 경우 switch문이 컴파일 시점에 hashCode()와 equals()를 조합한 형태로 변환됩니다.
//       개발자가 직접 equals()를 호출할 필요가 없습니다.
//       하지만 커스텀 객체(예: Day17_02_Message 자체)는 switch문에 넣을 수 없습니다.
//       switch는 int, char, byte, short, enum, String만 지원합니다.
//→ 관련 코드: case "sendMail"
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• Queue 인터페이스 - FIFO 방식의 자료구조를 정의한 인터페이스
//└ 구현체: LinkedList, ArrayDeque, PriorityQueue 등
//• LinkedList - 노드 기반 자료구조로 Queue와 List 인터페이스를 모두 구현
//└ 장점: 양 끝 삽입/삭제 O(1), 단점: 인덱스 접근 O(n)
//• offer(E e) - 큐에 요소 삽입, 실패 시 false 반환 (예외 없음)
//└ 비교: add(E e)는 실패 시 예외 발생
//• poll() - 큐 앞 요소 제거+반환, 비어있으면 null 반환
//└ 비교: remove()는 비어있으면 NoSuchElementException 발생
//• peek() - 큐 앞 요소 조회만 (제거 안 함), 비어있으면 null 반환
//└ 어원: peek = 살짝 들여다보다
//• isEmpty() - 큐가 비어있는지 확인 (boolean 반환)
//• while(!queue.isEmpty()) - 큐가 빌 때까지 반복 처리하는 전형적인 패턴
//• 다형성(Polymorphism) - 인터페이스 타입으로 선언, 구현체로 생성하는 객체지향 원칙
//└ 실무: 유연한 코드 설계, 구현체 교체 용이
//============================================
//보충 개념
//============================================
//• LinkedList vs ArrayDeque
//실무에서는 단순 Queue 용도라면 ArrayDeque가 더 빠릅니다.
//- ArrayDeque: 배열 기반, 캐시 효율 높음, null 불가
//- LinkedList: 노드 기반, 메모리 오버헤드 있음, null 가능
//Java 공식 문서도 "일반적인 Queue는 ArrayDeque 권장"이라고 명시합니다.
//
//• switch문의 현대적 대안 (실무 패턴)
//현재 코드는 명령이 추가될 때마다 switch문 수정이 필요합니다.
//실무에서는 Map<String, Command> 구조나 Strategy 패턴으로 개선합니다.
//예시:
//Map<String, Consumer<String>> commands = Map.of(
//    "sendMail", to -> System.out.println(to + "님에게 메일..."),
//    "sendSNS", to -> System.out.println(to + "님에게 SNS...")
//);
//commands.get(message.command).accept(message.to);
//
//• Queue의 실무 활용 사례
//- 메시지 큐 시스템 (Kafka, RabbitMQ)
//- 작업 스케줄러 (ThreadPoolExecutor의 내부 작업 큐)
//- BFS 알고리즘 (그래프 탐색)
//- 프린터 스풀러, 네트워크 패킷 버퍼
//============================================
//막혔던 부분
//============================================
//• Queue 인터페이스와 LinkedList 구현체의 관계
//→ 검색어: "Java 인터페이스 구현체 차이", "다형성 polymorphism 예제", "Queue LinkedList 관계"
//
//• Queue의 적합한 사용 시점
//→ 검색어: "Queue 언제 사용", "자료구조 선택 기준", "Queue vs List vs Map 차이"
//
//• peek 메서드 존재 여부
//→ 검색어: "Java Queue peek 메서드", "peek vs poll 차이"
//
//• switch문 String 사용과 equals 관계
//→ 검색어: "Java switch String 내부 동작", "switch문 지원 타입"
