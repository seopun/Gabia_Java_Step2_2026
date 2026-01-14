//#== #Integer_cache_range #equals_contract #상수풀
package chapter12.wrapper;

public class Day15_04_ValueCompareMain {

	public static void main(String[] args) {
		// 오토박싱의 범위
		System.out.println("[-128 ~ 127초과할 경우]"); // 1byte=8bit <- 이런 걸 기억하시네. 우와.
		Integer obj1 = 300; // 4byte = 32bit
		Integer obj2 = 300; // 4byte = 32bit

		// 주소비교
		System.out.println("==결과: " + (obj1 == obj2)); // 외부
		System.out.println("==언박싱한 후 결과: " + (obj1.intValue() == obj2.intValue())); // 외부

		System.out.println("[-128 ~ 127범위내인 경우]"); // 1byte=8bit
		Integer obj3 = 100; // 4byte = 32bit
		Integer obj4 = 100; // 4byte = 32bit

		// 주소비교(1byte내에서는 캐싱(cache)되어 같은 객체를 사용
		System.out.println("==결과: " + (obj3 == obj4)); // 외부
		System.out.println("==언박싱한 후 결과: " + (obj3.intValue() == obj4.intValue())); // 외부
		System.out.println(".equals한 후 결과: " + (obj3.equals(obj4))); // 외부
		
		
	}

}
// 나 공부 너무 안 하는 거 아님? 비전공자니까 처음 보는 건 어쩔 수 없다고 해도, 예전에 배운 건 알아야 하는데.
// 상수풀(JVM에서 특별관리하는 메모리 영역 ->Constant pool)
// String을 new로 해서 만들면 heap 메모리에 다뤄지고, String 기능으로 만들면 상수풀임
// 언박싱이 Value고, int로 언박싱이 intValue인가.
// Integer도 new로 안 만들면 상수풀에서 다루게 되는 건가.
// 신기하네. obj의 값에 따라서 true false가 나와
// 범위 내에서만 ==가 equals로도 쓰이고, 범위를 벗어나면 달라지는 건가. 
// 저번에 어떤 ai가 ==나 equals나 같다고 했던 것 같은데. 조금 무책임한 발언 아니었나?
// 뭐 쓰기에 따라 값이 같을 수는 있겠지. 막 toString 같은 걸 하면 되려나.

//--- 보충 각주 ---
//
//1. "상수풀(JVM에서 특별관리하는 메모리 영역 ->Constant pool)"
//→ 판단: 맞는 설명
//→ Constant Pool은 JVM의 Method Area(메서드 영역)에 위치하며,
// 문자열 리터럴, 클래스/메서드 정보 등을 저장합니다.
// String Pool(String 상수 풀)은 이 중 문자열 전용 영역입니다.
// 현업에서는 메모리 효율을 위해 같은 문자열을 재사용하는 인턴(intern) 메커니즘이 작동합니다.
//
//2. "String을 new로 해서 만들면 heap 메모리에 다뤄지고, String 기능으로 만들면 상수풀임"
//→ 판단: 맞는 설명
//→ String s1 = "hello"; // String Pool (상수풀)
// String s2 = new String("hello"); // Heap 메모리에 새 객체 생성
// 리터럴 방식이 메모리 효율적이어서 현업에서 권장됩니다.
//
//3. "언박싱이 Value고, int로 언박싱이 intValue인가."
//→ 판단: 표현은 거칠지만 개념은 맞음
//→ 정확히는 "언박싱을 하는 메서드가 xxxValue() 형태"입니다.
// Integer.intValue(), Double.doubleValue(), Long.longValue() 등이 있습니다.
// Java 5 이후로는 오토 언박싱으로 자동 변환되지만, 메서드 이름 패턴은 알아두면 좋습니다.
//
//4. "Integer도 new로 안 만들면 상수풀에서 다루게 되는 건가."
//→ 판단: 표현은 거칠지만 개념은 맞음
//→ 엄밀히는 "Integer Cache"라는 별도 캐시 영역입니다. String Pool과는 다릅니다.
// Integer.valueOf() 또는 오토박싱(Integer obj = 100;)을 사용하면
// -128~127 범위에서 미리 생성된 객체를 재사용합니다.
// 현업에서는 이 특성 때문에 new Integer() 대신 valueOf()나 오토박싱을 씁니다.
//
//5. "신기하네. obj의 값에 따라서 true false가 나와"
//→ 판단: 맞는 설명
//→ 정확한 관찰입니다. -128~127은 캐시된 같은 객체를 참조하므로 == 비교가 true,
// 범위 밖은 새 객체를 생성하므로 == 비교가 false입니다.
// 이것이 wrapper 클래스에서 ==를 쓰면 안 되는 이유입니다.
//
//6. "범위 내에서만 ==가 equals로도 쓰이고, 범위를 벗어나면 달라지는 건가."
//→ 판단: 틀렸거나 오해의 소지가 있음
//→ ==와 equals는 본질적으로 다릅니다.
// - ==는 항상 주소(참조) 비교입니다. 캐싱 범위에서만 우연히 같은 객체라 true가 나올 뿐입니다.
// - equals()는 Integer가 오버라이딩해서 "값" 비교를 합니다. 범위 상관없이 값이 같으면 항상 true입니다.
// 현업에서는 wrapper 객체 비교 시 무조건 equals()를 사용합니다.
// 예: Integer a = 300; Integer b = 300;
//     a == b → false (다른 객체)
//     a.equals(b) → true (값이 같음)
//
//7. "저번에 어떤 ai가 ==나 equals나 같다고 했던 것 같은데. 조금 무책임한 발언 아니었나?"
//→ 판단: 맞는 지적
//→ ==와 equals()는 엄연히 다릅니다. 만약 그런 답변이 있었다면 틀린 설명입니다.
// 기본형(int, double 등)은 ==로 값 비교가 맞지만,
// 참조형(Integer, String 등)은 equals()로 값을 비교해야 합니다.
// 현업 코드에서 wrapper 객체에 ==를 쓰면 버그가 발생할 수 있어 코드 리뷰에서 지적됩니다.
//
//8. "뭐 쓰기에 따라 값이 같을 수는 있겠지. 막 toString 같은 걸 하면 되려나."
//→ 판단: 표현은 거칠지만 개념은 맞음
//→ toString()으로 변환하면 문자열이 되므로 String의 equals()로 비교 가능합니다.
// 하지만 불필요한 변환이므로 비효율적입니다.
// wrapper 객체는 그냥 equals()를 직접 쓰는 게 정석입니다.
// 예: obj1.toString().equals(obj2.toString()) // 비효율적
//     obj1.equals(obj2) // 권장

