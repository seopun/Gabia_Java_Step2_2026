//#Stack
package chapter14.stack;

import java.util.ArrayList;

class MyStack {

	// 멤버변수
	private ArrayList<String> arrayStack = new ArrayList<String>();

	// 메서드
	public void push(String data) {
		arrayStack.add(data);
	}// push

	public String pop() {
		int len = arrayStack.size();

		// 예외 처리
		if (len == 0) {
			System.out.println("스택이 비었습니다.");
			return null;
		}

		return (arrayStack.remove(len - 1));
	}// pop

	@Override
	public String toString() {
		return arrayStack.toString();
	}

}

public class Day16_02_StackTest_02 {

	public static void main(String[] args) {

		MyStack stack = new MyStack();
		stack.push("A");
		stack.push("B");
		stack.push("C");

		// ArrayList
		System.out.println(stack); // toString을 하지 않은 채로 stack을 호출하면 해시태그만 보인다

		// pop()
		System.out.println(stack.pop());
		System.out.println(stack.toString());
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		
		// 출력 데이터 모두 삭제되어 자료 없음
		System.out.println(stack.toString());
	}// main

}// class
//stack을 메서드화해서 쓰는 법도 있다는 건가.
//pop은 뭐야. 그리고 len -1에서 -1이 하는 역할은 뭐야

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day16_02_StackTest_02.java
//주제: ArrayList로 커스텀 Stack 구현
//작성일: 2026년 1월 12일
//============================================
//
//[코드 핵심 개념 - 자료구조 직접 구현]
//→ Java의 기본 Stack 클래스를 사용하는 대신, ArrayList를 활용해 Stack을 직접 구현합니다.
//→ 이는 Stack의 내부 동작 원리를 이해하기 위한 학습용 코드입니다.
//
//1. "stack을 메서드화해서 쓰는 법도 있다는 건가."
//→ 판단: (거칠지만 맞음)
//→ 설명: "메서드화"라는 표현보다는 "클래스로 직접 구현"이 정확합니다.
// 이 코드는 Java에서 제공하는 Stack 클래스를 쓰지 않고, ArrayList를 이용해 Stack 기능을 직접 만든 것입니다.
// 
// 비교:
// • java.util.Stack 사용: Stack<String> st = new Stack<>(); st.push("A");
// • 직접 구현(현재 코드): MyStack stack = new MyStack(); stack.push("A");
// 
// 둘 다 동일하게 동작하지만, 직접 구현하면 Stack의 내부 동작(ArrayList를 어떻게 활용하는지)을 배울 수 있습니다.
//→ 실무 활용: 실무에서는 java.util.Stack이나 Deque를 사용하지만,
// 면접이나 코딩테스트에서 "Stack을 직접 구현해보세요"라는 문제가 자주 나옵니다.
// 이 코드는 그런 문제를 푸는 방법을 보여줍니다.
//→ 관련 코드: class MyStack { ... }
//
//2. "pop은 뭐야."
//→ 판단: (이전에 설명했지만 재확인 필요)
//→ 설명: pop()은 Stack에서 맨 위(마지막) 요소를 제거하고 그 값을 반환하는 메서드입니다.
// 
// 코드 동작 순서:
// 1) int len = arrayStack.size(); → 현재 리스트 크기 확인 (예: 3개면 len=3)
// 2) if (len == 0) → 비어있으면 null 반환 (언더플로우 방지)
// 3) return arrayStack.remove(len - 1); → 마지막 요소 제거하고 반환
// 
// 예시:
// stack.push("A"); // [A]
// stack.push("B"); // [A, B]
// stack.push("C"); // [A, B, C]
// stack.pop();     // "C" 반환, 남은 스택: [A, B]
// stack.pop();     // "B" 반환, 남은 스택: [A]
//→ 관련 코드: public String pop() { ... return arrayStack.remove(len - 1); }
//
//3. "그리고 len -1에서 -1이 하는 역할은 뭐야"
//→ 판단: (질문/학습 필요)
//→ 설명: ArrayList의 인덱스는 0부터 시작하기 때문에, 마지막 요소의 인덱스는 (크기 - 1)입니다.
// 
// 구체적 예시:
// ArrayList에 ["A", "B", "C"] 3개가 들어있을 때
// • arrayStack.size() → 3 (총 개수)
// • 인덱스 0 → "A"
// • 인덱스 1 → "B"
// • 인덱스 2 → "C" ← 마지막 요소
// 
// 따라서 마지막 요소를 제거하려면 arrayStack.remove(2)를 호출해야 하고,
// 이는 arrayStack.remove(size() - 1) = arrayStack.remove(3 - 1)입니다.
// 
// 만약 -1을 빼지 않고 arrayStack.remove(len)을 하면?
// → IndexOutOfBoundsException 발생!
// (인덱스 3은 존재하지 않으므로)
//→ 올바른 멘탈 모델:
// 크기(size) = 요소 개수 (1부터 센 값)
// 인덱스(index) = 위치 번호 (0부터 센 값)
// 마지막 인덱스 = 크기 - 1
//→ 실무 오류 사례: len-1을 빼먹고 remove(len)을 호출하면 프로그램이 바로 죽습니다.
// 이는 초보자가 가장 흔히 하는 실수 중 하나입니다.
//→ 관련 코드: return arrayStack.remove(len - 1);
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• ArrayList.size() - 리스트에 저장된 요소의 개수 반환
//• ArrayList.add(E element) - 리스트 맨 뒤에 요소 추가
//• ArrayList.remove(int index) - 지정한 인덱스의 요소를 제거하고 반환
//• toString() - 객체를 문자열로 표현, System.out.println()에서 자동 호출됨
//└ 오버라이드하지 않으면 "클래스명@해시코드" 형태로 출력됨
//• @Override - 부모 클래스나 인터페이스의 메서드를 재정의할 때 사용하는 어노테이션
//• 인덱스(index) - 배열이나 리스트에서 요소의 위치를 나타내는 번호 (0부터 시작)
//└ index: 라틴어 'indicare'(가리키다)에서 유래
//
//============================================
//코드 상세 분석
//============================================
//• private ArrayList<String> arrayStack
//→ Stack의 데이터를 실제로 저장하는 내부 리스트
//→ private으로 선언하여 외부에서 직접 접근 불가 (캡슐화)
//
//• public void push(String data)
//→ ArrayList의 add()를 호출하여 맨 뒤에 추가
//→ Stack의 "맨 위"는 ArrayList의 "맨 뒤"와 같음
//
//• public String pop()
//→ len == 0 체크로 언더플로우 방지 (좋은 방어 코드!)
//→ arrayStack.remove(len - 1)로 마지막 요소 제거 및 반환
//
//• @Override public String toString()
//→ ArrayList의 toString()을 그대로 반환
//→ [A, B, C] 형태로 출력됨
//→ 오버라이드하지 않으면 "MyStack@15db9742" 같은 해시코드 출력
//
//============================================
//코드 개선 제안
//============================================
//1. peek() 메서드 추가
// pop()은 제거하지만, peek()는 확인만 하도록
// ```java
// public String peek() {
//     int len = arrayStack.size();
//     if (len == 0) return null;
//     return arrayStack.get(len - 1);
// }
// ```
//
//2. empty() 메서드 추가
// 스택이 비어있는지 확인
// ```java
// public boolean empty() {
//     return arrayStack.isEmpty();
// }
// ```
//
//3. 예외 처리 개선
// 현재: null 반환
// 개선: throw new EmptyStackException(); (표준 방식)
//
//4. 제네릭 타입 적용
// 현재: String만 저장 가능
// 개선: class MyStack<E> { ... } 로 모든 타입 지원
//
//============================================
//Java 기본 Stack vs 직접 구현 비교
//============================================
//• java.util.Stack 사용 시:
//- 장점: 검증된 코드, 다양한 메서드 제공 (peek, search 등)
//- 단점: Vector를 상속받아서 성능상 비효율적 (레거시 코드)
//
//• 직접 구현(MyStack) 시:
//- 장점: 내부 동작 이해, 필요한 기능만 구현, ArrayList 기반으로 효율적
//- 단점: 직접 만들어야 함, 버그 가능성
//
//• 실무 권장:
//- Deque<String> stack = new ArrayDeque<>();
//- push(), pop(), peek() 모두 지원하며 가장 빠름
//
//============================================
//인덱스와 크기의 관계
//============================================
//[A, B, C] 리스트가 있을 때:
//
//인덱스:    0    1    2
//요소:     "A"  "B"  "C"
//크기(size): 3
//마지막 인덱스: 2 (= size - 1)
//
//핵심 공식:
//• 첫 인덱스 = 0
//• 마지막 인덱스 = size() - 1
//• 유효한 인덱스 범위 = 0 ~ (size() - 1)
//
//============================================
//막혔던 부분
//============================================
//• pop 메서드의 동작 방식을 모름
//→ 검색어: "Java pop method 설명", "stack remove last element"
//
//• len-1에서 -1의 역할을 모름
//→ 검색어: "ArrayList 인덱스 범위", "Java 배열 마지막 요소 인덱스", "size vs index 차이"
