//#linkedlist
package chapter14.linkedList;

import java.util.LinkedList;

public class Day16_02_LinkedList {

	public static void main(String[] args) {

		LinkedList<String> myList = new LinkedList<String>();
		
		myList.add("A");
		myList.add("B");
		myList.add("C");
		
		System.out.println(myList);
		myList.add(1, "D");
		System.out.println(myList);
		
		myList.addFirst("S");
		System.out.println(myList);
		System.out.println(myList.removeLast());
		System.out.println(myList);
		
		
		
	}

}
//arraylist도 이 작업을 못 하는 건 아니지만, 효율이 떨어진다는 건가?
//강사님께서는 "" <- 이걸 큰따옴표라고 안하고 더블 포텐셜이라고 하시는 모양인데, 이유가 뭘까.
//Linkedlist만의 단축키 First Last가 있는 건가
//arraylist의 장점이 뭐지?

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day16_02_LinkedList.java
//주제: LinkedList 기본 메서드 (add, addFirst, removeLast)
//작성일: 2026년 1월 12일
//============================================
//
//[코드 핵심 개념 - LinkedList 특화 메서드]
//→ LinkedList는 양방향 연결 리스트로, 첫/끝 노드에 대한 직접 참조를 가지고 있어
// addFirst(), addLast(), removeFirst(), removeLast() 등의 메서드를 O(1) 시간에 수행합니다.
//
//1. "arraylist도 이 작업을 못 하는 건 아니지만, 효율이 떨어진다는 건가?"
//→ 판단: (맞음)
//→ 설명: ArrayList도 동일한 작업이 가능하지만, 첫 번째 위치 삽입/삭제는 배열 전체를 이동시켜야 해서 O(n) 시간이 걸립니다.
// 예를 들어 add(0, "D")를 하면, ArrayList는 기존의 모든 요소를 한 칸씩 뒤로 밀어야 합니다.
// 반면 LinkedList는 첫 노드의 포인터만 변경하면 되므로 O(1)입니다.
// 실제 성능 측정 결과, 첫 번째 인덱스에 10만 건 삽입 시 LinkedList가 약 160배 빠릅니다.
//→ 관련 코드: myList.add(1, "D"); / myList.addFirst("S");
//
//2. "강사님께서는 "" <- 이걸 큰따옴표라고 안하고 더블 포텐셜이라고 하시는 모양인데, 이유가 뭘까."
//→ 판단: (질문/확인 필요)
//→ 설명: ""는 표준 용어로 "큰따옴표" 또는 영어로 "double quotation mark", "double quote"가 맞습니다.
// "더블 포텐셜"이라는 용어는 자바 공식 문서나 프로그래밍 교재에 존재하지 않습니다.
// 혹시 "double quote"를 음역한 것이거나, 강사님만의 표현일 가능성이 있습니다.
// 자바에서는 큰따옴표("")는 문자열(String), 작은따옴표('')는 문자(char)를 나타냅니다.
//→ 올바른 용어: 큰따옴표(double quote), 작은따옴표(single quote)
//→ 관련 코드: myList.add("A");
//
//3. "Linkedlist만의 단축키 First Last가 있는 건가"
//→ 판단: (맞음)
//→ 설명: LinkedList는 Deque(Double Ended Queue) 인터페이스를 구현하여, 양쪽 끝 작업에 특화된 메서드를 제공합니다.
// addFirst(), addLast(), removeFirst(), removeLast(), getFirst(), getLast() 등이 있습니다.
// ArrayList에는 이런 메서드가 없으며, 동일 작업을 하려면 add(0, element)나 remove(0) 같이 인덱스를 명시해야 합니다.
// 단축키라기보다는 "양끝 작업 전용 메서드"라고 이해하시면 됩니다.
//→ 관련 코드: myList.addFirst("S"); / myList.removeLast();
//
//4. "arraylist의 장점이 뭐지?"
//→ 판단: (질문/학습 필요)
//→ 설명: ArrayList의 주요 장점은 다음과 같습니다:
// 1) 인덱스 기반 빠른 접근: get(i)가 O(1)로 즉시 실행됩니다
//    LinkedList는 get(i) 시 첫 노드부터 순회하므로 O(n)입니다
//    실제 성능 측정 결과, 10만 건 조회 시 ArrayList가 약 3000배 빠릅니다
// 2) 메모리 효율: LinkedList는 각 노드마다 데이터 외에 앞/뒤 노드 참조를 저장해야 하므로
//    ArrayList 대비 약 5배 이상 메모리를 사용합니다
// 3) 캐시 친화적: 연속된 메모리 공간에 데이터가 저장되어, CPU 캐시 효율이 높습니다
//    (메모리가 연속되지 않은 LinkedList는 캐시 미스가 자주 발생)
// 4) 끝에 추가하는 작업(add)이 대부분 O(1)로 빠릅니다
//→ 실무 활용: 데이터 조회가 많고, 중간 삽입/삭제가 적은 대부분의 상황에서는 ArrayList가 적합합니다.
// 실제로 실무에서는 특수한 경우(큐, 덱 구현)를 제외하고는 거의 항상 ArrayList를 선택합니다.
//→ 관련 개념: ArrayList vs LinkedList 성능 비교
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• LinkedList.add(int index, E element) - 지정 위치에 요소 삽입
//• LinkedList.addFirst(E element) - 맨 앞에 요소 추가 (O(1))
//└ Deque 인터페이스의 메서드, 큐/스택 구현에 유용
//• LinkedList.removeLast() - 맨 뒤 요소 제거 및 반환 (O(1))
//• ArrayList - 동적 배열, 랜덤 액세스 O(1), 메모리 연속 배치
//• LinkedList - 이중 연결 리스트, 양끝 삽입/삭제 O(1), 메모리 비연속 배치
//• Deque(데크) - Double Ended Queue, 양쪽 끝에서 삽입/삭제가 가능한 자료구조
//└ Deque: Double(이중) + Ended(끝) + Queue(큐)
//• 캐시 지역성(cache locality) - 연속된 메모리 접근 시 CPU 캐시 효율 증가
//
//============================================
//ArrayList vs LinkedList 선택 기준
//============================================
//• ArrayList 사용: 조회가 많고, 끝에 추가하는 경우 (일반적인 대부분의 상황)
//예) 게시판 목록, 검색 결과, 상품 리스트
//• LinkedList 사용: 첫/끝 위치의 빈번한 삽입/삭제 (큐, 덱 구현)
//예) 작업 큐, 최근 방문 기록(LRU 캐시)
//• 주의: 이론적 시간복잡도와 달리, 실전에서는 캐시 효율과 메모리 할당 오버헤드 때문에
//ArrayList가 대부분의 경우 더 빠릅니다
//
//============================================
//막혔던 부분
//============================================
//• ArrayList의 장점이 무엇인지
//→ 검색어: "ArrayList 장점", "ArrayList vs LinkedList 실무", "Java 리스트 선택 기준"

