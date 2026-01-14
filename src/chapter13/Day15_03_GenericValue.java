//#
package chapter13;

public class Day15_03_GenericValue<T> {

	// 멤버변수
	T value;

	// 생성자

	// 메서드
	public T getValue() {
		return value;
	}

	public void setValue(T value) {
		this.value = value;
	}

}
//getter setter는 메서드 중 하나임.

//--- 보충 각주 (Day15_03_GenericValue.java) ---
//
//[코드 핵심 개념 - 제네릭 멤버변수와 메서드]
//→ 이 클래스는 제네릭 타입 T를 멤버변수로 사용하는 예제입니다.
//→ T value; 선언으로 인해, 객체 생성 시 지정한 타입의 값을 저장할 수 있습니다.
// 예: Day15_03_GenericValue<String> → value는 String 타입
//     Day15_03_GenericValue<Integer> → value는 Integer 타입
//→ getValue()와 setValue()의 반환/파라미터 타입도 T로 지정되어,
// 객체 생성 시 정한 타입과 일치하게 됩니다.
//→ 현업에서는 DTO(Data Transfer Object), VO(Value Object) 등에서 이런 패턴을 자주 씁니다.
// 예: Response<T> 클래스로 API 응답을 감싸서 여러 타입의 데이터를 반환
//
//1. "getter setter는 메서드 중 하나임."
//→ 판단: 맞는 설명
//→ getter/setter는 멤버변수에 접근하고 수정하는 메서드입니다.
// - getter: getValue() - 값을 반환 (읽기)
// - setter: setValue(T value) - 값을 설정 (쓰기)
//→ 현업에서는 캡슐화(encapsulation) 원칙에 따라 멤버변수를 private으로 두고,
// getter/setter로만 접근하도록 합니다.
// 예: private T value; // 외부에서 직접 접근 불가
//     public T getValue() { return value; } // 간접 접근 허용
//→ IDE에서 자동 생성 기능(Alt+Insert 등)을 제공하며,
// Lombok 라이브러리의 @Getter, @Setter 어노테이션으로 자동화할 수 있습니다.
