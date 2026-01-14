//#다운캐스팅, #toString, #hashCode
package chapter14.hashset;

public class Day16_03_SolDeskMember {

	//멤버변수
	private int memberId;
	private String memberName;
	
	
	//생성자
	public Day16_03_SolDeskMember() {
	}
	
	public Day16_03_SolDeskMember(int memberId, String memberName) {
		this.memberId = memberId;
		this.memberName = memberName;
	}

	
	//getter&setter
	public int getMemberId() {
		return memberId;
	}

	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}

	public String getMemberName() {
		return memberName;
	}

	public void setMemberName(String memberName) {
		this.memberName = memberName;
	}
	

	@Override
	public int hashCode() {
		return memberId;
	}

	@Override
	public boolean equals(Object obj) {
		if(obj instanceof Day16_03_SolDeskMember) {
			Day16_03_SolDeskMember member = (Day16_03_SolDeskMember)obj;
			//obj는 오브젝트이므로. 언박싱 필요.
			return this.memberId == member.memberId || memberName.equals(member.memberName);
		}
		return false;
	}


	@Override
	public String toString() {
		return memberName + " 회원님의 아이디는 " + memberId +"입니다.";
	}

	

	
	
}

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day16_03_SolDeskMember.java
//주제: HashSet을 위한 hashCode()와 equals() 오버라이드
//작성일: 2026년 1월 12일
//============================================
//
//[코드 핵심 개념 - HashSet의 중복 제거 메커니즘]
//→ HashSet에 커스텀 객체를 저장하려면 hashCode()와 equals()를 반드시 오버라이드해야 합니다.
//→ 이 두 메서드가 없으면 같은 내용의 회원이 중복 추가됩니다.
//
//1. "obj는 오브젝트이므로. 언박싱 필요."
//→ 판단: (틀림/오해)
//→ 설명: 여기서 일어나는 것은 언박싱이 아니라 다운캐스팅(downcasting)입니다.
// 
// 용어 정리:
// • 언박싱(Unboxing): Integer → int 처럼 래퍼 클래스를 기본형으로 변환
// • 다운캐스팅(Downcasting): 부모 타입을 자식 타입으로 변환
// 
// 현재 코드:
// ```java
// Day16_03_SolDeskMember member = (Day16_03_SolDeskMember)obj;
// ```
// 이것은 Object 타입인 obj를 SolDeskMember 타입으로 변환하는 것이므로 다운캐스팅입니다.
// 
// 언박싱 예시:
// ```java
// Integer boxed = 10;
// int unboxed = boxed;  // 이게 언박싱
// ```
// 
// 다운캐스팅이 필요한 이유:
// equals()의 매개변수는 Object 타입이므로, memberId나 memberName에 접근하려면
// SolDeskMember 타입으로 변환해야 합니다.
//→ 관련 코드: Day16_03_SolDeskMember member = (Day16_03_SolDeskMember)obj;
//
//============================================
//중요한 로직 문제점
//============================================
//• equals() 메서드의 OR 조건 문제
//현재:
//```java
//return this.memberId == member.memberId || memberName.equals(member.memberName);
//```
//
//문제점:
//OR(||) 조건을 사용하면 ID가 다르더라도 이름만 같으면 같은 회원으로 판단됩니다.
//
//예시:
//회원1: ID=1, 이름="홍길동"
//회원2: ID=2, 이름="홍길동"
//→ equals()가 true 반환 (같은 이름이므로)
//→ HashSet에 회원2가 추가되지 않음 (문제!)
//
//해결 방법:
//일반적으로 ID만으로 비교하거나, 둘 다 같아야 한다면 AND 조건을 사용합니다:
//
//방법 1 (권장): ID만으로 비교
//```java
//return this.memberId == member.memberId;
//```
//
//방법 2: 둘 다 같아야 함
//```java
//return this.memberId == member.memberId && memberName.equals(member.memberName);
//```
//
//실무에서는 보통 고유 ID(Primary Key)만으로 비교합니다.
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• hashCode() - 객체의 해시코드 값을 반환, HashSet이 저장 위치 결정에 사용
//• equals(Object obj) - 두 객체가 같은지 비교, HashSet의 중복 판단에 사용
//• instanceof - 객체가 특정 클래스의 인스턴스인지 확인하는 연산자
//• 다운캐스팅(Downcasting) - 부모 타입을 자식 타입으로 변환
//└ (ChildClass)parentObject
//• 언박싱(Unboxing) - 래퍼 클래스를 기본형으로 변환
//└ Integer → int
//• @Override - 부모 클래스의 메서드를 재정의함을 명시
//
//============================================
//hashCode()와 equals()의 계약 규칙
//============================================
//Java에서는 hashCode()와 equals()를 오버라이드할 때 다음 규칙을 반드시 지켜야 합니다:
//
//1. equals()가 true이면, hashCode()도 같아야 함
// ```java
// if (obj1.equals(obj2)) {
//     obj1.hashCode() == obj2.hashCode(); // 반드시 참
// }
// ```
//
//2. hashCode()가 같다고 equals()가 true인 것은 아님
// (해시 충돌 가능)
//
//3. equals()로 같지 않은 객체는 다른 hashCode()를 가지는 것이 이상적
// (성능 향상)
//
//현재 코드 분석:
//• hashCode()는 memberId만 반환
//• equals()는 memberId OR memberName으로 비교
//→ 규칙 위반!
//
//예시:
//회원1: ID=1, 이름="홍길동" → hashCode()=1
//회원2: ID=2, 이름="홍길동" → hashCode()=2
//equals(회원1, 회원2) = true (이름이 같으므로)
//하지만 hashCode가 다름 (1 ≠ 2)
//→ 규칙 위반! equals()가 true인데 hashCode()가 다름
//
//올바른 구현:
//```java
//@Override
//public int hashCode() {
//  return memberId; // ID만 사용
//}
//
//@Override
//public boolean equals(Object obj) {
//  if (obj instanceof Day16_03_SolDeskMember) {
//      Day16_03_SolDeskMember member = (Day16_03_SolDeskMember)obj;
//      return this.memberId == member.memberId; // ID만 비교
//  }
//  return false;
//}
//```
//
//============================================
//equals() 메서드 개선 제안
//============================================
//더 안전한 equals() 구현:
//
//```java
//@Override
//public boolean equals(Object obj) {
//  if (this == obj) return true; // 같은 객체면 true
//  if (obj == null) return false; // null이면 false
//  if (getClass() != obj.getClass()) return false; // 다른 클래스면 false
//  
//  Day16_03_SolDeskMember member = (Day16_03_SolDeskMember) obj;
//  return this.memberId == member.memberId;
//}
//```
//
//개선 사항:
//• this == obj: 같은 객체 참조면 즉시 true (성능 최적화)
//• obj == null: null 체크 (NullPointerException 방지)
//• getClass() 비교: instanceof보다 정확한 타입 체크
//
//============================================
//toString() 분석
//============================================
//• 현재 구현:
//```java
//return memberName + " 회원님의 아이디는 " + memberId +"입니다.";
//```
//
//• 장점: 사용자 친화적인 메시지
//• 단점: 디버깅용으로는 부적합
//
//• 디버깅용 toString() (선택사항):
//```java
//@Override
//public String toString() {
//    return "SolDeskMember[id=" + memberId + ", name=" + memberName + "]";
//}
//```
//
//============================================
//실무 권장사항
//============================================
//• hashCode()와 equals()는 같은 필드를 기준으로 구현하세요
//• 일반적으로 고유 ID(Primary Key)만 사용합니다
//• OR 조건보다는 AND 조건이나 단일 필드 비교를 권장합니다
//• instanceof 사용 후 반드시 다운캐스팅해야 필드에 접근 가능합니다
//• null 체크를 추가하면 더 안전한 코드가 됩니다
//
//============================================
//코드 개선 최종안
//============================================
//```java
//@Override
//public int hashCode() {
//  return memberId;
//}
//
//@Override
//public boolean equals(Object obj) {
//  if (this == obj) return true;
//  if (obj == null || getClass() != obj.getClass()) return false;
//  Day16_03_SolDeskMember member = (Day16_03_SolDeskMember) obj;
//  return this.memberId == member.memberId;
//}
//
//@Override
//public String toString() {
//  return "SolDeskMember[id=" + memberId + ", name=" + memberName + "]";
//}
//```
//
//============================================
//막혔던 부분
//============================================
//• 다운캐스팅과 언박싱의 차이
//→ 검색어: "Java 다운캐스팅 vs 언박싱", "타입 변환 종류"
//
//• hashCode()와 equals()의 계약 규칙
//→ 검색어: "Java hashCode equals 규칙", "hashCode equals contract"
//
//• OR 조건 사용 시 문제점
//→ 검색어: "equals 메서드 구현 주의사항", "HashSet 중복 제거 원리"

