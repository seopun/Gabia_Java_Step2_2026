//#<> #general #Type_Erasure
package chapter13;

public class Day15_02_General<T> {

	public void printArr(T[] arr) { 
		for (int i = 0; i < arr.length; i++) {
			System.out.print(" " + arr[i]);
		}
		System.out.println();
	}
	
	
}

//Object 객체의 객체명은 맘대로 지어도 됨. 보통 O, T, G를 많이 씀.
// generic을 제네릭이라고 발음하는 건가.
// general은 뭐지
// 제네릭은 object입니다.
// 제네릭이 뭔가요? <>예요. <- 이것도 틀린 말은 아님.
/*
public class General {

public void printArr(Object[] arr) { 
	for (int i = 0; i < arr.length; i++) {
		System.out.print(" " + arr[i]);
	}
	System.out.println();
}
*/

//--- 보충 각주 (Day15_02_General.java) ---
//
//[코드 핵심 개념 - 제네릭 클래스]
//→ public class Day15_02_General<T> 에서 <T>가 타입 파라미터입니다.
//→ T는 "Type"의 약자로, 클래스 사용 시점에 구체적인 타입으로 대체됩니다.
// 예: Day15_02_General<Integer> → T가 Integer로 확정
//     Day15_02_General<String> → T가 String으로 확정
//→ 제네릭을 사용하면 하나의 클래스로 여러 타입을 처리할 수 있습니다.
//→ 현업에서는 ArrayList<T>, HashMap<K, V> 등 모든 컬렉션이 제네릭으로 구현되어 있습니다.
//
//1. "Object 객체의 객체명은 맘대로 지어도 됨. 보통 O, T, G를 많이 씀."
//→ 판단: 표현은 거칠지만 개념은 맞음
//→ 타입 파라미터 이름은 자유롭게 지을 수 있지만, 관례가 있습니다.
// - T (Type): 일반적인 타입
// - E (Element): 컬렉션 요소 타입 (예: List<E>)
// - K (Key), V (Value): 맵의 키-값 (예: Map<K, V>)
// - N (Number): 숫자 타입
// - R (Result): 반환 타입
//→ 현업에서는 이 관례를 따라야 다른 개발자가 코드를 이해하기 쉽습니다.
//
//2. "generic을 제네릭이라고 발음하는 건가."
//→ 판단: 맞는 설명
//→ 네, "제네릭"이 맞습니다. 영어 "generic" [dʒəˈnerɪk]의 한글 표기입니다.
// "일반적인, 포괄적인"이라는 뜻으로, 특정 타입에 국한되지 않는다는 의미입니다.
//
//3. "general은 뭐지"
//→ 판단: 학습 질문
//→ 클래스명 "General"은 "일반적인, 범용적인"이라는 뜻으로,
// 여러 타입을 다룰 수 있다는 의미로 지은 것 같습니다.
// 실무에서는 클래스명에 용도를 명확히 표현하는 게 좋습니다.
// 예: ArrayPrinter<T>, DataProcessor<T> 등
//
//4. "제네릭은 object입니다."
//→ 판단: 틀렸거나 오해의 소지가 있음
//→ 제네릭과 Object는 다릅니다.
// - Object: 모든 클래스의 최상위 부모 클래스 (구체적인 타입)
// - 제네릭(T): 타입 파라미터, 사용 시점에 타입이 결정됨
//→ 제네릭의 장점:
// 1) 타입 안전성: 컴파일 시점에 타입 체크 가능
//    예: Day15_02_General<Integer> gen = new Day15_02_General<>();
//        gen.printArr(stringArray); // 컴파일 에러 발생
// 2) 캐스팅 불필요: Object는 사용 시 다운캐스팅 필요, 제네릭은 불필요
//→ 현업에서는 타입 안전성 때문에 Object보다 제네릭을 선호합니다.
//
//5. "제네릭이 뭔가요? <>예요. <- 이것도 틀린 말은 아님."
//→ 판단: 표현은 거칠지만 개념은 맞음
//→ <> 기호(다이아몬드 연산자)는 제네릭의 문법적 표현이므로 틀린 말은 아닙니다.
// 하지만 정확히는 "제네릭은 타입을 파라미터화하는 기능"입니다.
// <>는 그 기능을 사용하기 위한 문법일 뿐입니다.
