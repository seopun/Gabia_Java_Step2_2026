//#
package chapter14.treeset;

import java.util.Set;
import java.util.TreeSet;

public class Day17_01_TreeSetMain {

	public static void main(String[] args) {

		Set<String> treeSet = new TreeSet<String>();

		// 요소 추가
		treeSet.add("Orange");
		treeSet.add("Banana");
		treeSet.add("Apple");

		// 중복이 허용되지 않음
		treeSet.add("Apple");

		System.out.println("treeSet: " + treeSet);

		if (treeSet.contains("Banana")) {
			System.out.println("Banana is in the treeSet");
		}

		// 요소 삭제
		treeSet.remove("Orange");
		System.out.println("After remove: " + treeSet);

	}

}
// Set 계열. Set의 특징이 중복이 없다는 거던가?
// set은 명령어 add를 공용으로 쓰는데, 왜 queue랑 stack은 명령어가 다른 거야.
// TreeSet이랑 SortedSet이 같은 건가?
// TreeSet은 자동정렬이라고 들었는데, 그래서 Apple(A)부터 시작하나?
// Set<Stirng>이랑 Set<Integer>는 toString이 따로 필요없지만, 다른 걸 넣으면 toString 필요
// toString만 있으면 되나?

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day17_01_TreeSetMain.java
//주제: TreeSet 자동 정렬과 중복 제거
//작성일: 2026년 1월 13일
//============================================
//
//[코드 핵심 개념 - Set의 중복 제거와 TreeSet의 자동 정렬]
//→ Set 인터페이스의 핵심 특징인 중복 불가를 학습했습니다.
//→ TreeSet은 요소를 자동으로 정렬하여 저장하는 Set 구현체입니다.
//
//1. "Set 계열. Set의 특징이 중복이 없다는 거던가?"
//→ 판단: (맞음)
//→ 설명: Set의 가장 핵심적인 특징은 중복을 허용하지 않는다는 것입니다.
//       같은 값을 여러 번 add해도 Set에는 하나만 저장됩니다.
//       코드에서 "Apple"을 두 번 추가했지만 최종 출력에는 한 번만 나타납니다.
//       실무에서는 중복 제거가 필요한 상황(예: 사용자 ID 목록, 방문한 URL 추적)에 Set을 사용합니다.
//→ 관련 코드: treeSet.add("Apple") 중복 호출
//
//2. "set은 명령어 add를 공용으로 쓰는데, 왜 queue랑 stack은 명령어가 다른 거야."
//→ 판단: (거칠지만 맞음)
//→ 설명: 자료구조마다 의미를 명확히 하기 위해 메서드 이름이 다릅니다.
//       
//       [이름이 다른 이유]
//       - Set: 순서 개념이 없으므로 단순히 "추가한다"는 의미로 add() 사용
//       - List: 순서가 있지만 위치 제약이 없으므로 add() 사용
//       - Stack: "위에 쌓는다"는 의미가 명확하므로 push() 사용
//       - Queue: "대기열에 넣는다"는 의미로 offer() 사용 (예외 처리 방식도 다름)
//       
//       실제로 Queue도 add() 메서드를 제공하지만, offer()가 더 안전합니다.
//       add()는 실패 시 예외를 던지고, offer()는 false를 반환합니다.
//       
//       [실무 관점]
//       메서드 이름은 자료구조의 사용 목적을 드러내는 역할도 합니다.
//       push/pop을 보면 "스택을 쓰는구나", offer/poll을 보면 "큐를 쓰는구나"라고 즉시 알 수 있습니다.
//→ 관련 코드: treeSet.add() vs Stack의 push() vs Queue의 offer()
//
//3. "TreeSet이랑 SortedSet이 같은 건가?"
//→ 판단: (거칠지만 맞음)
//→ 설명: TreeSet은 SortedSet 인터페이스를 구현한 구현체입니다.
//       
//       [정확한 관계]
//       - SortedSet: 정렬된 Set을 정의하는 인터페이스 (추상)
//       - TreeSet: SortedSet을 실제로 구현한 클래스 (구체)
//       
//       TreeSet은 내부적으로 Red-Black Tree(레드-블랙 트리)라는 자료구조를 사용해
//       요소를 자동으로 정렬된 상태로 유지합니다.
//       
//       [실무에서]
//       SortedSet을 확장한 NavigableSet 인터페이스도 있으며, TreeSet은 이것도 구현합니다.
//       first(), last(), ceiling(), floor() 같은 추가 메서드를 제공합니다.
//→ 관련 코드: Set<String> treeSet = new TreeSet<String>()
//
//4. "TreeSet은 자동정렬이라고 들었는데, 그래서 Apple(A)부터 시작하나?"
//→ 판단: (맞음)
//→ 설명: TreeSet은 요소를 추가할 때마다 자동으로 정렬합니다.
//       Orange, Banana, Apple 순서로 추가했지만
//       내부적으로 알파벳 순서(사전순)로 정렬되어 [Apple, Banana, Orange]로 출력됩니다.
//       
//       [정렬 기준]
//       - String은 사전순(Lexicographic order)
//       - Integer는 오름차순
//       - 커스텀 객체는 Comparable 구현 또는 Comparator 제공 필요
//       
//       [실무 주의사항]
//       TreeSet은 정렬을 유지하기 위해 요소를 비교합니다.
//       null을 추가하면 NullPointerException이 발생합니다. (HashSet은 null 1개 허용)
//       커스텀 객체를 넣으려면 반드시 Comparable을 구현하거나 Comparator를 제공해야 합니다.
//→ 관련 코드: System.out.println("treeSet: " + treeSet) 출력 결과
//
//5. "Set<String>이랑 Set<Integer>는 toString이 따로 필요없지만, 다른 걸 넣으면 toString 필요"
//→ 판단: (거칠지만 맞음)
//→ 설명: 정확히는 "Set 자체의 toString()은 항상 있지만, 커스텀 객체는 의미있는 출력을 위해 toString() 오버라이드가 필요하다"입니다.
//       
//       [동작 원리]
//       Set.toString()은 내부 요소들의 toString()을 호출해서 [요소1, 요소2, ...] 형식으로 만듭니다.
//       - String, Integer 같은 기본 타입은 이미 toString()이 잘 구현되어 있습니다.
//       - 커스텀 객체(예: Day17_02_Message)는 toString()을 오버라이드하지 않으면
//         "클래스명@해시코드" 형태로 출력되어 내용 확인이 불가능합니다.
//       
//       [실무 예시]
//       Set<Person> persons = new TreeSet<>();
//       persons.add(new Person("홍길동", 30));
//       System.out.println(persons); 
//       // toString() 없으면: [Person@15db9742]
//       // toString() 있으면: [Person{name='홍길동', age=30}]
//→ 관련 코드: System.out.println("treeSet: " + treeSet)
//
//6. "toString만 있으면 되나?"
//→ 판단: (틀림/오해)
//→ 설명: TreeSet에 커스텀 객체를 넣으려면 toString() 외에도 추가 구현이 필요합니다.
//       
//       [오류 원인]
//       TreeSet은 요소를 정렬하기 위해 비교 연산을 수행합니다.
//       toString()은 단순히 "출력용"이고, 정렬과는 무관합니다.
//       
//       [올바른 멘탈 모델]
//       TreeSet에 커스텀 객체를 넣으려면:
//       (1) Comparable 인터페이스를 구현하고 compareTo() 메서드 작성
//       또는
//       (2) TreeSet 생성 시 Comparator를 제공
//       
//       둘 다 없으면 ClassCastException이 발생합니다.
//       
//       [실무 오류 사례]
//       class Person {
//           String name;
//           int age;
//           @Override
//           public String toString() { return name; } // toString만 있음
//       }
//       
//       Set<Person> set = new TreeSet<>();
//       set.add(new Person("김철수", 25)); 
//       // 런타임 에러: ClassCastException: Person cannot be cast to Comparable
//       
//       올바른 구현:
//       class Person implements Comparable<Person> {
//           String name;
//           int age;
//           @Override
//           public int compareTo(Person o) {
//               return this.name.compareTo(o.name); // 이름 기준 정렬
//           }
//           @Override
//           public String toString() { return name; }
//       }
//→ 관련 코드: TreeSet 정렬 메커니즘
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• Set 인터페이스 - 중복을 허용하지 않는 컬렉션
//└ 구현체: HashSet (무순서, 빠름), TreeSet (정렬, 느림), LinkedHashSet (삽입 순서 유지)
//• TreeSet - Red-Black Tree 기반으로 정렬된 상태를 유지하는 Set
//└ 시간복잡도: add, remove, contains 모두 O(log n)
//• add(E e) - Set에 요소 추가, 중복이면 false 반환 (예외 없음)
//• contains(Object o) - 해당 요소가 Set에 있는지 확인
//• remove(Object o) - 해당 요소를 제거, 성공하면 true 반환
//• SortedSet 인터페이스 - 정렬된 Set을 정의하는 인터페이스
//└ 추가 메서드: first(), last(), headSet(), tailSet()
//• Comparable 인터페이스 - 객체의 자연 순서를 정의
//└ compareTo(T o) 메서드 구현 필요
//• Comparator 인터페이스 - 외부에서 정렬 기준을 정의
//└ compare(T o1, T o2) 메서드 구현 필요
//• Red-Black Tree - 자가 균형 이진 탐색 트리
//└ TreeSet의 내부 구조, O(log n) 성능 보장
//============================================
//보충 개념
//============================================
//• Set 구현체 비교 (실무 선택 기준)
//- HashSet: 순서 불필요, 성능 중요 (O(1) 평균)
//- TreeSet: 정렬된 순서 필요, 범위 검색 필요 (O(log n))
//- LinkedHashSet: 삽입 순서 유지 필요 (O(1) 평균)
//
//• TreeSet의 정렬 기준 설정
//(1) 자연 순서 사용:
//    Set<String> set = new TreeSet<>(); // String은 사전순
//
//(2) Comparator 사용:
//    Set<String> set = new TreeSet<>(Comparator.reverseOrder()); // 역순
//
//(3) 커스텀 객체:
//    Set<Person> set = new TreeSet<>((p1, p2) -> p1.age - p2.age); // 나이순
//
//• Collection 계층 구조와 add 메서드
//Collection (인터페이스)
//├─ List: add() 제공 (순서 있음)
//├─ Set: add() 제공 (중복 없음)
//└─ Queue: add(), offer() 모두 제공 (FIFO)
//
//Stack은 Collection을 직접 상속하지 않고 Vector를 상속 (레거시 클래스)
//그래서 push/pop 같은 독자적 메서드를 사용합니다.
//
//• TreeSet 사용 시 주의사항
//(1) null 불가: NullPointerException 발생
//(2) 비교 불가 객체: ClassCastException 발생
//(3) equals/hashCode 일관성: TreeSet은 compareTo()로 동등성을 판단
//    compareTo()가 0을 반환하면 같은 요소로 간주 (equals() 결과와 무관)
//============================================
//막혔던 부분
//============================================
//• Set, Queue, Stack의 메서드 이름 차이
//→ 검색어: "Java Collection add push offer 차이", "자료구조 메서드 네이밍 규칙"
//
//• TreeSet과 SortedSet 관계
//→ 검색어: "TreeSet SortedSet NavigableSet 차이", "자바 Set 인터페이스 계층"
//
//• TreeSet에 커스텀 객체 넣기
//→ 검색어: "Java Comparable Comparator 차이", "TreeSet custom object ClassCastException", "compareTo 구현 방법"
