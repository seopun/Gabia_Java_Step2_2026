//#{} #put #treemap
package chapter15.treemap;

import java.util.Comparator;
import java.util.TreeMap;

public class Day18_02_TreeMapComparator {

	public static void main(String[] args) {

		//Comparator 사용: key내림차순
		TreeMap<Integer, Integer> scoreMap =
				new TreeMap<>(Comparator.reverseOrder());
		
		scoreMap.put(1003, 85);
		scoreMap.put(1002, 88);
		scoreMap.put(1001, 90);

		System.out.println("전체 출력: "+scoreMap);
		
		//TreeMap 메서드
		System.out.println("가장 큰 학생 번호: "+scoreMap.firstKey());
		System.out.println("가장 작은 학생 번호: "+scoreMap.lastKey());
	}

}
// 얘는 왜 {}에 값이 담기는 거임?
//Multiple markers at this line
///- Syntax error on token "scoreMap", delete this token
///- The method firstKey() is undefined for the type String
// 아 +가 없었네

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day18_02_TreeMapComparator.java
//주제: Comparator를 이용한 TreeMap 내림차순 정렬 및 최대/최소 키 조회
//작성일: 2026년 1월 14일
//============================================
//
//[코드 핵심 개념 - Comparator.reverseOrder()와 TreeMap 특수 메서드]
//→ TreeMap은 기본적으로 키를 오름차순 정렬하지만, 생성 시 Comparator를 전달하면 정렬 기준을 변경할 수 있습니다.
//→ firstKey()와 lastKey()는 TreeMap의 Red-Black Tree 구조를 활용해 최소/최대 키를 O(log n) 시간에 조회합니다.
//
//1. "얘는 왜 {}에 값이 담기는 거임?"
//→ 판단: (맞음)
//→ 설명: TreeMap을 System.out.println()으로 출력하면 자동으로 {key=value, key=value} 형태의 문자열로 변환됩니다.
// 이는 TreeMap이 AbstractMap 클래스의 toString() 메서드를 상속받기 때문입니다.
// 내부적으로 entrySet()을 순회하면서 모든 키-값 쌍을 {중괄호}로 감싸 출력합니다.
// 실무에서는 디버깅 시 Map의 전체 내용을 빠르게 확인하는 용도로 자주 사용됩니다.
// 예: {1003=85, 1002=88, 1001=90} → 내림차순으로 정렬된 상태
//→ 관련 코드: System.out.println("전체 출력: "+scoreMap);
//
//2. "아 +가 없었네"
//→ 판단: (맞음)
//→ 설명: 문자열 연결 연산자 +가 누락되면 컴파일 오류가 발생합니다.
// "가장 큰 학생 번호: " scoreMap.firstKey()처럼 쓰면
// "Syntax error on token 'scoreMap', delete this token" 에러가 발생하며,
// 자바 컴파일러는 문자열 리터럴 뒤에 바로 식별자가 오는 것을 허용하지 않습니다.
// + 연산자로 연결하면 firstKey()의 반환값(Integer)이 자동으로 String으로 변환되어 문자열 결합이 이루어집니다.
// 실무에서는 이런 단순 실수를 IDE의 자동 완성과 문법 체크로 방지할 수 있습니다.
//→ 관련 코드: System.out.println("가장 큰 학생 번호: "+scoreMap.firstKey());
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• Comparator.reverseOrder() - 자연 순서(오름차순)의 반대인 내림차순 Comparator를 반환
//└ 어원: reverse(역순) + order(순서), 기본 정렬을 뒤집음
//• firstKey() - TreeMap에서 현재 가장 작은 키를 반환
//└ 정렬 기준에 따라 달라짐: 오름차순이면 최솟값, 내림차순이면 최댓값
//• lastKey() - TreeMap에서 현재 가장 큰 키를 반환
//└ 정렬 기준에 따라 달라짐: 오름차순이면 최댓값, 내림차순이면 최솟값
//• firstEntry() - 가장 작은 키-값 쌍(Map.Entry)을 반환
//• lastEntry() - 가장 큰 키-값 쌍(Map.Entry)을 반환
//• toString() - 객체를 문자열로 변환하는 메서드, TreeMap은 {key=value} 형태로 출력
//
//============================================
//막혔던 부분
//============================================
//• "얘는 왜 {}에 값이 담기는 거임?"
//→ 검색어: "Java TreeMap toString 출력", "TreeMap print format", "Map 중괄호 출력"
//
//• "아 +가 없었네 (문자열 연결 연산자 누락)"
//→ 검색어: "Java string concatenation operator", "문자열 + 연산자", "Syntax error on token delete this token"
