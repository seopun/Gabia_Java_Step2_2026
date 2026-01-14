//#Generic #오토박싱
package chapter13;

public class Day15_01_GeneralNoGenericMain {

	public static void main(String[] args) {
		// general
		Day15_01_GeneralNoGeneric general = new Day15_01_GeneralNoGeneric();
		
		// 정수형 배열(오토박스) 
		Integer[] iArr = {10, 20, 30, 40, 50};
		general.printIntArr(iArr);
		
		// 실수형 배열(오토박스) 
		Double[] dArr = { 10.1, 20.1, 30.1, 40.1, 50.1 };
		general.printDoubleArr(dArr);

		// 문자형 배열(오토박스) 
		Character[] cArr = { 'A', 'B', 'C', 'D', 'E' };
		general.printCharArr(cArr);
		

	}

}

//이해를 돕기 위해 오토박스를 사용해봄
//현장에서는 훨씬 효율적인 방식을 사용함

//--- 보충 각주 ---
//
//[코드 핵심 개념 - 오토박싱]
//→ 이 코드에서 Integer[] iArr = {10, 20, 30, 40, 50}; 같은 선언이 가능한 이유는
// 자바의 오토박싱(autoboxing) 기능 덕분입니다.
//→ 오토박싱: 기본형 값을 wrapper 객체로 자동 변환하는 기능입니다.
// - int 10 → Integer.valueOf(10) 으로 자동 변환
// - double 10.1 → Double.valueOf(10.1) 으로 자동 변환
// - char 'A' → Character.valueOf('A') 으로 자동 변환
//→ 컴파일러가 내부적으로 변환 코드를 삽입해주므로, 개발자는 간결하게 코드를 작성할 수 있습니다.
//→ 현업에서는 컬렉션(List, Map 등)에 값을 넣을 때 오토박싱이 자동으로 일어납니다.
// 예: List<Integer> list = new ArrayList<>();
//     list.add(100); // int 100이 자동으로 Integer 객체로 박싱됨
//
//[코드 핵심 개념 - 제네릭 도입 전 코드 중복]
//→ 이 코드는 의도적으로 제네릭을 사용하지 않아, 같은 로직의 메서드를 3번 작성했습니다.
//→ printIntArr, printDoubleArr, printCharArr 모두 배열 순회 후 출력이라는 동일한 로직이지만,
// 타입이 다르다는 이유로 별도 메서드로 작성해야 합니다.
//→ 이런 코드 중복은 유지보수 시 문제가 됩니다:
// - 로직 수정 시 3곳을 모두 수정해야 함
// - 새로운 타입(String, Boolean 등) 추가 시 메서드가 계속 늘어남
// - 실수로 한 메서드만 수정하면 일관성이 깨짐
//→ 현업에서는 제네릭으로 이 문제를 해결합니다.
// 예: public <T> void printArray(T[] arr) { ... } // 모든 타입 처리 가능
//
//1. "이해를 돕기 위해 오토박스를 사용해봄"
//→ 판단: 맞는 설명
//→ 네, 이 코드는 제네릭의 필요성을 보여주기 위해 wrapper 배열을 사용했습니다.
// 기본형 배열(int[], double[], char[])로는 제네릭을 적용할 수 없으므로,
// wrapper 배열(Integer[], Double[], Character[])을 사용한 것입니다.
// 제네릭은 참조형만 지원하기 때문입니다.
//
//2. "현장에서는 훨씬 효율적인 방식을 사용함"
//→ 판단: 맞는 설명
//→ 현업에서는 제네릭(Generic)을 사용해 하나의 메서드로 모든 타입을 처리합니다.
// 제네릭을 쓰면 타입 파라미터로 코드 재사용성이 극대
