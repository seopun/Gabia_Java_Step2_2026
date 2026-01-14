//#오후 수업 시작
//#HashSet #TreeSet #Random 
package chapter14.hashset;

import java.util.HashSet;
import java.util.Random;
import java.util.TreeSet;

public class Day16_01_LottohashMain {

	public static void main(String[] args) {

		//HashSet<Integer> lotto = new HashSet<Integer>();
		TreeSet<Integer> lotto = new TreeSet<Integer>();
		
		while (true) {
			int v = new Random().nextInt(45) + 1; //생각해보면 Random은 class인데 기본형을 반환하네.
			
			lotto.add(v); // Integer. v는 int이므로 오토박싱.
			
			if(lotto.size() >= 6) {
				break;
			}//if
			
		} // while

		System.out.println(lotto);
		
		
	}// main

}// class
// 주소 개념. 중복 허용은 아예 안 한다.
// 트리셋은 뭐지? 정렬 구조에서 많이 쓰인다고.
// 오, 중복체크가 알아서 되네. 근데 출력 양식은 왜 [...]이지? 대괄호는 따로 안 썼는데.
// 오, 트리셋은 정렬까지 알아서 된다. 컴페어투?가 내장되어 있다?

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day16_01_LottohashMain.java
//주제: HashSet과 TreeSet을 활용한 로또 번호 생성
//작성일: 2026년 1월 12일
//============================================
//
//[코드 핵심 개념 - Set 인터페이스와 중복 제거]
//→ Set은 중복을 허용하지 않고 순서를 보장하지 않는 자료구조입니다.
//→ HashSet은 빠른 성능(O(1)), TreeSet은 자동 정렬 기능을 제공합니다.
//
//1. "주소 개념. 중복 허용은 아예 안 한다."
//→ 판단: (거칠지만 맞음)
//→ 설명: Set은 수학의 집합 개념을 구현한 것으로, 중복을 절대 허용하지 않습니다.
// 
// "주소 개념"의 의미:
// HashSet은 객체의 해시코드(hashCode)를 기반으로 저장 위치를 결정합니다.
// 해시코드는 객체를 식별하는 고유한 숫자값으로, 메모리 주소와 유사한 역할을 합니다.
// 
// 중복 체크 과정:
// 1) add() 호출 시 객체의 hashCode()를 계산
// 2) 동일한 해시코드가 있는지 확인
// 3) 해시코드가 같으면 equals()로 실제 동등성 확인
// 4) 완전히 동일하면 추가하지 않음 (중복 제거)
// 
// 코드에서의 동작:
// 로또 번호 6이 두 번 생성되어도 Set에는 하나만 저장됩니다.
// 따라서 while 루프가 6개가 될 때까지 계속 반복됩니다.
//→ 관련 코드: lotto.add(v);
//
//2. "트리셋은 뭐지? 정렬 구조에서 많이 쓰인다고."
//→ 판단: (맞음)
//→ 설명: TreeSet은 Red-Black Tree(이진 탐색 트리의 일종) 구조로 데이터를 저장하는 Set입니다.
// 
// TreeSet의 특징:
// • 자동 정렬: 요소를 추가하면 자동으로 오름차순 정렬됩니다
// • 정렬 기준: Comparable 인터페이스의 compareTo() 메서드 사용
// • 성능: 추가/삭제/검색이 O(log n) 시간복잡도
// • null 불가: null을 저장할 수 없습니다 (비교가 불가능하므로)
// 
// 이진 탐색 트리 구조:
// 각 노드는 왼쪽 자식(작은 값)과 오른쪽 자식(큰 값)을 가집니다.
// 예) 5를 추가하고 3을 추가하면 3은 5의 왼쪽에,
//     7을 추가하면 5의 오른쪽에 위치합니다.
// 
// 사용 사례:
// • 범위 검색: 10~20 사이의 값 찾기 (subSet 메서드)
// • 최소/최대값: first(), last() 메서드로 O(log n)에 조회
// • 순위 검색: 정렬된 상태에서 n번째 요소 찾기
// • 로또 번호: 자동으로 오름차순 정렬되어 출력 (현재 코드의 목적)
//→ 관련 코드: TreeSet<Integer> lotto = new TreeSet<Integer>();
//
//3. "생각해보면 Random은 class인데 기본형을 반환하네."
//→ 판단: (맞음, 좋은 관찰)
//→ 설명: Random 클래스는 객체이지만, 성능과 편의성을 위해 기본형을 반환하도록 설계되었습니다.
// 
// Random 클래스의 메서드들:
// • nextInt() → int 기본형 반환
// • nextLong() → long 기본형 반환
// • nextDouble() → double 기본형 반환
// • nextBoolean() → boolean 기본형 반환
// 
// 왜 기본형을 반환할까?
// 1) 성능: Integer 객체를 생성하는 것보다 int를 반환하는 것이 훨씬 빠릅니다
// 2) 편의성: 난수는 대부분 계산에 바로 사용되므로 기본형이 더 편리합니다
// 3) 메모리: 매번 객체를 생성하면 메모리 부담이 큽니다
// 
// 현재 코드:
// int v = new Random().nextInt(45) + 1;
// nextInt(45)는 0~44 사이의 int를 반환하므로, +1을 해서 1~45 범위로 조정합니다.
// 
// 개선 사항:
// 매번 new Random()을 생성하는 것은 비효율적입니다.
// Random 객체를 while 밖에서 한 번만 생성하는 것이 권장됩니다.
//→ 관련 코드: int v = new Random().nextInt(45) + 1;
//
//4. "Integer. v는 int이므로 오토박싱."
//→ 판단: (맞음)
//→ 설명: v는 int(기본 타입)이고, TreeSet<Integer>는 Integer(참조 타입)만 저장할 수 있습니다.
// 따라서 오토박싱(auto-boxing)이 자동으로 발생합니다.
// 
// 오토박싱 과정:
// ```java
// int v = 5;               // 기본 타입
// lotto.add(v);            // 내부적으로 Integer.valueOf(v) 호출
// // 실제로는 lotto.add(Integer.valueOf(5));
// ```
// 
// 반대 과정 (언박싱):
// ```java
// Integer obj = 10;
// int num = obj;           // 자동으로 obj.intValue() 호출
// ```
// 
// 참고:
// TreeSet<Integer>에는 null을 추가할 수 없습니다.
// null은 다른 값과 비교할 수 없어서 NullPointerException이 발생합니다.
//→ 관련 코드: lotto.add(v);
//
//5. "오, 중복체크가 알아서 되네. 근데 출력 양식은 왜 [...]이지? 대괄호는 따로 안 썼는데."
//→ 판단: (질문/학습 필요)
//→ 설명: 중복 체크는 Set의 핵심 기능이며, 대괄호는 toString() 메서드의 기본 형식입니다.
// 
// 중복 체크 자동화:
// Set은 중복을 허용하지 않으므로, add()가 자동으로 중복을 체크합니다.
// add()의 반환값:
// • true: 새로운 요소가 추가됨
// • false: 이미 존재하여 추가되지 않음
// 
// 현재 코드에서는 반환값을 사용하지 않지만, 다음과 같이 활용할 수 있습니다:
// ```java
// if (lotto.add(v)) {
//     System.out.println(v + " 추가됨");
// } else {
//     System.out.println(v + " 중복!");
// }
// ```
// 
// 대괄호 출력:
// System.out.println(lotto)는 내부적으로 lotto.toString()을 호출합니다.
// TreeSet의 toString()은 AbstractCollection에서 상속받은 메서드로,
// [요소1, 요소2, 요소3] 형식으로 출력하도록 구현되어 있습니다.
// 
// 실행 예시:
// ```
//[1][2][3][4][5][6]
// ```
// 
// 다른 형식으로 출력하려면:
// ```java
// for (Integer num : lotto) {
//     System.out.print(num + " ");
// }
// // 출력: 3 12 23 31 38 42
// ```
//→ 관련 코드: System.out.println(lotto);
//
//6. "오, 트리셋은 정렬까지 알아서 된다. 컴페어투?가 내장되어 있다?"
//→ 판단: (맞음)
//→ 설명: TreeSet은 Comparable 인터페이스의 compareTo() 메서드를 사용하여 자동 정렬합니다.
// 
// 정렬 메커니즘:
// TreeSet에 요소를 추가할 때마다 compareTo()를 호출하여 올바른 위치를 찾습니다.
// 
// Integer의 compareTo():
// Integer 클래스는 Comparable<Integer>를 구현하고 있어서,
// compareTo() 메서드가 이미 내장되어 있습니다.
// • this < other → 음수 반환 (왼쪽에 위치)
// • this == other → 0 반환 (동일)
// • this > other → 양수 반환 (오른쪽에 위치)
// 
// 예시:
// ```java
// Integer.valueOf(5).compareTo(Integer.valueOf(3));  // 2 (양수, 5 > 3)
// Integer.valueOf(3).compareTo(Integer.valueOf(5));  // -2 (음수, 3 < 5)
// ```
// 
// 커스텀 정렬:
// 내림차순으로 정렬하려면 Comparator를 제공할 수 있습니다:
// ```java
// TreeSet<Integer> lotto = new TreeSet<>(Collections.reverseOrder());
// // 또는
// TreeSet<Integer> lotto = new TreeSet<>((a, b) -> b - a);
// ```
// 
// 실무 활용:
// • 순위 시스템: 점수를 자동 정렬하여 순위 산출
// • 시간순 데이터: 날짜/시간을 자동 정렬
// • 사전순 정렬: 문자열을 자동으로 알파벳 순서로 정렬
// • 실시간 최소/최대값: first(), last()로 빠르게 조회
//→ 관련 코드: TreeSet<Integer> lotto = new TreeSet<Integer>();
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• Set - 중복을 허용하지 않고 순서를 보장하지 않는 컬렉션 인터페이스
//• HashSet - 해시 테이블 기반, 빠른 성능(O(1)), 순서 없음
//• TreeSet - Red-Black Tree 기반, 자동 정렬(O(log n))
//• Set.add(E element) - 요소 추가, 중복이면 false 반환
//• hashCode() - 객체를 식별하는 정수값 반환
//• Comparable - compareTo() 메서드를 정의하는 인터페이스
//• compareTo() - 두 객체를 비교하여 순서 결정 (음수/0/양수)
//• Random.nextInt(int bound) - 0부터 bound-1까지의 난수 반환 (기본형 int)
//• 오토박싱(Auto-boxing) - 기본 타입을 자동으로 래퍼 클래스로 변환
//└ int → Integer, double → Double 등
//• toString() - 객체를 문자열로 표현, 컬렉션은 [요소1, 요소2] 형식
//
//============================================
//HashSet vs TreeSet 상세 비교
//============================================
//| 특징 | HashSet | TreeSet |
//|------|---------|---------|
//| 자료구조 | 해시 테이블 | Red-Black Tree |
//| 순서 보장 | X (무작위) | O (오름차순) |
//| 성능(추가) | O(1) 상수시간 | O(log n) 로그시간 |
//| 성능(검색) | O(1) 상수시간 | O(log n) 로그시간 |
//| null 허용 | O (1개만) | X (NullPointerException) |
//| 정렬 필요 | X | O (Comparable/Comparator) |
//| 메모리 사용 | 적음 | 많음 (트리 구조) |
//| 사용 사례 | 중복 제거, 빠른 검색 | 정렬된 데이터, 범위 검색 |
//
//============================================
//코드 개선 제안
//============================================
//1. Random 객체를 재사용
// 현재: new Random().nextInt(45) (매번 생성)
// 개선:
// ```java
// Random random = new Random();
// while (true) {
//     int v = random.nextInt(45) + 1;
//     lotto.add(v);
//     if(lotto.size() >= 6) break;
// }
// ```
//
//2. while 조건문 개선
// 현재: while(true) + if문으로 탈출
// 개선:
// ```java
// Random random = new Random();
// while (lotto.size() < 6) {
//     int v = random.nextInt(45) + 1;
//     lotto.add(v);
// }
// ```
//
//3. Stream API 활용 (Java 8+, 고급)
// ```java
// TreeSet<Integer> lotto = new Random()
//     .ints(1, 46)           // 1~45 범위
//     .distinct()            // 중복 제거
//     .limit(6)              // 6개만
//     .boxed()               // Integer로 변환
//     .collect(Collectors.toCollection(TreeSet::new));
// System.out.println(lotto);
// ```
//
//4. 출력 형식 개선
// 현재: [3, 12, 23, 31, 38, 42]
// 개선:
// ```java
// System.out.print("로또 번호: ");
// String result = lotto.toString().replaceAll("[\\[\\]]", "");
// System.out.println(result);
// // 출력: 로또 번호: 3, 12, 23, 31, 38, 42
// ```
//
//============================================
//Set 선택 가이드
//============================================
//• HashSet 사용:
//- 단순 중복 제거가 목적
//- 순서가 중요하지 않음
//- 최대한 빠른 성능 필요
//예) 사용자 ID 중복 체크, 단어 중복 제거
//
//• TreeSet 사용:
//- 자동 정렬이 필요함
//- 범위 검색이 필요함 (subSet, headSet, tailSet 메서드)
//- 최소/최대값을 자주 찾음 (first, last)
//예) 로또 번호, 순위 시스템, 정렬된 로그
//
//• LinkedHashSet 사용:
//- 삽입 순서를 유지하고 싶음
//- 중복 제거도 필요함
//예) 방문 기록 (중복 제거 + 순서 유지)
//
//============================================
//실무 권장사항
//============================================
//• 대부분의 경우 HashSet이 적합합니다 (빠름)
//• 정렬이 필요하면 TreeSet 사용
//• Random 객체는 재사용하세요 (성능)
//• Stream API로 더 간결하게 작성 가능 (Java 8+)
//• 로또 번호처럼 정렬이 중요하면 TreeSet이 최적
//• null 체크가 필요하면 HashSet 사용 (TreeSet은 null 불가)
//
//============================================
//막혔던 부분
//============================================
//• TreeSet의 자동 정렬 메커니즘
//→ 검색어: "Java TreeSet Comparable", "compareTo 메서드", "이진 탐색 트리"
//
//• 대괄호 출력 형식
//→ 검색어: "Java Collection toString", "커스텀 출력 형식"
//
//• Random 클래스가 기본형을 반환하는 이유
//→ 검색어: "Java Random 기본형 반환", "primitive vs wrapper performance"
