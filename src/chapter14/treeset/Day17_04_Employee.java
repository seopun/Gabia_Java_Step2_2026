//#record
package chapter14.treeset;

// record: 멤버변수 선언, 생성자 오버로딩, getter
// 편하지만, JAVA 상위버전에서만 지원하므로 현장에서는 안 쓰임.
public record Day17_04_Employee(String name, int age) {

	@Override
	public String toString() {

		return name + ": " + age;
	}

}

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day17_04_Employee.java
//주제: record를 활용한 불변 데이터 클래스 설계
//작성일: 2026년 1월 13일
//============================================
//
//[코드 핵심 개념 - record 클래스의 간결한 문법]
//→ record를 사용하여 생성자, getter, equals, hashCode를 자동 생성했습니다.
//→ toString()을 오버라이드하여 커스텀 출력 형식을 정의했습니다.
//
//1. "record: 멤버변수 선언, 생성자 오버로딩, getter/setter"
//→ 판단: (거칠지만 맞음)
//→ 설명: record는 멤버변수, 생성자, getter를 자동 생성하지만 setter는 제공하지 않습니다.
//       
//       [record가 자동 생성하는 것]
//       - private final 필드 (name, age)
//       - 생성자 (모든 필드를 매개변수로 받음)
//       - getter 메서드 (name(), age() 형태)
//       - equals(), hashCode(), toString()
//       
//       [record가 제공하지 않는 것]
//       - setter (record는 불변 객체이므로)
//       
//       "오버로딩"이라는 표현은 부정확합니다. record는 기본 생성자 1개만 제공합니다.
//       추가 생성자가 필요하면 명시적으로 작성해야 합니다.
//→ 관련 코드: public record Day17_04_Employee(String name, int age)
//
//2. "편하지만, JAVA 상위버전에서만 지원하므로 현장에서는 안 쓰임."
//→ 판단: (거칠지만 맞음)
//→ 설명: record는 Java 16부터 정식 지원됩니다.
//       Java 14~15에서는 프리뷰 기능이었습니다.
//       
//       2026년 현재 실무에서는 상황에 따라 다릅니다:
//       - 신규 프로젝트나 Java 17+ 환경: record 적극 사용
//       - 레거시 시스템(Java 8, 11): record 사용 불가
//       
//       "현장에서 안 쓰임"보다는 "Java 버전에 따라 사용 여부가 결정됨"이 정확한 표현입니다.
//       Java 17 LTS 이상을 사용하는 프로젝트에서는 record가 표준처럼 쓰입니다.
//→ 관련 코드: record 문법 자체
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• record - 불변 데이터 클래스를 간결하게 정의하는 특수 클래스 (Java 16+)
//└ 자동 생성: private final 필드, 생성자, getter, equals, hashCode, toString
//• name(), age() - record가 자동 생성한 getter 메서드
//└ 일반 클래스의 getName(), getAge()와 동일하지만 이름이 짧음
//• 불변(immutable) 객체 - 생성 후 필드 값을 변경할 수 없는 객체
//└ setter 없음, 모든 필드가 final
//============================================
//보충 개념
//============================================
//• record와 일반 클래스 비교
//
//[일반 클래스]
//public class Employee {
//    private String name;
//    private int age;
//    
//    public Employee(String name, int age) {
//        this.name = name;
//        this.age = age;
//    }
//    
//    public String getName() { return name; }
//    public int getAge() { return age; }
//    // equals, hashCode, toString 구현 필요
//}
//
//[record]
//public record Employee(String name, int age) {}
//→ 위 코드 전체가 자동 생성됨
//
//• record의 제약사항
//- final 클래스 (상속 불가)
//- 모든 필드는 final (값 변경 불가)
//- 인스턴스 필드 추가 불가 (static 필드는 가능)
