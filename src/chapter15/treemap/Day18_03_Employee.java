//#
package chapter15.treemap;

public class Day18_03_Employee {
	String name;
	int age;

	public Day18_03_Employee(String name, int age) {
		this.name = name;
		this.age = age;
	}

	@Override
	public String toString() {
		return name + ": " + age;
	}

}

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day18_03_Employee.java
//주제: 사용자 정의 클래스의 toString() 오버라이딩
//작성일: 2026년 1월 14일
//============================================
//
//[코드 핵심 개념 - toString() 오버라이딩]
//→ 모든 자바 클래스는 Object 클래스를 상속받으며, Object의 toString()은 "클래스명@해시코드" 형태로 출력됩니다.
//→ toString()을 오버라이딩하면 객체를 출력할 때 의미 있는 정보를 보여줄 수 있습니다.
//→ 이 Employee 클래스는 이름과 나이를 콜론으로 구분한 간단한 형식으로 출력하도록 재정의했습니다.
//
//1. "생성자(Constructor)를 통한 필드 초기화"
//→ 판단: (맞음)
//→ 설명: public Day18_03_Employee(String name, int age)는 생성자로, 객체 생성 시 
// name과 age 값을 받아 필드에 저장합니다.
// this.name = name;에서 this는 현재 객체를 의미하며, 매개변수 name과 
// 필드 name을 구분하기 위해 사용됩니다.
// 실무에서는 생성자를 통해 필수 데이터를 받고, 유효성 검증 로직을 추가하는 경우가 많습니다.
//→ 관련 코드: public Day18_03_Employee(String name, int age)
//
//2. "@Override 어노테이션"
//→ 판단: (맞음)
//→ 설명: @Override는 부모 클래스(여기서는 Object)의 메서드를 재정의한다는 것을 
// 컴파일러에게 알리는 어노테이션입니다.
// 만약 오타로 tostring()이라고 쓰면 컴파일 에러가 발생해 실수를 방지할 수 있습니다.
// 실무에서는 @Override를 항상 붙이는 것이 권장되며, IDE도 자동으로 추가해줍니다.
//→ 관련 코드: @Override
//
//3. "toString() 메서드의 반환 형식"
//→ 판단: (맞음)
//→ 설명: return name+": "+ age;는 문자열 연결 연산자 +를 사용해 
// "이름: 나이" 형식의 문자열을 만듭니다.
// age는 int 타입이지만 문자열과 연결될 때 자동으로 String으로 변환됩니다.
// 실무에서는 필드가 많을 경우 "Employee{name='홍길동', age=30}" 같은 형식을 
// 더 선호하며, IDE의 자동 생성 기능이나 Lombok 라이브러리를 활용합니다.
// 이 코드처럼 간결한 형식은 Map의 value로 사용될 때 가독성이 좋습니다.
//→ 관련 코드: return name+": "+ age;
//
//4. "필드의 접근 제어자 누락"
//→ 판단: (거칠지만 맞음)
//→ 설명: String name;과 int age;에 접근 제어자가 없으면 
// 기본적으로 package-private(같은 패키지 내에서만 접근 가능)이 됩니다.
// 동작은 하지만 실무에서는 명시적으로 private String name;처럼 작성해 
// 캡슐화 원칙을 지키는 것이 표준입니다.
// 필드를 private으로 선언하고 getter/setter를 제공하면 
// 외부에서 직접 필드를 수정하지 못하도록 보호할 수 있습니다.
//→ 관련 코드: String name; / int age;
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• toString() - 객체를 문자열로 표현하는 메서드, Object 클래스에 정의됨
//└ 어원: to(~로) + String(문자열), "문자열로 변환"
//• @Override - 메서드 오버라이딩을 명시하는 어노테이션, 컴파일 타임에 검증
//└ 어원: override는 "덮어쓰다, 재정의하다"
//• this - 현재 객체 자신을 가리키는 키워드
//└ 매개변수와 필드명이 같을 때 구분 용도로 사용
//• 생성자(Constructor) - 클래스명과 동일하며 객체 생성 시 자동 호출되는 특수 메서드
//└ 반환 타입이 없으며 주로 필드 초기화에 사용
//• 접근 제어자(Access Modifier) - public, private, protected 등으로 접근 범위 제어
//└ 명시하지 않으면 package-private(default) 적용
//
//============================================
//보충 설명
//============================================
//• 이 Employee 클래스는 TreeMap이나 다른 컬렉션의 값(value)으로 사용될 것으로 추정됩니다.
//• toString()을 오버라이딩했기 때문에 System.out.println(employee) 호출 시 
//"홍길동: 30" 같은 형식으로 출력됩니다.
//• 만약 toString()을 오버라이딩하지 않았다면 
//"chapter15.treemap.Day18_03_Employee@15db9742" 같은 의미 없는 문자열이 출력됩니다.
