//#Fixed Length #List_vs_Array #Diamond_Operator
package chapter13;

public class Day15_03_GenericValueMain {

	public static void main(String[] args) {

		Day15_03_GenericValue<String> v1 = new Day15_03_GenericValue<String>();
		v1.setValue("100");
		System.out.println(v1.getValue());

		Day15_03_GenericValue<Character> v2 = new Day15_03_GenericValue<Character>();
		v2.setValue('A');
		System.out.println(v2.getValue());

		Day15_03_GenericValue<Integer> v3 = new Day15_03_GenericValue<Integer>();
		v3.setValue(100);
		System.out.println(v3.getValue());

		Day15_03_GenericValue<Double> v4 = new Day15_03_GenericValue<Double>();
		v4.setValue(3.141592);
		System.out.println(v4.getValue());

	}

}

//객체생성하면 <T>의 형태로 끌고 오는데,
//<T>는 object이기 때문에 뭐든 될 수 있음. 
// 단, 내보내는 값은 타입 지정을 해줘야 함.

//픽스드 랭쓰는 컬랙션을 배우고 나면 거의 안 쓰게 됨
//컬랙션이라는 게 배열 + object인 건가.

//--- 보충 각주 (Day15_03_GenericValueMain.java) ---
//
//[코드 핵심 개념 - 타입별 제네릭 객체 생성]
//→ 같은 클래스(Day15_03_GenericValue)로 4개의 다른 타입 객체를 생성했습니다.
//→ v1은 String, v2는 Character, v3는 Integer, v4는 Double 타입으로 동작합니다.
//→ 각 객체는 타입 안전성이 보장됩니다:
// v1.setValue(100); // 컴파일 에러! String 타입인데 int를 넣으려 함
// v1.setValue("100"); // OK
//→ 현업에서는 이런 식으로 하나의 제네릭 클래스를 다양한 타입에 재사용합니다.
// 예: Optional<String>, Optional<User>, Optional<List<Order>> 등
//
//[코드 개선 포인트 - 다이아몬드 연산자]
//→ new Day15_03_GenericValue<String>() 부분은
// new Day15_03_GenericValue<>()로 줄일 수 있습니다 (Java 7+).
//→ 좌변에서 이미 타입을 선언했으므로, 우변의 <>는 비워도 컴파일러가 추론합니다.
// 예: Day15_03_GenericValue<String> v1 = new Day15_03_GenericValue<>();
//→ 현업에서는 간결성을 위해 다이아몬드 연산자를 선호합니다.
//
//1. "객체생성하면 <T>의 형태로 끌고 오는데,"
//→ 판단: 표현은 거칠지만 개념은 맞음
//→ 제네릭 클래스를 사용할 때 <> 안에 구체적인 타입을 지정한다는 의미로 이해됩니다.
// Day15_03_GenericValue<String>에서 <String>이 T를 대체합니다.
//
//2. "<T>는 object이기 때문에 뭐든 될 수 있음."
//→ 판단: 틀렸거나 오해의 소지가 있음
//→ <T>가 "뭐든 될 수 있다"는 것은 맞지만, "Object이기 때문"은 정확하지 않습니다.
//→ 정확한 설명:
// - T는 타입 파라미터로, 참조형(reference type)이면 무엇이든 올 수 있습니다.
// - 내부적으로 제네릭은 컴파일 후 Object로 변환되지만 (Type Erasure),
//   개념적으로는 "타입을 파라미터화한 것"입니다.
// - Object를 직접 쓰는 것과 달리, 제네릭은 컴파일 시점에 타입 체크를 해줍니다.
//→ 제한 사항: 기본형(int, double 등)은 직접 사용 불가, wrapper 클래스만 가능
// 예: Day15_03_GenericValue<int> v; // 컴파일 에러
//     Day15_03_GenericValue<Integer> v; // OK
//
//3. "단, 내보내는 값은 타입 지정을 해줘야 함."
//→ 판단: 표현은 거칠지만 개념은 맞음
//→ "타입 지정"은 객체 생성 시 <> 안에 타입을 명시하는 것을 의미하는 것 같습니다.
// Day15_03_GenericValue<String> v1 = ... // String 타입 지정
//→ 타입을 지정하면 getValue()의 반환 타입도 자동으로 그 타입이 됩니다.
// v1.getValue()는 String을 반환, v3.getValue()는 Integer를 반환
//→ 현업에서는 타입을 명시하지 않으면(raw type) IDE가 경고를 띄웁니다.
//
//4. "픽스드 랭쓰는 컬랙션을 배우고 나면 거의 안 쓰게 됨"
//→ 판단: 맞는 설명
//→ Fixed Length(고정 길이) 배열은 크기를 변경할 수 없어 불편합니다.
// 예: int[] arr = new int[5]; // 크기 5로 고정, 나중에 늘릴 수 없음
//→ 컬렉션(ArrayList, LinkedList 등)은 크기가 동적으로 변하므로 훨씬 유연합니다.
// 예: ArrayList<Integer> list = new ArrayList<>();
//     list.add(10); list.add(20); // 자동으로 크기 증가
//→ 현업에서는 배열보다 컬렉션을 훨씬 많이 사용합니다.
// 배열은 성능이 중요한 특수한 경우나 라이브러리 호환성 때문에만 씁니다.
//
//5. "컬랙션이라는 게 배열 + object인 건가."
//→ 판단: 표현은 거칠지만 개념은 맞음
//→ 컬렉션(Collection)은 "배열의 단점을 보완한 객체 지향적 자료구조"입니다.
//→ 차이점:
// - 배열: 고정 크기, 기본형/참조형 모두 저장 가능
// - 컬렉션: 동적 크기, 참조형만 저장 가능 (기본형은 오토박싱으로 wrapper 사용)
//→ 컬렉션의 종류:
// - List: 순서 있는 데이터 (ArrayList, LinkedList)
// - Set: 중복 없는 데이터 (HashSet, TreeSet)
// - Map: 키-값 쌍 데이터 (HashMap, TreeMap)
//→ 모든 컬렉션은 제네릭을 사용해 타입 안전성을 보장합니다.
// 예: List<String>, Map<Integer, User>
//→ 현업에서는 Java Collections Framework를 매일 사용하며,
// 특히 List와 Map이 가장 빈번하게 쓰입니다.

