//#
package chapter14.stack;

import java.util.Stack;

public class Day16_03_CoinMain {

	public static void main(String[] args) {
		Stack<Day16_03_Coin> coinBox = new Stack<Day16_03_Coin>();

		coinBox.push(new Day16_03_Coin(200000)); // <- push에 들어갈 수 있는 건 Coin의 객체.기본 생성자가 없으므로 int value 필요
		coinBox.push(new Day16_03_Coin(5000000));
		coinBox.push(new Day16_03_Coin(1000000));
		coinBox.push(new Day16_03_Coin(50000));
		coinBox.push(new Day16_03_Coin(300000));

		// System.out.println(!coinBox.isEmpty());

		while (!coinBox.isEmpty()) {
			Day16_03_Coin coin = coinBox.pop();
			System.out.println("꺼내온 돈: "+ coin.getValue());
		}
	}

}
//isEmpty()는 비어있니?란 건가. Stack에 포함된 메서드인가.
//remove 없이도 값을 차례로 제거할 수 있다는 게 stack과 pop의 장점인가.
//마지막에 값을 Coin coin에 대입해야 하는 이유를 모르겠는데.
//Coin coin = new Coin();이 위에 생략되어 있는 건가.

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day16_03_Coin.java, Day16_03_CoinMain.java
//주제: Stack을 활용한 객체 저장 및 순회
//작성일: 2026년 1월 12일
//============================================
//
//[코드 핵심 개념 - Stack에 사용자 정의 객체 저장]
//→ Stack은 기본 타입뿐만 아니라 사용자가 만든 클래스(Coin)의 객체도 저장할 수 있습니다.
//→ while과 isEmpty()를 조합하여 Stack의 모든 요소를 안전하게 꺼낼 수 있습니다.
//
//1. "isEmpty()는 비어있니?란 건가. Stack에 포함된 메서드인가."
//→ 판단: (맞음)
//→ 설명: isEmpty()는 "Stack이 비어있는가?"를 확인하는 메서드입니다.
// Stack에 요소가 없으면 true, 하나라도 있으면 false를 반환합니다.
// 
// Stack 클래스에 기본 제공되는 메서드이며, Vector 클래스로부터 상속받았습니다.
// 참고로 empty()라는 메서드도 있는데, 둘 다 동일한 기능입니다.
// 
// 사용 예시:
// • coinBox.isEmpty() → false (요소가 있음)
// • 모든 요소를 pop() 후 coinBox.isEmpty() → true (비어있음)
// 
// 코드에서 while(!coinBox.isEmpty())는 "Stack이 비어있지 않는 동안 반복"이라는 의미입니다.
// ! 는 부정(NOT)이므로, "비어있지 않다" = "요소가 있다"를 뜻합니다.
//→ 실무 활용: pop() 전에 반드시 isEmpty()로 확인하는 것이 안전합니다.
// 확인 없이 pop()을 호출하면 EmptyStackException이 발생합니다.
//→ 관련 코드: while (!coinBox.isEmpty())
//
//2. "remove 없이도 값을 차례로 제거할 수 있다는 게 stack과 pop의 장점인가."
//→ 판단: (거칠지만 맞음)
//→ 설명: 정확히는 "인덱스 없이도 제거할 수 있다"는 것이 핵심입니다.
// 
// ArrayList의 경우:
// • remove(0) - 인덱스를 지정해야 함
// • 어느 위치를 제거할지 직접 계산해야 함
// • 잘못된 인덱스 입력 시 예외 발생
// 
// Stack의 경우:
// • pop() - 인덱스 불필요, 항상 맨 위(마지막) 요소를 제거
// • "가장 최근에 넣은 것"을 자동으로 꺼내줌
// • 순서를 신경쓰지 않아도 됨
// 
// 장점의 본질은 "LIFO 순서가 보장되는 간편한 인터페이스"입니다.
// push()로 넣고 pop()으로 꺼내기만 하면 되므로, 뒤로가기나 작업 취소 같은 기능 구현이 직관적입니다.
//→ 관련 코드: Day16_03_Coin coin = coinBox.pop();
//
//3. "마지막에 값을 Coin coin에 대입해야 하는 이유를 모르겠는데."
//→ 판단: (질문/학습 필요)
//→ 설명: pop()이 반환하는 값을 변수에 저장하지 않으면 사용할 수 없기 때문입니다.
// 
// pop()의 동작:
// 1) Stack에서 맨 위 요소를 제거
// 2) 제거한 요소를 반환
// 
// 만약 Day16_03_Coin coin = coinBox.pop(); 없이
// coinBox.pop(); 만 쓰면?
// → Stack에서는 제거되지만, 그 값을 어디에도 저장하지 않았으므로 사용할 수 없습니다.
// → coin.getValue()를 호출할 수 없습니다.
// 
// 비유:
// • coinBox.pop()은 "지갑에서 동전을 꺼낸다"
// • Day16_03_Coin coin =은 "꺼낸 동전을 손에 쥔다"
// • coin.getValue()는 "손에 쥔 동전의 금액을 확인한다"
// 
// 동전을 꺼내기만 하고 손에 쥐지 않으면, 그 동전은 바닥에 떨어져서 사라집니다.
//→ 실무 활용: API 응답, 파일 읽기 등 "값을 반환하는 메서드"는 반드시 변수에 저장해야 사용할 수 있습니다.
//→ 관련 코드: Day16_03_Coin coin = coinBox.pop();
//
//4. "Coin coin = new Coin();이 위에 생략되어 있는 건가."
//→ 판단: (틀림/오해)
//→ 설명: 생략된 것이 아니라, 필요하지 않습니다.
// 
// 차이점:
// • Day16_03_Coin coin = new Day16_03_Coin(100); → 새 객체를 생성
// • Day16_03_Coin coin = coinBox.pop(); → 이미 존재하는 객체를 꺼내서 참조
// 
// 코드 흐름:
// 1) coinBox.push(new Day16_03_Coin(200000)); 
//    → 새 Coin 객체를 생성하여 Stack에 추가
// 2) Day16_03_Coin coin = coinBox.pop(); 
//    → Stack에서 이미 만들어진 객체를 꺼내서 coin 변수가 참조하도록 함
// 
// pop()은 Stack 안에 있던 객체를 반환하는 것이지, 새 객체를 만드는 것이 아닙니다.
// 
// 만약 new Day16_03_Coin()을 쓰려 하면?
// → 컴파일 에러 발생! 
// → Coin 클래스에는 기본 생성자가 없고, int value를 받는 생성자만 있기 때문입니다.
//→ 올바른 멘탈 모델:
// Stack은 창고, Coin 객체는 물건입니다.
// • push(): 물건을 창고에 넣는다
// • pop(): 창고에서 물건을 꺼낸다 (새로 만드는 게 아님)
// • 변수 대입: 꺼낸 물건을 손에 쥔다
//→ 관련 코드: Day16_03_Coin coin = coinBox.pop();
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• Stack.isEmpty() - Stack이 비어있으면 true, 아니면 false 반환
//└ empty()와 동일한 기능, 둘 다 사용 가능
//• Stack.pop() - Stack 맨 위 요소를 제거하고 반환
//• Stack.push(E element) - Stack 맨 위에 요소 추가
//• while (!조건) - 조건이 false인 동안 반복 (! = NOT, 부정)
//• new 생성자() - 새로운 객체를 생성
//• 변수 = 메서드() - 메서드가 반환한 값을 변수에 저장
//• this.value = value - 매개변수 값을 인스턴스 변수에 저장
//└ this: 현재 객체 자신을 가리키는 키워드
//
//============================================
//코드 상세 분석
//============================================
//• Stack<Day16_03_Coin> coinBox
//→ Coin 타입의 객체만 저장할 수 있는 Stack 생성
//→ 제네릭(<>)을 사용하여 타입 안정성 확보
//
//• coinBox.push(new Day16_03_Coin(200000))
//→ new로 Coin 객체를 생성하면서 동시에 push
//→ 생성자에 200000을 전달하여 value 초기화
//→ 이 객체는 Stack에 저장되어 나중에 pop()으로 꺼낼 수 있음
//
//• while (!coinBox.isEmpty())
//→ isEmpty()가 false를 반환하는 동안(= 요소가 있는 동안) 반복
//→ Stack의 모든 요소를 하나씩 꺼내는 안전한 패턴
//→ 마지막 요소까지 pop()하면 isEmpty()가 true가 되어 반복 종료
//
//• Day16_03_Coin coin = coinBox.pop()
//→ pop()이 반환한 Coin 객체를 coin 변수에 저장
//→ 이제 coin.getValue()로 금액을 확인할 수 있음
//→ 변수에 저장하지 않으면 반환값이 사라져서 사용 불가
//
//============================================
//코드 개선 제안
//============================================
//1. Coin 클래스에 toString() 추가
// 현재: coin.getValue()로 일일이 출력
// 개선:
// ```java
// @Override
// public String toString() {
//     return "금액: " + value + "원";
// }
// ```
// → System.out.println(coin); 만으로 출력 가능
//
//2. 금액 포맷팅 개선
// 현재: 200000 (읽기 어려움)
// 개선: String.format("%,d원", coin.getValue()) 
// → 200,000원 (쉼표 추가)
//
//3. 총합 계산 추가
// ```java
// int total = 0;
// while (!coinBox.isEmpty()) {
//     Day16_03_Coin coin = coinBox.pop();
//     total += coin.getValue();
//     System.out.println("꺼내온 돈: "+ coin.getValue());
// }
// System.out.println("총액: " + total);
// ```
//
//============================================
//isEmpty()를 사용한 안전한 Stack 순회 패턴
//============================================
//Stack의 모든 요소를 처리하는 표준 패턴:
//
//while (!stack.isEmpty()) {
//  타입 변수 = stack.pop();
//  // 변수 사용
//}
//
//이 패턴의 장점:
//• 자동으로 모든 요소를 처리
//• EmptyStackException 방지
//• 요소 개수를 미리 알 필요 없음
//• LIFO 순서 보장 (마지막에 넣은 것부터 처리)
//
//실무 사례:
//• 웹 브라우저 뒤로가기: 히스토리를 역순으로 꺼냄
//• Undo 기능: 작업 이력을 역순으로 취소
//• DFS 알고리즘: 경로를 역순으로 탐색
//
//============================================
//변수 대입의 중요성
//============================================
//메서드가 값을 반환하는 경우, 반드시 변수에 저장해야 사용할 수 있습니다.
//
//잘못된 예:
//coinBox.pop(); // 값이 반환되지만 저장하지 않아 사라짐
//System.out.println(coin.getValue()); // 에러! coin이 없음
//
//올바른 예:
//Day16_03_Coin coin = coinBox.pop(); // 반환값을 저장
//System.out.println(coin.getValue()); // 저장된 값 사용
//
//예외적으로 반환값이 필요 없는 경우:
//myList.add("A"); // add()는 boolean을 반환하지만 무시 가능
//stack.push(10); // push()는 추가한 요소를 반환하지만 무시 가능
//
//============================================
//막혔던 부분
//============================================
//• isEmpty()가 무엇인지, Stack의 메서드인지
//→ 검색어: "Java Stack isEmpty 사용법", "isEmpty empty 차이"
//
//• pop()의 반환값을 왜 변수에 저장해야 하는지
//→ 검색어: "Java 메서드 반환값", "pop return value 사용", "변수 대입 필요성"
//
//• Coin coin = new Coin()이 생략된 것인지
//→ 검색어: "Java 객체 생성 vs 참조", "new와 대입 차이", "Stack pop 동작 원리"
