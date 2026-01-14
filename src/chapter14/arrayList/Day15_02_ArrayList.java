//#Arraylist #Iterator
package chapter14.arrayList;

import java.util.ArrayList;
import java.util.Iterator;

public class Day15_02_ArrayList {

	public static void main(String[] args) {
		
		//ArrayList
		ArrayList<Integer> list = new ArrayList<Integer>();
		System.out.println("list.size: "+list.size());
		
		list.add(100);
		list.add(50);
		System.out.println("list.size: "+list.size());

		for(int i=0;i<list.size();i++) { //컬렉션은 쓰는 만큼 알아서 늘어나므로, length라는 개념이 안 필요함
			System.out.println(list.get(i));
		}
		
		//Iterator
		System.out.println("-------Iterator-------");
		//list.iterator(): 일반데이터를 반복구조로 형변환 -> hasNext() 사용
		Iterator<Integer> it=list.iterator();
		
		while(it.hasNext()) {
			int v = it.next(); //언박싱 (Integer -> it)
			System.out.println(v);
 		}
		
		
		
		
	}

}
//배열 가지고 곱하기를 하는데, 5개의 방을 지정해두면, 3개의 방만 사용하더라도 나머지 방이 기본값으로 설정되어 답이 0이 나오고 했음
//그래서 size 만큼만 돌게끔 별도의 메서드를 만들어줬었는데, 기억 나니? <- 안 나는데. 그게 뭐더라
//hasNext()는 또 뭐야.
//언더플로우. 읽을 게 없는데도 접근해서 오류가 생기는 것?
//hasNext를 쓰면 알아서 멈춰준다.
//Iterable는 Iterable 타입
//언박싱이 Integer랑 int는 데이터값이 같아서 자동으로 되는데, 다른 타입은 어떻게 언박싱을 한다고 했더라.
//근데 생각해보니까 add는 또 뭐냐. add, iterator, size. 같은 게 아무렇지도 않게 툭툭 튀어나와.

