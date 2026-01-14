// ========================================
// CompanyMain_06.java - 싱글톤 테스트 클래스
// ========================================
package chapter07;

public class CompanyMain_06 {

	public static void main(String[] args) {

		// ===== 일반적인 객체 생성 (싱글톤 아님) =====
		// 생성자가 public이라 new로 여러 번 생성 가능
		// 호출할 때마다 힙(Heap) 메모리에 새로운 객체 생성
		Company company1 = new Company();
		Company company2 = new Company();

		// ===== 객체 출력 시 나오는 16진수의 정체 =====
		// System.out.println(객체) → 내부적으로 객체.toString() 자동 호출
		// Object 클래스의 기본 toString() 구현:
		// return getClass().getName() + "@" + Integer.toHexString(hashCode());
		// → "클래스명@16진수해시코드" 형태로 문자열 반환
		System.out.println(company1);
		System.out.println(company2);
		
		// ===== 중요: 여기서 나오는 @15db9742 같은 건 =====
		// 1) toString()이 만들어낸 문자열 표현일 뿐
		// 2) hashCode() 메서드가 반환한 정수값을 16진수로 변환한 것
		// 3) 실제 메모리 주소 그 자체는 아니고, "주소 기반 해시값"
		// 4) 자바 설계자들이 "주소 느낌 나게" 16진수로 보여주기로 한 관례
		// 5) 이 16진수 문자열과 ==, equals() 비교는 전혀 별개

		// Company라는 클래스는 하나지만, company1과 company2는 서로 다른 참조변수
		// 각각이 힙 메모리의 다른 객체를 가리킴
		// company에 아무것도 입력하지 않은 채로 출력하면
		// 힙 메모리 상의 주소를 해시코드로 변환한 값이 출력됨


		System.out.println("----------------singletion----------------");

		// ===== 싱글톤 패턴으로 객체 가져오기 =====
		// getInstance()는 메타스페이스(Metaspace)에 있는 유일한 instance 반환
		// new를 쓰지 않고 기존에 만들어진 객체를 재사용
		Company mycompany1 = Company.getInstance();
		Company mycompany2 = Company.getInstance();

		// 둘 다 같은 객체를 가리키므로 해시코드(메모리 주소)가 동일
		System.out.println(mycompany1);
		System.out.println(mycompany2);

		// ===== '== 연산자'로 참조 비교 (Reference Equality) =====
		// == : 두 참조 변수가 같은 메모리 주소를 가리키는지 비교
		// equals() : 객체의 "내용"이 같은지 비교
		System.out.println(mycompany1 == mycompany2);

		// 메모리 주소를 비교해서 같으면 true 출력
		// 16진수 해시코드가 아니라 실제 참조(주소)를 비교하는 것
		// String이 아니고 객체 참조 비교이므로 ==로 충분 (equals 불필요)

	} // main

} // class



//===== 핵심 개념 총정리 =====
//
//1. toString()과 16진수
//- System.out.println(객체) → 자동으로 toString() 호출
//- 기본 형태: "클래스명@16진수해시코드"
//- 16진수는 hashCode()를 Integer.toHexString()으로 변환한 것
//- **단지 사람이 보기 좋으라고 만든 출력 형식일 뿐**
//- 실제 비교(==, equals)는 이 문자열이 아니라 객체를 대상으로 함
//
//2. == vs equals() 완벽 정리
//
//== 연산자:
// 기본형(int, double): 값 비교
// 참조형(객체): 주소 비교 (같은 객체인지)
//
//equals() 메서드:
// Object 기본: this == obj (주소 비교)
// String, Integer: 오버라이딩해서 내용 비교로 변경
// 사용자 클래스: 오버라이딩 안 하면 주소 비교 (== 와 동일)
//
//3. 싱글톤 패턴에서 왜 == 를 쓰나?
//- 목적: "같은 객체냐" 확인 (동일성, identity)
//- == 가 바로 주소(객체) 비교 연산자
//- equals()도 결과는 같지만 == 가 더 직관적
//- String이 아니므로 내용 비교가 아닌 주소 비교가 목적
//
//4. 언제 ==, 언제 equals()?
//
//기본형: == 사용 (값 비교)
// 예: if (age == 20) { ... }
//
//참조형:
// - 같은 객체인지 확인: == 사용
//   예: if (company1 == company2) { ... }
// 
// - 내용이 같은지 확인: equals() 사용
//   예: if (str1.equals(str2)) { ... }
//   예: if (id1.equals(id2)) { ... }
//
//5. 16진수 출력과 equals/== 의 관계
//- 16진수: toString()이 만든 **문자열 표현** (장식)
//- ==, equals(): **객체 자체**를 비교 (본질)
//- 둘은 완전히 별개! 16진수에 꽂힐 필요 없음!
//- 16진수는 그냥 자바 설계자가 정한 **출력 규칙**일 뿐
//
//6. 기본형은 equals() 못 씀
//- int, double 같은 기본형은 메서드 자체가 없음
//- equals()는 Object 클래스의 메서드 (객체만 가능)
//- 기본형을 객체로 만든 Wrapper 클래스(Integer, Double)는 equals() 사용 가능

