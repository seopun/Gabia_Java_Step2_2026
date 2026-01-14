//#
package chapter14.treeset;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Day17_04_ComparatorEmployeeMain {

	public static void main(String[] args) {

		// students
		List<Day17_04_Employee> employees = new ArrayList<Day17_04_Employee>();

		employees.add(new Day17_04_Employee("Charlie", 35));
		employees.add(new Day17_04_Employee("Bob", 25));
		employees.add(new Day17_04_Employee("Alice", 30));

		Collections.sort(employees, new Day17_04_NameComparator());

		System.out.println("이름을 기준으로 오름차순 정렬");
		for (Day17_04_Employee employee : employees) {
			System.out.println(employee);
		}
		System.out.println();

		Collections.sort(employees, new Day17_04_AgeComparator());
		System.out.println("나이를 기준으로 오름차순 정렬");
		for (Day17_04_Employee employee : employees) {
			System.out.println(employee);
		}

		// Comparable을 사용한 정렬메서드

	}

}

//Comparator랑 Comparable이 아직 구분이 잘 안 감.
//e1.name().compareToIgnoreCase(e2.name())랑 Integer.compare(e1.age(),e2.age())도 구분이 잘 안 감.
//name이 String이니까 그대로 쓰고, age는 int니까 Integer를 쓴다는 건 감각적으로 알겠는데.
//Comparator랑 Comparable이 아직 구분이 잘 안 가다보니까 main이라는 클래스를 따로 만들어야 함을 미처 알지 못했어


//============================================
//코드 리뷰 및 분석 리포트
//파일: Day17_04_ComparatorEmployeeMain.java
//주제: Comparator를 활용한 다중 정렬 기준 적용
//작성일: 2026년 1월 13일
//============================================
//
//[코드 핵심 개념 - 하나의 클래스에 여러 정렬 기준 적용]
//→ Collections.sort()에 서로 다른 Comparator를 전달하여 같은 리스트를 다양한 기준으로 정렬했습니다.
//→ Comparator의 핵심 장점인 "외부 정렬 기준 교체 가능성"을 실습했습니다.
//
//1. "Comparator랑 Comparable이 아직 구분이 잘 안 감."
//→ 판단: (맞음 - 핵심 질문)
//→ 설명: 구분하는 핵심은 "정렬 기준이 어디에 있느냐"입니다.
//       
//       [Comparable]
//       - 클래스 내부에 구현
//       - compareTo(다른객체) 메서드 1개
//       - 기본 정렬 기준 1개만 정의
//       - 사용: Collections.sort(list) → 추가 매개변수 없음
//       
//       [Comparator]
//       - 클래스 외부에 별도 구현
//       - compare(객체1, 객체2) 메서드
//       - 여러 정렬 기준 정의 가능
//       - 사용: Collections.sort(list, 정렬기준) → 정렬 기준을 명시
//       
//       현재 코드는 Employee 클래스에 Comparable이 없으므로
//       외부에서 NameComparator, AgeComparator를 만들어 사용했습니다.
//→ 관련 코드: Collections.sort(employees, new Day17_04_NameComparator())
//
//2. "e1.name().compareToIgnoreCase(e2.name())랑 Integer.compare(e1.age(),e2.age())도 구분이 잘 안 감."
//→ 판단: (맞음)
//→ 설명: 차이는 "타입"에 따른 것입니다.
//       
//       [String은 객체]
//       - 이미 compareTo() 메서드를 가지고 있음
//       - e1.name()이 String 객체를 반환 → 바로 .compareToIgnoreCase() 호출 가능
//       
//       [int는 기본 타입]
//       - 메서드를 가질 수 없음
//       - e1.age()가 int 값을 반환 → Wrapper 클래스(Integer)의 정적 메서드 사용
//       - Integer.compare(int, int) 형태로 호출
//       
//       암기 팁: 객체면 점(.) 찍어서 메서드 호출, 기본 타입이면 Wrapper.메서드() 사용
//→ 관련 코드: String의 compareToIgnoreCase() vs Integer.compare()
//
//3. "name이 String이니까 그대로 쓰고, age는 int니까 Integer를 쓴다는 건 감각적으로 알겠는데."
//→ 판단: (맞음)
//→ 설명: 정확히 이해하셨습니다. 이 감각이 중요합니다.
//       실무에서도 타입에 따라 비교 방식을 선택하는 것이 자연스럽게 익혀집니다.
//→ 관련 코드: 타입별 비교 메서드 선택
//
//4. "자꾸 수업 시간에 딴짓을 하다보니까 강사가 과제를 내줘도 제대로 못 알아듣고"
//→ 판단: (소감 - 분석 제외)
//→ 설명: 학습 소감입니다. 개념 분석 대상은 아닙니다.
//
//5. "Comparator랑 Comparable이 아직 구분이 잘 안 가다보니까 main이라는 클래스를 따로 만들어야 함을 미처 알지 못했어"
//→ 판단: (맞음)
//→ 설명: Comparator는 정렬 로직만 담당하는 클래스입니다.
//       실제로 정렬을 실행하고 결과를 출력하려면 main 메서드가 있는 별도 클래스가 필요합니다.
//       
//       [역할 분리]
//       - Employee: 데이터 클래스 (record)
//       - NameComparator: 이름 정렬 기준
//       - AgeComparator: 나이 정렬 기준
//       - EmployeeMain: 실행 클래스 (정렬 수행 + 출력)
//       
//       실무에서도 이렇게 역할별로 클래스를 분리합니다.
//→ 관련 코드: Day17_04_ComparatorEmployeeMain 클래스
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• Collections.sort(List, Comparator) - 외부 정렬 기준으로 리스트 정렬
//└ Comparator를 바꾸면 같은 리스트를 다양한 기준으로 정렬 가능
//• Comparator 교체 패턴 - 하나의 리스트에 여러 Comparator 적용
//└ 실무: 사용자가 선택한 정렬 옵션에 따라 Comparator 변경
//============================================
//보충 개념
//============================================
//• Comparable vs Comparator 한눈에 보기
//
//[Comparable 사용]
//class Employee implements Comparable<Employee> {
//    public int compareTo(Employee o) { ... }
//}
//Collections.sort(employees); // 자동으로 compareTo() 사용
//
//[Comparator 사용]
//class NameComparator implements Comparator<Employee> {
//    public int compare(Employee e1, Employee e2) { ... }
//}
//Collections.sort(employees, new NameComparator()); // 명시적으로 지정
//
//• 타입별 비교 방법 정리
//- String: str1.compareTo(str2) 또는 str1.compareToIgnoreCase(str2)
//- int: Integer.compare(a, b)
//- double: Double.compare(a, b)
//- long: Long.compare(a, b)
//============================================
//막혔던 부분
//============================================
//• Comparable과 Comparator 구분
//→ 검색어: "Comparable vs Comparator 차이 쉽게", "언제 Comparable 언제 Comparator"
//
//• String과 int 비교 방법 차이
//→ 검색어: "Java 기본 타입 비교 방법", "String compareTo int Integer.compare 차이"
