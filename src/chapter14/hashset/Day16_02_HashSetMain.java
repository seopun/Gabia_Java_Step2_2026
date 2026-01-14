//#
package chapter14.hashset;

import java.util.HashSet;
import java.util.Set;

public class Day16_02_HashSetMain {

	public static void main(String[] args) {

		Set<String> hashSet = new HashSet<String>();
		
		//요소 추가
		hashSet.add("Apple");
		hashSet.add("Banana");
		hashSet.add("Orange");
		
		hashSet.add("Apple");
		
		System.out.println("HashSet: "+hashSet);
		
		if(hashSet.contains("Banana")) {
			System.out.println("Banana is in the HahSet");
		}
		
		//요소 삭제
		hashSet.remove("Orange");
		System.out.println("HashSet: "+hashSet);
		
		
	}

}
//중복이 안 되므로 Apple이 2개가 들어가도 한 개만 출력됨.
//contains는 뭐지? hashSet만의 문법인가?

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day16_02_HashSetMain.java
//주제: HashSet의 기본 메서드 (add, contains, remove)
//작성일: 2026년 1월 12일
//============================================
//
//[코드 핵심 개념 - HashSet 기본 연산]
//→ HashSet은 중복을 허용하지 않는 Set 인터페이스의 대표적인 구현 클래스입니다.
//→ contains() 메서드로 요소의 존재 여부를 O(1) 시간에 확인할 수 있습니다.
//
//1. "중복이 안 되므로 Apple이 2개가 들어가도 한 개만 출력됨."
//→ 판단: (맞음)
//→ 설명: Set의 가장 핵심적인 특징입니다.
// 
// 동작 과정:
// 1) hashSet.add("Apple"); 첫 번째 호출 → true 반환, Apple 추가됨
// 2) hashSet.add("Apple"); 두 번째 호출 → false 반환, 추가 안 됨
// 
// 내부 동작:
// • "Apple".hashCode()를 계산하여 저장 위치 결정
// • 같은 해시코드가 있으면 equals()로 동등성 재확인
// • 완전히 동일하면 추가하지 않음
// 
// 실행 결과:
// HashSet: [Apple, Orange, Banana]
// (중복된 Apple은 출력되지 않음, 순서는 무작위)
//→ 관련 코드: hashSet.add("Apple"); (두 번 호출)
//
//2. "contains는 뭐지? hashSet만의 문법인가?"
//→ 판단: (오해)
//→ 설명: contains()는 HashSet만의 메서드가 아니라, Set 인터페이스에 정의된 메서드입니다.
// 따라서 HashSet, TreeSet, LinkedHashSet 등 모든 Set 구현체에서 사용할 수 있습니다.
// 
// 메서드 시그니처:
// ```java
// boolean contains(Object o)
// ```
// 
// 동작:
// • 지정한 요소가 Set에 존재하면 true 반환
// • 존재하지 않으면 false 반환
// • HashSet의 경우 O(1) 시간복잡도 (매우 빠름)
// 
// 내부 동작 (HashSet):
// 1) 매개변수의 hashCode()를 계산
// 2) 해당 해시코드로 저장된 버킷 찾기
// 3) equals()로 동등성 확인
// 4) 일치하면 true, 아니면 false
// 
// 다른 컬렉션에서도 사용:
// ```java
// ArrayList<String> list = new ArrayList<>();
// list.contains("Apple"); // ArrayList도 contains() 있음 (O(n))
// 
// TreeSet<String> tree = new TreeSet<>();
// tree.contains("Apple"); // TreeSet도 contains() 있음 (O(log n))
// ```
// 
// 실무 활용:
// • 중복 체크: 사용자 ID가 이미 존재하는지 확인
// • 권한 검증: 특정 권한이 허용 목록에 있는지 확인
// • 필터링: 차단 목록에 포함된 단어인지 확인
//→ 관련 코드: if(hashSet.contains("Banana"))
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• Set.add(E element) - 요소 추가, 중복이면 false 반환하고 추가 안 함
//• Set.contains(Object o) - 요소 존재 여부 확인, boolean 반환
//└ contains: "포함하다"라는 뜻
//• Set.remove(Object o) - 지정한 요소 제거, 제거 성공 시 true 반환
//• HashSet - 해시 테이블 기반 Set 구현, 빠른 성능(O(1))
//• Set 인터페이스 - Collection 인터페이스를 상속, 중복 불허가 특징
//• 해시코드(hashCode) - 객체를 식별하는 정수값
//• O(1) - 상수 시간, 데이터 크기와 무관하게 일정한 시간
//
//============================================
//HashSet 주요 메서드 전체 정리
//============================================
//| 메서드 | 반환 타입 | 설명 | 시간복잡도 |
//|--------|----------|------|-----------|
//| add(E e) | boolean | 요소 추가 | O(1) |
//| remove(Object o) | boolean | 요소 제거 | O(1) |
//| contains(Object o) | boolean | 요소 존재 확인 | O(1) |
//| size() | int | 요소 개수 반환 | O(1) |
//| isEmpty() | boolean | 비어있는지 확인 | O(1) |
//| clear() | void | 모든 요소 제거 | O(n) |
//| iterator() | Iterator | 반복자 반환 | O(1) |
//
//============================================
//코드 상세 분석
//============================================
//• Set<String> hashSet = new HashSet<String>();
//→ 인터페이스 타입으로 선언 (유연성 확보)
//→ String 타입만 저장 가능
//
//• hashSet.add("Apple"); (첫 번째)
//→ "Apple"이 추가됨, true 반환
//
//• hashSet.add("Apple"); (두 번째)
//→ 이미 존재하므로 추가 안 됨, false 반환
//→ Set의 크기는 여전히 3개 유지
//
//• if(hashSet.contains("Banana"))
//→ "Banana"가 Set에 있는지 확인
//→ 있으므로 true 반환, if문 실행
//→ O(1) 시간에 확인 (매우 빠름)
//
//• hashSet.remove("Orange");
//→ "Orange" 제거
//→ 제거 성공 시 true 반환
//→ 이후 Set: [Apple, Banana]
//
//============================================
//contains() 메서드 활용 예시
//============================================
//1. 조건부 추가
// ```java
// if (!hashSet.contains("Grape")) {
//     hashSet.add("Grape");
//     System.out.println("Grape 추가됨");
// }
// ```
//
//2. 여러 항목 확인
// ```java
// String[] fruits = {"Apple", "Mango", "Banana"};
// for (String fruit : fruits) {
//     if (hashSet.contains(fruit)) {
//         System.out.println(fruit + " 존재함");
//     }
// }
// ```
//
//3. 교집합 확인 (두 Set이 공통 요소를 가지는지)
// ```java
// Set<String> setA = new HashSet<>(Arrays.asList("A", "B", "C"));
// Set<String> setB = new HashSet<>(Arrays.asList("C", "D", "E"));
// 
// for (String item : setA) {
//     if (setB.contains(item)) {
//         System.out.println("공통 요소: " + item);
//     }
// }
// ```
//
//============================================
//ArrayList.contains() vs HashSet.contains()
//============================================
//| 특징 | ArrayList | HashSet |
//|------|-----------|---------|
//| 시간복잡도 | O(n) | O(1) |
//| 동작 방식 | 처음부터 순차 탐색 | 해시코드로 즉시 찾기 |
//| 성능 | 느림 (요소가 많을수록) | 매우 빠름 |
//| 사용 상황 | 순서 중요, 중복 허용 | 빠른 검색, 중복 불필요 |
//
//예시:
//1만 개 데이터에서 특정 요소 찾기
//• ArrayList: 평균 5천 번 비교 필요
//• HashSet: 1~2번 비교로 완료
//
//============================================
//코드 개선 제안
//============================================
//1. add() 반환값 활용
// 현재: hashSet.add("Apple"); (반환값 무시)
// 개선:
// ```java
// if (hashSet.add("Apple")) {
//     System.out.println("Apple 추가됨");
// } else {
//     System.out.println("Apple 이미 존재");
// }
// ```
//
//2. remove() 반환값 확인
// 현재: hashSet.remove("Orange"); (반환값 무시)
// 개선:
// ```java
// if (hashSet.remove("Orange")) {
//     System.out.println("Orange 제거됨");
// } else {
//     System.out.println("Orange 없음");
// }
// ```
//
//3. 향상된 for 루프로 전체 출력
// ```java
// System.out.println("전체 과일:");
// for (String fruit : hashSet) {
//     System.out.println("- " + fruit);
// }
// ```
//
//============================================
//실무 활용 사례
//==========================================
