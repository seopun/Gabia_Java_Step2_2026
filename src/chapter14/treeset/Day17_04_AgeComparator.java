//#
package chapter14.treeset;

import java.util.Comparator;

public class Day17_04_AgeComparator implements Comparator<Day17_04_Employee> {

	@Override
	public int compare(Day17_04_Employee e1, Day17_04_Employee e2) {
		return Integer.compare(e1.age(), e2.age());
	}

}

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day17_04_AgeComparator.java
//주제: Comparator 구현을 통한 나이 기준 정렬
//작성일: 2026년 1월 13일
//============================================
//
//[코드 핵심 개념 - Comparator로 나이 기준 정렬]
//→ Employee 객체를 나이 기준으로 정렬하는 Comparator를 구현했습니다.
//→ Integer.compare()로 안전한 정수 비교를 수행했습니다.
//
//(주석 없음)
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• e1.age() / e2.age() - Employee의 age 필드를 반환하는 메서드
//└ record 또는 일반 클래스의 getter 메서드
//• Integer.compare(int x, int y) - 안전한 정수 비교
//└ 오버플로우 방지
//============================================
//보충 개념
//============================================
//• age() 메서드는 Employee 클래스에 정의되어 있어야 합니다
//- record 타입: 자동 생성
//- 일반 클래스: public int age() { return age; } 구현 필요
//
//• 사용 예시
//Collections.sort(employees, new Day17_04_AgeComparator());
//또는
//employees.sort(new Day17_04_AgeComparator());
