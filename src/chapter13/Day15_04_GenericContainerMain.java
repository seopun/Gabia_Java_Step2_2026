//#Bounded Type의 실전 활용
package chapter13;

public class Day15_04_GenericContainerMain {

	public static void main(String[] args) {
		// 문자열 아이템을 저장하는 객체(stringContainer)
		Day15_04_GenericContainer<String> stringContainer = new Day15_04_GenericContainer<String>(5);
		stringContainer.addItem("Apple");
		stringContainer.addItem("Banana");
		stringContainer.addItem("Cherry");
		stringContainer.printItem();

		// 타입제한으로 사용 불가능을 증명
//		String[] stringArray = { "1", "2", "3", "4", "5" };
//		System.out.println("Sum of string array: "+stringContainer.sum(stringArray));

		// 숫자 아이템을 저장하는 객체(integerContainer)
		Day15_04_GenericContainer<Integer> integerContainer = new Day15_04_GenericContainer<Integer>(5);
		integerContainer.addItem(10);
		integerContainer.addItem(20);
		integerContainer.addItem(30);
		integerContainer.printItem();

		Integer[] intArray = { 1, 2, 3, 4, 5 };
		System.out.println("Sum of int array: " + integerContainer.sum(intArray));

		// 실수 아이템을 저장하는 객체(doubleContainer)
		Day15_04_GenericContainer<Double> doubleContainer = new Day15_04_GenericContainer<Double>(5);
		doubleContainer.addItem(10.1);
		doubleContainer.addItem(20.2);
		doubleContainer.addItem(30.3);
		doubleContainer.printItem();

		Double[] doubleArray = { 1.1, 2.2, 3.3, 4.4, 5.5 };
		System.out.println("Sum of double array: " + doubleContainer.sum(doubleArray));

	}

}

//(5)는 꼭 필요한가?
//이것 때문에 addItem을 5개 이하로 써야 하잖아.

//--- 보충 각주 (Day15_04_GenericContainerMain.java) ---
//
//[코드 핵심 개념 - Bounded Type의 실전 활용]
//→ String 배열로 sum()을 호출하는 부분이 주석 처리된 이유:
// String은 Number를 상속받지 않아서 컴파일 에러가 발생하기 때문입니다.
//→ <E extends Number>로 제한했기 때문에, Integer[]와 Double[]만 사용 가능합니다.
//→ 이것이 제네릭의 "타입 안전성" - 잘못된 타입 사용을 컴파일 시점에 방지합니다.
//→ 현업에서는 이런 방식으로 API 오용을 사전에 차단합니다.
//
//1. "(5)는 꼭 필요한가?"
//→ 판단: 학습 질문
//→ (5)는 생성자의 size 파라미터로, 배열의 최대 크기를 지정합니다.
//→ 꼭 필요합니다. 배열은 생성 시 크기를 지정해야 하기 때문입니다.
// new Object[size]에서 size가 필요합니다.
//→ 현업에서는 이런 고정 크기 방식보다 ArrayList를 사용합니다:
// ArrayList<T>는 크기 제한 없이 자동으로 늘어나므로 훨씬 편리합니다.
//
//2. "이것 때문에 addItem을 5개 이하로 써야 하잖아."
//→ 판단: 맞는 설명
//→ 네, 정확한 지적입니다. 이것이 고정 배열의 단점입니다.
//→ 5개를 초과하면 "Container is full" 메시지가 나오고 더 이상 추가되지 않습니다.
//→ 해결 방법:
// 1) 배열 크기를 늘린 새 배열을 만들고 복사 (비효율적)
// 2) ArrayList<T> 사용 (현업 표준)
//    예: private ArrayList<T> items = new ArrayList<>();
//        크기 제한 없이 add() 가능
//→ 이 예제는 제네릭 학습용이므로 배열을 쓴 것이고,
// 실무에서는 거의 100% ArrayList를 씁니다.

