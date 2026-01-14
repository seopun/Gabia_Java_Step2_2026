//#Queue #for-each
package chapter14.queue;

import java.util.ArrayList;

public class Day17_01_MyQueue {
	
	ArrayList<String> list = new ArrayList<String>();

	public void enQueue(String data) {
		list.add(data);
	}
	
	public String deQueue() { //출력값이 있어야 하므로 String
		int len = list.size();
		
		//예외처리 - 이것도 없으면 에러나나?
		if(len == 0 ) {
			System.out.println("큐가 비어 있습니다.");
			return null;
		}
		return(list.remove(0));
		
		}//deQueue

	@Override
	public String toString() {
		return list.toString();
	}// 그냥 객체를 반환하면 되는 거였구나. 제길. 생각을 못 했네
	

	

	
	
}
// 아, 젠장. size였다.
// remove(0)에서 0이 의미하는 바는 인덱스번호 0인가.

//Multiple markers at this line
//- Type mismatch: cannot convert from element type String to int
//- Can only iterate over an array or an instance of java.lang.Iterable
// 뭐라는 거야. for(int i:list.size())로 deQueue 내에서 객체(list) 반환이 가능할 줄 알았는데


//============================================
//코드 리뷰 및 분석 리포트
//파일: Day17_01_MyQueue.java
//주제: Queue 자료구조 구현 (ArrayList 기반, 예외처리 포함)
//작성일: 2026년 1월 13일
//============================================
//
//[코드 핵심 개념 - Queue 구현과 예외 처리]
//→ ArrayList를 활용한 Queue 자료구조를 구현하고, 빈 큐에 대한 예외 처리를 추가했습니다.
//→ toString() 오버라이드를 통해 객체 상태를 가독성 있게 출력하는 방법을 학습하셨습니다.
//
//1. "출력값이 있어야 하므로 String"
//→ 판단: (맞음)
//→ 설명: deQueue는 제거된 요소를 반환해야 하므로 반환 타입이 필요합니다.
//       void로 선언하면 제거된 값을 확인할 수 없어 실무에서 사용성이 떨어집니다.
//       큐가 비어있을 때 null을 반환하는 방식은 Java Collections의 poll() 메서드와 동일한 설계입니다.
//→ 관련 코드: deQueue 메서드 시그니처
//
//2. "예외처리 - 이것도 없으면 에러나나?"
//→ 판단: (맞음)
//→ 설명: 예외 처리가 없으면 빈 리스트에서 remove(0) 호출 시 IndexOutOfBoundsException이 발생합니다.
//       실무에서는 이런 방어 코드가 필수입니다. 두 가지 방식이 있습니다:
//       (1) null 반환 (현재 코드 - poll() 방식)
//       (2) 예외 던지기 (remove() 방식: NoSuchElementException)
//       현재 방식은 호출부에서 null 체크를 해야 하므로, 실무에서는 Optional<String> 반환도 고려합니다.
//→ 관련 코드: deQueue 내 if(len == 0) 분기
//
//3. "아, 젠장. size였다."
//→ 판단: (맞음)
//→ 설명: length()는 String/배열에서 사용하고, size()는 Collection(List, Set, Map 등)에서 사용합니다.
//       실무에서 자주 혼동하는 부분이며, 컴파일 에러로 바로 확인 가능합니다.
//       암기 팁: 배열/문자열은 length, 컬렉션은 size() 메서드입니다.
//→ 관련 코드: int len = list.size()
//
//4. "remove(0)에서 0이 의미하는 바는 인덱스번호 0인가."
//→ 판단: (맞음)
//→ 설명: ArrayList.remove(int index)는 해당 인덱스의 요소를 제거하고 반환합니다.
//       인덱스 0은 리스트의 첫 번째 요소이므로 Queue의 front 역할을 합니다.
//       주의: ArrayList는 remove(0) 시 나머지 요소들을 한 칸씩 앞으로 이동시켜 O(n) 시간이 걸립니다.
//       실무에서 대용량 큐는 LinkedList나 ArrayDeque를 사용하는 이유가 바로 이것입니다.
//→ 관련 코드: list.remove(0)
//
//5. "그냥 객체를 반환하면 되는 거였구나. 제길. 생각을 못 했네"
//→ 판단: (거칠지만 맞음)
//→ 설명: "객체를 반환"이라는 표현은 약간 부정확합니다. 정확히는 "내부 ArrayList의 toString() 결과를 반환"입니다.
//       list.toString()은 String 타입을 반환하므로, MyQueue의 toString()도 그 문자열을 그대로 전달합니다.
//       실무에서는 이렇게 내부 구조를 위임(delegation)하는 패턴이 자주 사용됩니다.
//       만약 list 자체를 반환(return list)하면 ArrayList 객체가 반환되어 캡슐화가 깨집니다.
//→ 관련 코드: return list.toString()
//
//6. "Multiple markers at this line - Type mismatch: cannot convert from element type String to int"
//→ 판단: (틀림/오해)
//→ 설명: for(int i : list.size())는 문법적으로 완전히 잘못되었습니다. 오류 원인을 분석하겠습니다.
//       
//       [오류 원인]
//       - for-each 문법(int i : 무언가)에서 콜론(:) 뒤에는 배열 또는 Iterable 객체가 와야 합니다.
//       - list.size()는 int 타입(숫자 하나)을 반환하므로 반복 불가능합니다.
//       
//       [올바른 멘탈 모델]
//       (1) 인덱스 기반 반복: for(int i = 0; i < list.size(); i++)
//       (2) for-each 반복: for(String item : list)
//       
//       [실무 오류 사례]
//       초보자가 "리스트의 크기만큼 반복"을 표현하려다 for(int i : list.size())로 작성하는 실수가 매우 흔합니다.
//       이는 for-each 문법과 일반 for 문법을 혼동한 것입니다.
//       for-each는 "컬렉션의 각 요소를 순회"할 때만 사용 가능합니다.
//→ 관련 코드: deQueue 메서드 내 반복문 시도
//
//7. "for(int i:list.size())로 deQueue 내에서 객체(list) 반환이 가능할 줄 알았는데"
//→ 판단: (틀림/오해)
//→ 설명: 여기에는 두 가지 개념 혼동이 있습니다.
//       
//       [오해 1: 반복문과 반환의 관계]
//       deQueue의 목적은 "첫 번째 요소 하나를 제거하고 반환"하는 것입니다.
//       반복문은 여러 요소를 순회할 때 사용하므로, deQueue에서는 필요하지 않습니다.
//       단순히 return list.remove(0) 한 줄이면 충분합니다.
//       
//       [오해 2: "객체(list) 반환"]
//       만약 list 전체를 반환하면 Queue의 캡슐화가 깨집니다.
//       외부에서 list를 직접 조작할 수 있게 되어 Queue의 FIFO 규칙을 위반할 수 있습니다.
//       
//       [실무 버그 사례]
//       public ArrayList<String> getList() { return list; } 처럼 내부 리스트를 그대로 반환하면
//       외부에서 queue.getList().clear() 같은 호출로 큐 상태를 망가뜨릴 수 있습니다.
//       방어적 복사(return new ArrayList<>(list)) 또는 불변 컬렉션 반환이 필요합니다.
//→ 관련 코드: deQueue 메서드 설계
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• size() - 컬렉션의 요소 개수를 반환 (Collection 인터페이스 메서드)
//└ 비교: 배열은 length 필드, String은 length() 메서드 사용
//• remove(int index) - 해당 인덱스의 요소를 제거하고 반환
//└ 시간복잡도: ArrayList는 O(n), LinkedList 앞쪽은 O(1)
//• toString() - 객체를 문자열로 변환하여 반환 (Object 클래스 메서드)
//└ ArrayList의 toString()은 [요소1, 요소2, ...] 형식 반환
//• IndexOutOfBoundsException - 잘못된 인덱스 접근 시 발생하는 런타임 예외
//└ 실무: 배열/리스트 접근 전 항상 범위 검증 필요
//• for-each 문법 - for(타입 변수 : 배열/Iterable) 형태로 요소 순회
//└ 어원: enhanced for loop, 향상된 for문
//• 캡슐화(Encapsulation) - 내부 구현을 숨기고 외부 접근을 제한하는 객체지향 원칙
//└ 실무: private 필드 + public 메서드로 내부 상태 보호
//============================================
//막혔던 부분
//============================================
//• for(int i : list.size()) 문법 오류
//→ 검색어: "Java for each syntax", "enhanced for loop iterable", "자바 for문 반복 차이"
//
//• deQueue에서 반복문으로 객체 반환 시도
//→ 검색어: "Java 메서드 반환값 개념", "return statement multiple values", "자바 컬렉션 반환 캡슐화"
//
//• size vs length 혼동
//→ 검색어: "Java size vs length difference", "자바 배열 컬렉션 크기 차이"
