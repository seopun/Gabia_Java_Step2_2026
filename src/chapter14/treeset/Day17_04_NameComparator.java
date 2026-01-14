//#
package chapter14.treeset;

import java.util.Comparator;

public class Day17_04_NameComparator implements Comparator<Day17_04_Employee> {

	@Override
	public int compare(Day17_04_Employee e1, Day17_04_Employee e2) {
		// TODO Auto-generated method stub
		return e1.name().compareToIgnoreCase(e2.name());
	}

}

//compareTo랑 compareToIgnoreCase는 또 뭐가 다른 거임?
//The method compare(Employee, Employee) of type NameComparator must override or implement a supertype 
//method 는 또 뭐지.

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day17_04_NameComparator.java
//주제: Comparator 구현을 통한 이름 기준 정렬
//작성일: 2026년 1월 13일
//============================================
//
//[코드 핵심 개념 - Comparator로 이름 기준 대소문자 무시 정렬]
//→ Employee 객체를 이름 기준으로 정렬하되, 대소문자를 무시하도록 구현했습니다.
//→ compareToIgnoreCase()를 사용해 사용자 입력값 비교에 적합한 방식으로 구현했습니다.
//
//1. "compareTo랑 compareToIgnoreCase는 또 뭐가 다른 거임?"
//→ 판단: (맞음 - 핵심 질문)
//→ 설명: compareTo()는 대소문자를 구분하고, compareToIgnoreCase()는 무시합니다.
//       
//       [compareTo()]
//       - "Alice".compareTo("alice") → 음수 (대문자 A가 소문자 a보다 작음)
//       - "HELLO".compareTo("hello") → 음수 (다른 문자열로 판단)
//       
//       [compareToIgnoreCase()]
//       - "Alice".compareToIgnoreCase("alice") → 0 (같은 문자열)
//       - "HELLO".compareToIgnoreCase("hello") → 0 (같은 문자열)
//       
//       실무에서 사용자 이름 정렬 시 compareToIgnoreCase()를 자주 사용합니다.
//       "alice"와 "Alice"를 같은 사람으로 인식해야 하는 경우가 많기 때문입니다.
//→ 관련 코드: e1.name().compareToIgnoreCase(e2.name())
//
//2. "The method compare(Employee, Employee) of type NameComparator must override or implement a supertype method 는 또 뭐지."
//→ 판단: (맞음)
//→ 설명: 이 에러는 Comparator 인터페이스를 찾지 못했을 때 발생합니다.
//       현재 코드에는 import java.util.Comparator;가 있으므로 에러가 발생하지 않습니다.
//       만약 이 에러가 뜬다면 import가 누락되었거나, Employee 타입 불일치가 원인입니다.
//       Day17_04_Employee와 Employee를 혼용했는지 확인이 필요합니다.
//→ 관련 코드: implements Comparator<Day17_04_Employee>
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• compareTo(String str) - 대소문자 구분하여 문자열 비교
//└ "A" < "a" (대문자가 소문자보다 ASCII 값이 작음)
//• compareToIgnoreCase(String str) - 대소문자 무시하고 문자열 비교
//└ "A" == "a" (같은 문자로 취급)
//============================================
//보충 개념
//============================================
//• 실무 선택 기준
//- 정확한 문자열 비교 필요: compareTo()
//- 사용자 입력값 비교: compareToIgnoreCase()
//
//• 반환값 규칙 (둘 다 동일)
//- 0: 같음
//- 음수: 첫 번째가 사전순으로 앞
//- 양수: 첫 번째가 사전순으로 뒤
