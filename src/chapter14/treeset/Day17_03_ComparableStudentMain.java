//#Collections.sort(List) #Comparable
package chapter14.treeset;

import java.util.ArrayList;
import java.util.Collections;

public class Day17_03_ComparableStudentMain {

	public static void main(String[] args) {
		
		//students
		ArrayList<Day17_03_Student> students = new ArrayList<Day17_03_Student>();
		
		students.add(new Day17_03_Student("Alice", 85)); //add 내에서 객체생성
		students.add(new Day17_03_Student("Bob", 85));
		students.add(new Day17_03_Student("Charlie", 80));
		
		
		//Comparable을 사용한 정렬메서드
		Collections.sort(students);
		
		System.out.println("학생들의 점수를 기준으로 오름차순 정렬");
		for (Day17_03_Student student : students) { // size가 필요 없구나
			System.out.println(student);
		}
		
		
		
	}

}
// 그러고보니 85가 둘이면 어느 쪽이 우선도를 갖지?
// 오름차순이 작은 수부터 큰 수던가. 항상 헷갈려

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day17_03_ComparablesStudentMain.java
//주제: Comparable을 활용한 ArrayList 정렬
//작성일: 2026년 1월 13일
//============================================
//
//[코드 핵심 개념 - Collections.sort()와 Comparable]
//→ ArrayList에 저장된 Student 객체를 Collections.sort()로 정렬했습니다.
//→ Comparable 인터페이스를 통해 객체의 자연 순서를 정의하는 방식을 학습했습니다.
//
//1. "add 내에서 객체생성"
//→ 판단: (맞음)
//→ 설명: new Day17_03_Student("Alice", 85)로 객체를 생성하면서 바로 add()에 전달하는 방식입니다.
//       변수에 담지 않고 바로 추가하므로 코드가 간결해집니다.
//       실무에서 자주 사용하는 패턴입니다.
//→ 관련 코드: students.add(new Day17_03_Student(...))
//
//2. "Comparable을 사용한 정렬메서드"
//→ 판단: (거칠지만 맞음)
//→ 설명: 정확히는 "Collections.sort()가 Comparable을 사용해서 정렬하는 메서드"입니다.
//       Collections.sort()는 리스트의 각 요소가 Comparable을 구현했다고 가정하고,
//       compareTo() 메서드를 호출해서 순서를 결정합니다.
//       Day17_03_Student 클래스가 Comparable을 구현하지 않으면 ClassCastException 발생합니다.
//→ 관련 코드: Collections.sort(students)
//
//3. "size가 필요 없구나"
//→ 판단: (맞음)
//→ 설명: for-each 문법(향상된 for문)은 컬렉션의 크기를 몰라도 자동으로 모든 요소를 순회합니다.
//       for(int i=0; i<students.size(); i++) 같은 인덱스 기반 반복보다 간결하고 안전합니다.
//       실무에서는 단순 순회 시 for-each를 선호합니다.
//→ 관련 코드: for (Day17_03_Student student : students)
//
//4. "그러고보니 85가 둘이면 어느 쪽이 우선도를 갖지?"
//→ 판단: (맞음 - 중요한 질문)
//→ 설명: 같은 값(85)일 때의 순서는 compareTo() 구현에 따라 다릅니다.
//       
//       compareTo()가 0을 반환하면 "같다"고 판단되어 원래 순서가 유지됩니다.
//       이를 "안정 정렬(stable sort)"이라고 합니다.
//       Collections.sort()는 안정 정렬을 보장하므로 85점인 Alice와 Bob의 순서는
//       추가된 순서(Alice → Bob)가 유지됩니다.
//       
//       만약 점수가 같을 때 이름순으로 추가 정렬하고 싶다면
//       compareTo()에서 점수 비교 후 이름까지 비교하는 로직을 추가해야 합니다.
//→ 관련 코드: students.add(new Day17_03_Student("Alice", 85)), students.add(new Day17_03_Student("Bob", 85))
//
//5. "오름차순이 작은 수부터 큰 수던가. 항상 헷갈려"
//→ 판단: (맞음)
//→ 설명: 오름차순은 작은 값 → 큰 값 순서입니다.
//       숫자: 1, 2, 3, 4, 5
//       문자: A, B, C, D, E
//       내림차순은 그 반대(큰 값 → 작은 값)입니다.
//       암기 팁: "오름(ascending)"은 계단을 올라가는 것 = 값이 증가
//→ 관련 코드: "오름차순 정렬" 출력 문구
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• Collections.sort(List) - 리스트를 정렬하는 정적 메서드
//└ 조건: 요소가 Comparable 구현 필요
//• Comparable 인터페이스 - 객체의 자연 순서를 정의
//└ 메서드: int compareTo(T o)
//• for-each 문 - 컬렉션/배열의 모든 요소를 순회
//└ 문법: for(타입 변수 : 컬렉션)
//• 안정 정렬(Stable Sort) - 같은 값의 원래 순서가 유지되는 정렬
//• 오름차순(Ascending) - 작은 값에서 큰 값으로 정렬
//• 내림차순(Descending) - 큰 값에서 작은 값으로 정렬
//============================================
//보충 개념
//============================================
//• compareTo() 반환값과 정렬 방향
//- this.score - other.score: 오름차순 (작은 값이 앞)
//- other.score - this.score: 내림차순 (큰 값이 앞)
//
//• 같은 점수일 때 이름순 정렬 예시
//@Override
//public int compareTo(Student o) {
//    if (this.score != o.score) {
//        return this.score - o.score; // 점수 우선
//    }
//    return this.name.compareTo(o.name); // 같으면 이름순
//}
//============================================
//막혔던 부분
//============================================
//• 같은 값일 때 정렬 우선순위
//→ 검색어: "Java 안정 정렬 stable sort", "compareTo 같은 값 처리"
//
//• 오름차순 내림차순 구분
//→ 검색어: "ascending descending 차이", "오름차순 영어"
