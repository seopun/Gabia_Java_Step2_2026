//#
package chapter15.hashmap;

public class Day17_07_Student {

	public int sno;
	public String name;

	public Day17_07_Student(int sno, String name) {
		this.sno = sno;
		this.name = name;
	}

	@Override
	public int hashCode() {
		return sno + name.hashCode();
	}

	@Override
	public boolean equals(Object obj) {

		if(obj instanceof Day17_07_Student) {
		Day17_07_Student student = (Day17_07_Student)obj; //다운캐스팅
		return (sno == student.sno) && (name.equals(student.name));	
		}
		
		return false;
	}

	@Override
	public String toString() {
		return "Student [sno=" + sno + ", name=" + name + "]";
	}

}
// + name.hashCode()는 왜 필요한 거야. 아까부터 설명을 하나도 안 듣고 있네. 나란 녀석.
// equals는 boolean으로 강제 고정인가? return값이 true랑 false가 같이 없으면 오류가 나는 듯

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day17_07_Student.java
//주제: hashCode/equals 오버라이드와 동등성 비교
//작성일: 2026년 1월 13일
//============================================
//
//[코드 핵심 개념 - 해시 기반 컬렉션에서의 동등성]
//→ Student 객체를 HashMap/HashSet 등에 key나 요소로 쓸 수 있도록 hashCode와 equals를 오버라이드했습니다.
//→ sno와 name 두 필드가 같으면 같은 학생으로 취급되도록 동등성 기준을 정의했습니다.
//
//1. "+ name.hashCode()는 왜 필요한 거야. 아까부터 설명을 하나도 안 듣고 있네. 나란 녀석."
//→ 판단: (거칠지만 맞음)
//→ 설명: hashCode()는 "객체의 내용 → 정수값"으로 매핑하는 함수입니다.
//
//[왜 sno만 쓰지 않고 name.hashCode()를 더하나]
//- sno만 쓰면 학번이 같으면 모두 같은 해시값을 갖게 됩니다.
//- sno와 name을 함께 사용하면 충돌 가능성을 줄일 수 있습니다.
//- 해시 기반 컬렉션(HashMap, HashSet)은 hashCode가 고르게 퍼질수록 성능이 좋아집니다.
//
//[중요한 규칙]
//- equals가 true인 두 객체는 반드시 같은 hashCode를 가져야 합니다.
//- 지금 equals는 sno와 name 둘 다를 비교하므로, hashCode도 둘 다를 반영해야 일관성이 맞습니다.
//- sno만 사용하면 sno만 같고 name이 다른 객체도 같은 hashCode를 갖게 되어 충돌이 늘어납니다.
//
//더 좋은 구현은 보통 곱셈을 섞습니다:
//return 31 * sno + name.hashCode();
//→ 관련 코드: @Override public int hashCode() { return sno + name.hashCode(); }
//
//2. "equals는 boolean으로 강제 고정인가? return값이 true랑 false가 같이 없으면 오류가 나는 듯"
//→ 판단: (맞음)
//→ 설명: equals 메서드의 시그니처는 다음으로 고정입니다.
//public boolean equals(Object obj)
//
//[왜 boolean인가]
//- equals의 목적은 "같다/다르다" 두 가지뿐입니다.
//- 호출하는 쪽에서 if (a.equals(b)) 처럼 조건문에 바로 쓸 수 있습니다.
//
//[return이 true/false 둘 다 있어야 하는 이유]
//- 모든 실행 경로가 boolean 값을 반환해야 합니다.
//- if 블록 안에서만 true를 반환하고, 나머지 경로에서 return이 없으면 컴파일 에러가 납니다.
//
//현재 구현은:
//- 같은 타입이면 비교 후 true/false 반환
//- 다른 타입이면 마지막에 false 반환
//→ 모든 경로가 boolean을 반환하기 때문에 올바른 구현입니다.
//→ 관련 코드: public boolean equals(Object obj) { ... return false; }
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//- hashCode() - 객체를 해시 기반 컬렉션에서 사용할 때 버킷 위치를 결정하는 정수값
//└ equals가 true면 hashCode도 반드시 같아야 함
//- equals(Object obj) - 논리적 동등성 비교 메서드
//└ == 은 주소 비교, equals는 내용 비교
//- instanceof - 런타임에 타입 체크
//└ obj instanceof Day17_07_Student
//- 다운캐스팅 - 부모 타입(Object)을 자식 타입(Student)으로 캐스팅
//└ Day17_07_Student student = (Day17_07_Student) obj;
//============================================
//보충 개념
//============================================
//- hashCode 구현 패턴 (실무에서 많이 쓰는 형태)
//@Override
//public int hashCode() {
//int result = Integer.hashCode(sno);
//result = 31 * result + name.hashCode();
//return result;
//}
//
//- equals 구현 패턴 요약
//1) this == obj 이면 true
//2) obj가 null이면 false
//3) getClass() 또는 instanceof로 타입 체크
//4) 필드들 비교 (==, equals 조합)
//
//- 왜 hashCode/equals를 같이 오버라이드해야 하는가
//- HashSet, HashMap은 먼저 hashCode로 후보를 좁히고, 그 안에서 equals로 최종 비교합니다.
//- 둘이 일관되지 않으면 "분명 같은 객체인데 Set에 두 번 들어가는" 버그가 생길 수 있습니다.