//# #ArrayList_vs_Array
package chapter13;

public class Day15_04_GenericContainer<T> {

	private T[] items;
	private int count;

	public Day15_04_GenericContainer(int size) {
		items = (T[]) new Object[size];
		count = 0;
	}

	// 아이템을 추가하는 제네릭 메서드
	public void addItem(T item) {
		if (count < items.length) {
			// items[count] = item;
			// count++;
			items[count++] = item;
		} else {
			System.out.println("Container is full");
		}
	}// addItem

	public void printItem() {
		for (int i = 0; i < count; i++) {
			System.out.print(items[i] + " ");
		}
		System.out.println();
	}

	// E extends Number: 숫자 타입만 호환
	public <E extends Number> double sum(E[] numbers) {

		double total = 0;
		for (E number : numbers) {
			total += number.doubleValue(); // E 가 객체이므로 언박싱 필요.
		}

		return total;
	}

}

//general이랑 generic이랑 같은 말임.
//T[]를 소괄호로 감싸줘야 한다는데, 감싼 거랑 안 감싼 거랑 뭔 차이임?
//count 대신 item.length를 해도 된다고.
//근데 count는 어떻게 가능한 거지? count는 0 아닌가.
//메서드도 if문 마냥 차례대로 실행이 되나? 그래서 위에서 count++에 의해 count값이 3으로 증가하는 건가.
// 메서드 내에서의 제네릭인 건가? Number는 lang에 있는 메서드인 건가.

