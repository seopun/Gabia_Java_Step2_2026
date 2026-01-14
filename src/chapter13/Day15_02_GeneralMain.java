//#Type_Erasure #Type_Safety
package chapter13;

public class Day15_02_GeneralMain {

	public static void main(String[] args) {
		// general
		Day15_02_General general = new Day15_02_General();
		
		// 정수형 배열(오토박스) 
		Integer[] iArr = {10, 20, 30, 40, 50};
		general.printArr(iArr);
		
		// 실수형 배열(오토박스) 
		Double[] dArr = { 10.1, 20.1, 30.1, 40.1, 50.1 };
		general.printArr(dArr);

		// 문자형 배열(오토박스) 
		Character[] cArr = { 'A', 'B', 'C', 'D', 'E' };
		general.printArr(cArr);
		

	}

}

//object를 사용 하게 되면, 굳이 Int, Double, Character의 구분이 불필요해짐.
//object를 사용한다는 게 업캐스팅을 한다는 건가?
//코드가 깔끔해진 건 알겠는데, 지금 뭘 한 건지 이해가 잘 안 가네

//--- 보충 각주 (Day15_02_GeneralMain.java) ---
//
//[코드 핵심 개념 - 제네릭 사용 시 타입 추론]
//→ Day15_02_General general = new Day15_02_General();
// 이 코드는 raw type(원시 타입) 사용으로, 제네릭의 이점을 못 살리고 있습니다.
//→ 올바른 사용:
// Day15_02_General<Integer> intGen = new Day15_02_General<>();
// Day15_02_General<Double> doubleGen = new Day15_02_General<>();
//→ 현업에서는 raw type 사용 시 IDE가 경고를 표시합니다.
// 타입 안전성이 보장되지 않기 때문입니다.
//
//1. "object를 사용 하게 되면, 굳이 Int, Double, Character의 구분이 불필요해짐."
//→ 판단: 맞는 설명
//→ 네, 제네릭(또는 Object)을 사용하면 타입별로 메서드를 만들 필요가 없습니다.
// 이전 코드(Day15_01)에서는 printIntArr, printDoubleArr, printCharArr 3개였지만,
// 제네릭을 쓰면 printArr 하나로 모든 타입을 처리 가능합니다.
//
//2. "object를 사용한다는 게 업캐스팅을 한다는 건가?"
//→ 판단: 표현은 거칠지만 개념은 맞음
//→ Integer[], Double[], Character[]는 모두 Object[]의 하위 타입이므로,
// Object[] 파라미터로 받으면 자동으로 업캐스팅됩니다.
// 하지만 이 코드는 Object가 아니라 제네릭 <T>를 사용했습니다.
// 제네릭은 업캐스팅과는 다른 메커니즘으로, 타입 파라미터를 통해 타입을 유지합니다.
//→ Object 방식의 문제점:
// - 값을 꺼낼 때 다운캐스팅 필요: (Integer)arr[0]
// - 잘못된 타입을 넣어도 컴파일 에러 없음 (런타임 에러 발생)
//→ 제네릭의 장점:
// - 캐스팅 불필요
// - 컴파일 시점에 타입 체크로 안전성 보장
//
//3. "코드가 깔끔해진 건 알겠는데, 지금 뭘 한 건지 이해가 잘 안 가네"
//→ 판단: 학습 소감
//→ 이해를 돕기 위한 추가 설명:
// - 이전: 타입마다 메서드 3개 작성 (코드 중복)
// - 현재: 제네릭으로 메서드 1개만 작성 (코드 재사용)
// - 핵심: <T>라는 "타입 변수"가 실제 사용 시점에 Integer, Double 등으로 대체됨
//→ 비유: <T>는 수학의 변수 x처럼, 나중에 구체적인 값(타입)으로 채워지는 "빈칸"입니다.
//→ 현업 사용 예:
// List<String> names = new ArrayList<>(); // T가 String으로 확정
// List<Integer> numbers = new ArrayList<>(); // T가 Integer로 확정
// 같은 ArrayList 클래스지만, <> 안의 타입만 바꿔서 다양하게 사용합니다.