//--- 보충 각주 ---
//
//[코드 핵심 개념 - Iterator (반복자)]
//→ Iterator는 컬렉션의 요소를 순차적으로 접근하기 위한 인터페이스입니다.
//→ list.iterator()로 Iterator 객체를 얻고, hasNext()와 next()로 순회합니다:
// - hasNext(): 다음 요소가 있는지 확인 (true/false 반환)
// - next(): 다음 요소를 반환하고 커서를 이동
//→ 동작 방식:
// 1) hasNext()로 다음 요소 존재 여부 확인
// 2) 있으면 next()로 요소를 가져옴
// 3) 더 이상 요소가 없으면 hasNext()가 false를 반환해 while 종료
//→ 현업에서는 향상된 for문이 더 간결해서 선호되지만,
// 순회 중 요소를 안전하게 삭제해야 할 때는 Iterator를 사용합니다.
//
//[코드 핵심 개념 - ArrayList의 주요 메서드]
//→ add(E e): 요소를 리스트 끝에 추가
//→ get(int index): 특정 인덱스의 요소를 반환
//→ size(): 리스트에 저장된 요소의 개수 반환
//→ iterator(): Iterator 객체 반환
//→ remove(int index 또는 Object o): 요소 삭제
//→ clear(): 모든 요소 삭제
//→ contains(Object o): 특정 요소 포함 여부 확인
//→ 이 메서드들은 List 인터페이스에 정의되어 있어, ArrayList/LinkedList 모두 사용 가능합니다.
//→ 현업에서는 이런 메서드를 조합해 데이터를 효율적으로 관리합니다.
//
//1. "컬렉션은 쓰는 만큼 알아서 늘어나므로, length라는 개념이 안 필요함"
//→ 판단: 표현은 거칠지만 개념은 맞음
//→ ArrayList는 동적으로 크기가 조절되므로 고정 크기 개념이 없습니다.
//→ 정확히는 length 개념이 "없는" 게 아니라 "숨겨진" 것입니다:
// - 내부적으로는 배열을 사용하므로 내부 배열의 capacity(용량)가 있습니다
// - 하지만 사용자는 size()로 "실제 저장된 요소 개수"만 신경 쓰면 됩니다
//→ 배열: arr.length (고정 크기)
// ArrayList: list.size() (실제 요소 개수, 동적으로 변함)
//→ 현업에서는 이 동적 크기 조절 때문에 ArrayList를 선호합니다.
//
//2. "배열 가지고 곱하기를 하는데, 5개의 방을 지정해두면, 3개의 방만 사용하더라도 나머지 방이 기본값으로 설정되어 답이 0이 나오고 했음"
//→ 판단: 맞는 설명
//→ 배열의 고정 크기 문제를 정확히 이해하셨습니다.
// int[] arr = new int[5]; // 모든 요소가 0으로 초기화
// arr[0] = 10; arr[1] = 20; arr[2] = 30; // 3개만 사용
// // arr[3], arr[4]는 여전히 0
//→ ArrayList를 사용하면 이 문제가 해결됩니다:
// ArrayList는 add()한 요소만 size()에 포함되므로 기본값 문제가 없습니다.
//
//3. "그래서 size 만큼만 돌게끔 별도의 메서드를 만들어줬었는데, 기억 나니? <- 안 나는데. 그게 뭐더라"
//→ 별도의 count 변수로 "실제 저장된 개수"를 추적하여, count 개수만큼만 출력하게 할 수 있음.
//
//4. "hasNext()는 또 뭐야."
//→ 판단: 학습 질문
//→ hasNext()는 Iterator의 메서드로, "다음 요소가 있는가?"를 확인합니다.
//→ 반환값:
// - true: 다음 요소가 있음 → next() 호출 가능
// - false: 더 이상 요소 없음 → 순회 종료
//→ 사용 패턴:
// while (it.hasNext()) {  // 다음 요소가 있는 동안 반복
//     int v = it.next();  // 요소를 가져옴
// }
//→ 현업에서는 NoSuchElementException을 방지하기 위해 항상 hasNext() 확인 후 next()를 호출합니다.
//
//5. "언더플로우. 읽을 게 없는데도 접근해서 오류가 생기는 것?"
//→ 판단: 표현은 거칠지만 개념은 맞음
//→ "언더플로우(underflow)"는 주로 스택/큐에서 쓰는 용어입니다.
//→ Iterator에서는 next()를 hasNext() 확인 없이 호출하면
// NoSuchElementException이 발생합니다 (요소가 없는데 접근 시도).
//→ hasNext()를 사용하면 이 문제를 예방할 수 있습니다.
//
//6. "hasNext를 쓰면 알아서 멈춰준다."
//→ 판단: 맞는 설명
//→ while(it.hasNext()) 조건문이 false가 되면 반복이 자동으로 종료됩니다.
//→ 더 이상 요소가 없으면 hasNext()가 false를 반환 → while 탈출
//→ 이것이 안전한 순회 방법입니다.
//
//7. "Iterable는 Iterable 타입"
//→ 판단: 표현은 거칠지만 개념은 맞음
//→ Iterable은 인터페이스이며, iterator() 메서드를 정의합니다.
//→ List, Set, Queue 등 모든 컬렉션이 Iterable을 구현하므로
// iterator()와 향상된 for문을 사용할 수 있습니다.
//→ 관계: Iterable (인터페이스) → Collection (인터페이스) → List (인터페이스) → ArrayList (구현체)
//
//8. "언박싱이 Integer랑 int는 데이터값이 같아서 자동으로 되는데, 다른 타입은 어떻게 언박싱을 한다고 했더라."
//→ 판단: 틀렸거나 오해의 소지가 있음
//→ 언박싱은 "wrapper 클래스 → 기본형" 변환만을 의미합니다.
//→ 각 wrapper 클래스는 대응하는 기본형으로만 언박싱 가능:
// - Integer → int (자동 언박싱 또는 intValue())
// - Double → double (자동 언박싱 또는 doubleValue())
// - Character → char (자동 언박싱 또는 charValue())
//→ "다른 타입"으로의 변환은 언박싱이 아니라 "타입 변환"입니다:
// 예: Integer를 String으로 → Integer.toString() 또는 String.valueOf()
//     String을 int로 → Integer.parseInt()
//→ 언박싱은 항상 wrapper ↔ 대응 기본형 간에만 일어납니다.
//
//9. "근데 생각해보니까 add는 또 뭐냐. add, iterator, size. 같은 게 아무렇지도 않게 툭툭 튀어나와."
//→ 판단: 학습 소감이지만 중요한 질문
//→ 이것들은 모두 List 인터페이스가 제공하는 "표준 메서드"입니다.
//→ ArrayList를 포함한 모든 List 구현체는 이 메서드들을 반드시 제공해야 합니다.
//→ 자바 Collections Framework의 장점:
// - 표준화된 인터페이스 → 일관된 사용법
// - 어떤 List를 사용하든 같은 메서드로 작업 가능
//→ 외울 필요는 없고, IDE의 자동완성(Ctrl+Space)으로 사용 가능한 메서드를 확인하며 익히면 됩니다.
//→ 현업에서 자주 쓰는 메서드:
// - add, get, remove, size, clear, contains, isEmpty, indexOf
// 이 정도만 알아도 대부분의 작업이 가능합니다.

//키워드 추천 목록
//학습하신 내용을 바탕으로 다음 키워드들을 추가로 학습하시면 도움이 됩니다:
//#Iterator_Pattern - Iterator를 사용한 안전한 순회와 삭제
//#Iterable_Interface - 컬렉션이 for-each를 지원하는 원리
//#ArrayList_Capacity - size vs capacity 차이와 내부 배열 확장 메커니즘
//#Collections_Framework_Hierarchy - Iterable → Collection → List 계층 구조
//#NoSuchElementException - Iterator 사용 시 주의사항
//#ConcurrentModificationException - 순회 중 컬렉션 수정 시 발생하는 예외
//#List_Methods - add, get, remove, size 등 핵심 메서드
//#Enhanced_For_vs_Iterator - 두 순회 방식의 차이와 선택 기준
//현업에서는 단순 순회는 향상된 for문을, 순회 중 안전한 삭제가 필요하면 Iterator를 사용합니다.