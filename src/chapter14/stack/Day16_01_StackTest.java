//#Sack #pop #peek
package chapter14.stack;

import java.util.Stack;

public class Day16_01_StackTest {

	public static void main(String[] args) {

		Object obj;
		
		Stack<Object> st = new Stack<>();
		
		if(st.empty()) {
			for(int i=0; i<3; i++) {
				st.push(new String("Hi"+i));
				System.out.println("입력 " +i+"번째"+st.peek());
			}
		}//if
		
		//하나 출력
		System.out.println();
		System.out.println("현재 출력 데이터: "+st.pop());
		System.out.println("현재 Top의 위치(peek): "+st.peek());
		System.out.println();
		System.out.println("현재 출력 데이터: "+st.pop());
		System.out.println("현재 Top의 위치(peek): "+st.peek());
		System.out.println();
		st.push(new String("everybody")); 
		System.out.println("현재 Top의 위치(peek): "+st.peek());
		System.out.println();
		st.push(new String("Happy Day")); 
		System.out.println("현재 Top의 위치(peek): "+st.peek());
		
		
		
		
	}

}
//메모리의 스택이랑 구조가 같음. first in last out
//삽입, 삭제 할 게 많다 = linked list / 아니다 = array list / 순서가 정해져 있다 = stack
//인증키가 있어야만 로그인할 수 있다 -> stack
//근데 읽을 게 없으면 없는 걸 읾기 때문에 언더플로우가 생길 수 있음. 다 읽으면 관두도록 해야 함.
//peek는 뭐임? 넣는 게 push고 빼는 게 peek인가. pop은 또 뭐야?
//이걸 하는 이유 자체가 뭔지 모르겠고, stack을 어떻게 써야 할지 감이 안 잡히는데
//peek는 check라고 생각해라

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day16_01_StackTest.java
//주제: Stack 자료구조 기본 메서드 (push, pop, peek)
//작성일: 2026년 1월 12일
//============================================
//
//[코드 핵심 개념 - Stack(스택) 자료구조]
//→ Stack은 후입선출(LIFO, Last In First Out) 구조로, 마지막에 넣은 데이터가 먼저 나옵니다.
//→ 접시를 쌓듯이 데이터를 차곡차곡 쌓고, 위에서부터 꺼내는 방식입니다.
//
//1. "메모리의 스택이랑 구조가 같음. first in last out"
//→ 판단: (거칠지만 맞음)
//→ 설명: 구조는 맞지만 용어가 정확하지 않습니다.
// 올바른 용어는 LIFO(Last In First Out), 즉 "후입선출"입니다.
// "First In Last Out"도 같은 의미이지만, 업계 표준 용어는 LIFO입니다.
// 메모리의 스택 영역(지역변수, 메서드 호출 정보 저장)과 동일한 구조가 맞습니다.
// 함수를 호출하면 스택에 쌓이고, 함수가 종료되면 스택에서 제거되는 방식입니다.
//→ 관련 코드: Stack<Object> st = new Stack<>();
//
//2. "삽입, 삭제 할 게 많다 = linked list / 아니다 = array list / 순서가 정해져 있다 = stack"
//→ 판단: (틀림/오해)
//→ 설명: 이 구분은 정확하지 않습니다.
// • LinkedList vs ArrayList: 어디에 삽입/삭제하느냐가 중요 (첫/끝 → LinkedList, 중간 조회 많음 → ArrayList)
// • Stack: 삽입/삭제 순서가 "후입선출"이어야 할 때 사용
// Stack은 "순서가 정해져 있다"가 아니라 "가장 최근 것부터 처리해야 한다"가 핵심입니다.
//→ 올바른 멘탈 모델:
// Stack = 뒤로가기 버튼 (가장 최근 페이지부터 돌아감)
// Queue = 줄서기 (먼저 온 사람부터 처리)
// ArrayList = 책장 (페이지 번호로 바로 접근)
//→ 실무 오류 사례: "순서가 있으니 Stack을 쓰자"고 판단해서 사용하면, 중간 데이터 접근이 불가능해집니다.
// 예) 게시판 목록은 순서가 있지만 Stack이 아니라 ArrayList를 써야 합니다.
//→ 관련 개념: Stack vs Queue vs List 선택 기준
//
//3. "인증키가 있어야만 로그인할 수 있다 -> stack"
//→ 판단: (질문/확인 필요)
//→ 설명: 이 설명만으로는 왜 Stack을 써야 하는지 불명확합니다.
// Stack을 쓰는 이유는 "가장 최근 것부터 처리"해야 할 때입니다.
// 만약 "여러 인증 단계를 거쳐야 하고, 실패 시 역순으로 롤백"해야 한다면 Stack이 적합할 수 있습니다.
// 하지만 일반적인 로그인 인증은 단순 검증이므로 Stack이 필요 없습니다.
//→ 관련 개념: 인증키 관리
//
//4. "근데 읽을 게 없으면 없는 걸 읾기 때문에 언더플로우가 생길 수 있음. 다 읽으면 관두도록 해야 함."
//→ 판단: (맞음)
//→ 설명: 빈 Stack에서 pop()이나 peek()를 호출하면 EmptyStackException이 발생합니다.
// 이를 "스택 언더플로우(Stack Underflow)"라고 합니다.
// 따라서 pop() 전에 반드시 isEmpty()나 empty()로 확인해야 합니다.
// 코드에서 if(st.empty())로 체크한 것은 좋은 습관입니다.
//→ 실무 활용: 웹 브라우저의 뒤로가기 기능 구현 시, 히스토리가 비어있으면 뒤로가기 버튼을 비활성화합니다.
//→ 관련 코드: if(st.empty())
//
//5. "peek는 뭐임? 넣는 게 push고 빼는 게 peek인가. pop은 또 뭐야?"
//→ 판단: (질문/학습 필요)
//→ 설명: 세 메서드의 차이는 다음과 같습니다:
// • push(data): 데이터를 스택 맨 위에 추가
// • pop(): 스택 맨 위의 데이터를 제거하고 반환 (스택에서 사라짐)
// • peek(): 스택 맨 위의 데이터를 확인만 하고 반환 (스택에 그대로 남음)
// 
// 예시로 이해하면:
// 접시 더미가 [1, 2, 3] 순서로 쌓여있을 때 (3이 맨 위)
// • push(4) → [1, 2, 3, 4]로 변경
// • peek() → 4를 확인, 스택은 [1, 2, 3, 4] 그대로
// • pop() → 4를 반환, 스택은 [1, 2, 3]으로 변경
// 
// peek()를 여러 번 호출해도 스택은 변하지 않지만, pop()은 호출할 때마다 데이터가 사라집니다.
//→ 실무 활용: 
// - pop(): 작업 큐에서 다음 작업을 꺼내 처리
// - peek(): 다음에 처리할 작업이 무엇인지 미리 확인만
//→ 관련 코드: st.push("Hi"+i); / st.pop(); / st.peek();
//
//6. "이걸 하는 이유 자체가 뭔지 모르겠고, stack을 어떻게 써야 할지 감이 안 잡히는데"
//→ 판단: (질문/학습 필요)
//→ 설명: Stack은 "가장 최근 것부터 거꾸로 처리"해야 할 때 사용합니다.
// 
// 실무 사용 사례:
// 1) 뒤로가기 / 되돌리기(Undo)
//    - 웹 브라우저: 방문한 페이지를 Stack에 저장, 뒤로가기 버튼 누르면 pop()
//    - 포토샵 Ctrl+Z: 작업 내역을 Stack에 저장, 되돌리기는 pop()
// 
// 2) 괄호 검사
//    - 코드 에디터에서 {, (, [ 가 제대로 닫혔는지 검사
//    - 여는 괄호는 push, 닫는 괄호 나오면 pop해서 짝이 맞는지 확인
// 
// 3) 함수 호출 추적
//    - Java 예외 발생 시 출력되는 Stack Trace
//    - main() → methodA() → methodB() 순서로 호출되면
//      에러 메시지는 methodB → methodA → main 역순으로 출력
// 
// 4) DFS(깊이 우선 탐색) 알고리즘
//    - 미로 찾기, 게임 AI 경로 탐색 등
// 
// 핵심: "최근 것부터 역순으로 처리"가 필요하지 않다면 Stack을 쓸 이유가 없습니다.
// 단순 목록 관리는 ArrayList를 사용하세요.
//→ 관련 개념: Stack 실무 활용 사례
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• Stack.push(E element) - 스택 맨 위에 요소 추가, 추가한 요소 반환
//• Stack.pop() - 스택 맨 위 요소를 제거하고 반환 (빈 스택이면 EmptyStackException)
//• Stack.peek() - 스택 맨 위 요소를 확인만 하고 반환, 제거하지 않음
//└ peek: "훔쳐보다"라는 뜻, 데이터를 건드리지 않고 살짝 확인만
//• Stack.empty() - 스택이 비어있는지 boolean 반환 (isEmpty()와 동일)
//• LIFO(Last In First Out) - 후입선출, 마지막에 들어온 것이 먼저 나감
//└ 반대 개념: FIFO(First In First Out) - 선입선출, Queue에서 사용
//• Stack Underflow - 빈 스택에서 pop/peek 시도 시 발생하는 에러
//• Stack Overflow - 스택이 가득 찼을 때 push 시도 시 발생 (Java는 자동 확장되어 거의 없음)
//
//============================================
//코드 개선 제안
//============================================
//1. Object 타입보다 구체적 타입 사용
// 현재: Stack<Object>
// 개선: Stack<String> (실제 저장하는 타입이 String이므로)
//
//2. 변수 obj 미사용
// Object obj; 선언했으나 사용하지 않음 → 삭제
//
//3. while 루프로 전체 출력
// 현재: pop()을 두 번 수동 호출
// 개선: while(!st.empty()) { System.out.println(st.pop()); }
//
//4. 의미 있는 데이터 사용
// 현재: "Hi0", "Hi1", "Hi2"
// 개선: 실제 사용 사례와 연결 (예: 웹 페이지 URL 저장)
//
//============================================
//Stack vs ArrayList vs Queue 비교
//============================================
//• Stack: 가장 최근 것부터 처리 (뒤로가기, Undo, 괄호 검사)
//• Queue: 먼저 온 것부터 처리 (대기열, 작업 순서)
//• ArrayList: 인덱스로 자유롭게 접근 (목록, 검색 결과)
//
//============================================
//막혔던 부분
//============================================
//• peek, pop, push의 차이를 모름
//→ 검색어: "Java Stack push pop peek 차이", "스택 메서드 정리"
//
//• Stack을 언제 사용해야 하는지 실무 감각이 없음
//→ 검색어: "Stack 실무 사용 사례", "뒤로가기 구현 Stack", "괄호 검사 알고리즘"
//
//• Stack과 ArrayList 선택 기준을 모름
//→ 검색어: "Stack vs ArrayList 차이", "자료구조 선택 기준", "LIFO vs 랜덤 액세스"