//--- 보충 각주 (Day15_04_GenericContainer.java) ---
//
//[코드 핵심 개념 - 제네릭 배열 생성의 특수성]
//→ items = (T[]) new Object[size]; 이 부분은 제네릭 배열 생성의 우회 방법입니다.
//→ 자바에서는 new T[size]가 직접 불가능합니다 (타입 소거 때문).
// 따라서 Object 배열을 만든 후 T[]로 캐스팅하는 방식을 씁니다.
//→ 이 방식은 unchecked warning을 발생시키지만, 실무에서 흔히 사용되는 패턴입니다.
//→ 현업에서는 ArrayList<T> 같은 컬렉션을 사용해 이런 문제를 회피합니다.
//
//[코드 핵심 개념 - Bounded Type Parameter (제한된 타입 파라미터)]
//→ public <E extends Number> double sum(E[] numbers)
// 이것은 제네릭 메서드로, E는 Number의 하위 타입만 허용합니다.
//→ Number 클래스는 Integer, Double, Long, Float 등 숫자 wrapper의 부모 클래스입니다.
//→ extends Number로 제한하면 doubleValue() 같은 Number의 메서드를 사용할 수 있습니다.
//→ 현업에서는 타입을 제한해 특정 메서드만 사용 가능하게 할 때 이 패턴을 씁니다.
// 예: <T extends Comparable<T>> 로 정렬 가능한 타입만 허용
//
//1. "general이랑 generic이랑 같은 말임."
//→ 판단: 표현은 거칠지만 개념은 맞음
//→ "general"은 "일반적인"이라는 뜻의 영단어이고,
// "generic"도 "범용적인"이라는 비슷한 의미입니다.
//→ 자바에서는 정식 용어가 "Generic"이므로, 앞으로는 "제네릭"으로 통일해서 쓰시면 좋습니다.
//
//2. "T[]를 소괄호로 감싸줘야 한다는데, 감싼 거랑 안 감싼 거랑 뭔 차이임?"
//→ 판단: 학습 질문
//→ (T[])는 캐스팅(형변환) 연산자입니다.
// items = (T[]) new Object[size]; 에서:
// - new Object[size]는 Object 배열을 생성
// - (T[])는 그것을 T 배열로 캐스팅
//→ 괄호를 안 쓰면: items = T[] new Object[size]; // 문법 오류
//→ 캐스팅 연산자는 항상 (타입) 형태로 괄호를 써야 합니다.
// 예: (int)3.14, (String)obj, (T[])array
//
//3. "count 대신 item.length를 해도 된다고."
//→ 판단: 틀렸거나 오해의 소지가 있음
//→ items.length는 배열의 전체 크기(5)를 나타내고,
// count는 실제로 저장된 아이템 개수를 나타냅니다.
//→ 예시:
// - new Day15_04_GenericContainer<>(5) → items.length = 5, count = 0
// - addItem("Apple") 3번 호출 → items.length = 5, count = 3
//→ printItem()에서 for(int i = 0; i < items.length; i++)를 쓰면
// null 값까지 출력됩니다 (5칸 중 3칸만 채워진 상태에서 5번 반복).
//→ count를 사용해야 실제 들어있는 아이템만 출력할 수 있습니다.
//→ 현업에서는 이렇게 count 변수로 "유효 데이터 개수"를 추적하는 패턴을 자주 씁니다.
//
//4. "근데 count는 어떻게 가능한 거지? count는 0 아닌가."
//→ 판단: 학습 질문
//→ count는 생성자에서 0으로 초기화됩니다: count = 0;
//→ addItem()이 호출될 때마다 count++로 1씩 증가합니다.
// - 첫 번째 addItem("Apple") → count가 0에서 1로
// - 두 번째 addItem("Banana") → count가 1에서 2로
// - 세 번째 addItem("Cherry") → count가 2에서 3으로
//→ printItem()이 호출되면 count는 3이므로, 0~2 인덱스의 아이템만 출력합니다.
//
//5. "메서드도 if문 마냥 차례대로 실행이 되나? 그래서 위에서 count++에 의해 count값이 3으로 증가하는 건가."
//→ 판단: 맞는 설명
//→ 네, 메서드 내의 코드는 위에서 아래로 순차적으로 실행됩니다.
//→ items[count++] = item;의 동작:
// 1) items[count]에 item 저장 (count가 0이면 items[0]에 저장)
// 2) count를 1 증가 (후위 증가 연산자 ++의 특성)
//→ Main에서 addItem()을 3번 호출하면:
// - 1회: items[0] = "Apple", count = 1
// - 2회: items[1] = "Banana", count = 2
// - 3회: items[2] = "Cherry", count = 3
//→ 이것이 객체의 "상태(state)"가 유지되는 원리입니다.
// count는 멤버변수이므로 메서드 호출 간에 값이 누적됩니다.
//
//6. "메서드 내에서의 제네릭인 건가? Number는 lang에 있는 메서드인 건가."
//→ 판단: 표현은 거칠지만 개념은 맞음
//→ public <E extends Number> double sum(E[] numbers)는 "제네릭 메서드"입니다.
// 클래스 레벨의 <T>와 별개로, 메서드 자체에 타입 파라미터 <E>를 정의했습니다.
//→ Number는 java.lang.Number 클래스입니다 (메서드가 아님).
// - 모든 숫자 wrapper의 부모 클래스: Integer, Double, Long, Float 등
// - doubleValue(), intValue() 같은 변환 메서드를 제공
//→ <E extends Number>의 의미:
// "E는 Number를 상속받은 타입만 가능" → Integer, Double, Long 등만 허용
// String이나 다른 타입은 불가능
//→ 현업에서는 특정 기능(예: 숫자 변환)이 필요한 메서드에서 이렇게 타입을 제한합니다.


/*
#Bounded_Type_Parameter - <E extends Number> 같은 타입 제한
#Generic_Array_Creation - 제네릭 배열 생성의 제약과 우회법
#Type_Erasure - 제네릭이 컴파일 후 사라지는 원리
#Number_Class - java.lang.Number와 숫자 wrapper 클래스 계층
#State_Management - 객체의 상태(멤버변수) 유지 원리
#ArrayList_vs_Array - 동적 크기 vs 고정 크기 자료구조
#Generic_Method - 클래스와 별개로 메서드에만 제네릭 적용
#Unchecked_Warning - 제네릭 배열 캐스팅 시 발생하는 경고
*/