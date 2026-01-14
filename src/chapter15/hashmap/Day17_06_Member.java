//#
package chapter15.hashmap;

public record Day17_06_Member(int memberId, String memberName) {

	@Override
	public String toString() {

		return "Member [memberId=" + memberId + ", memberName=" + memberName + "]";
	}

	
}
// 근데 생각해보면 return 값이 ""네.

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day17_06_Member.java
//주제: record + toString 오버라이드
//작성일: 2026년 1월 13일
//============================================
//
//[코드 핵심 개념 - record와 문자열 반환]
//→ record로 멤버 데이터 클래스를 간결하게 정의했습니다.
//→ toString()을 오버라이드하여 출력 형식을 커스터마이징했습니다.
//
//1. "근데 생각해보면 return 값이 ""네."
//→ 판단: (거칠지만 맞음)
//→ 설명: 자바에서 toString()의 반환 타입은 항상 String입니다.
//문자열 리터럴은 "..." 형태이므로, toString 구현부에서 "Member [memberId=..., memberName=...]처럼 문자열을 반환하는 것이 맞습니다.
//System.out.println(member) 호출 시, println이 내부에서 member.toString()을 호출하여 이 문자열을 출력합니다.
//→ 관련 코드: public String toString() { return "Member [memberId=" + memberId + ", memberName=" + memberName + "]"; }
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//- record - 불변 데이터 클래스 문법, 필드/생성자/getter/toString 자동 생성.
//- toString() - 객체를 사람이 읽을 수 있는 문자열로 표현하는 메서드.
//- 문자열 리터럴 - "..." 형태로 작성하며, toString의 반환값으로 자주 사용됨.