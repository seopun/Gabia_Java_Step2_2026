//#
package chapter14.treeset;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

class Mycompare implements Comparator<String>{

	@Override
	public int compare(String s1, String s2) {
		//* -1 하면 내림차순
		return (s1.compareToIgnoreCase(s2)*-1);
	}
	
	

}


public class Day17_02_TreeSetMain {

	public static void main(String[] args) {

		Set<String> set = new TreeSet<String>(new Mycompare());
		
		set.add("aaa");
		set.add("zzz");
		set.add("ggg");
		set.add("kkk");
		set.add("ccc");

		System.out.println(set);
		
		
		
	}

}
// 얘도 Set은 인터페이스고, TreeSet이 클래스임?
// 오름차순만 강제된다는 문제가 있음. 그러면 내림차순은?
// Comparator 필요. 근데 얘는 인터페이스임.
// 인터페이스에는 '추상메서드'가 포함됨. override 필요.
// implements를 통해 인터페이스를 상속할 수 있음.
// compare는 뭐지? reversed는 또 뭐고. 저걸 다 알아야 하나?
// s1.compareToIgnoreCase(s2)는 기본값. 0과 하는 역할이 같음. *-1로 내림차순으로 변경
// 객체 생성만 ()안에서 하면 메서드가 자동적용되네. 어째서. 애당초 compare는 메서드인가

// Comparables랑 Comparator는 뭐가 다른 거지


//============================================
//코드 리뷰 및 분석 리포트
//파일: Day17_02_TreeSetMain.java
//주제: Comparator를 활용한 TreeSet 정렬 기준 변경
//작성일: 2026년 1월 13일
//============================================
//
//[코드 핵심 개념 - Comparator 인터페이스와 정렬 커스터마이징]
//→ TreeSet의 기본 오름차순을 Comparator 구현으로 내림차순으로 변경했습니다.
//→ 인터페이스 구현을 통해 정렬 기준을 외부에서 주입하는 전략 패턴을 학습했습니다.
//
//1. "얘도 Set은 인터페이스고, TreeSet이 클래스임?"
//→ 판단: (맞음)
//→ 설명: Set은 인터페이스이고, TreeSet은 이를 구현한 구체 클래스입니다.
//       앞서 본 Queue/LinkedList 관계와 동일한 구조입니다.
//       Set<String> set = new TreeSet<>()은 다형성을 활용한 표준 선언 방식입니다.
//→ 관련 코드: Set<String> set = new TreeSet<String>(new Mycompare())
//
//2. "오름차순만 강제된다는 문제가 있음. 그러면 내림차순은?"
//→ 판단: (맞음)
//→ 설명: TreeSet의 기본 동작은 오름차순(자연 순서)입니다.
//       내림차순이나 다른 기준이 필요하면 Comparator를 직접 구현하거나
//       Comparator.reverseOrder() 같은 유틸리티를 사용합니다.
//       현재 코드는 Mycompare 클래스로 커스텀 정렬을 구현했습니다.
//→ 관련 코드: new TreeSet<String>(new Mycompare())
//
//3. "Comparator 필요. 근데 얘는 인터페이스임."
//→ 판단: (맞음)
//→ 설명: Comparator는 함수형 인터페이스(메서드 1개만 가진 인터페이스)입니다.
//       인터페이스이므로 직접 객체를 만들 수 없고, 구현체 클래스가 필요합니다.
//       현재 코드의 Mycompare가 바로 Comparator를 구현한 클래스입니다.
//→ 관련 코드: class Mycompare implements Comparator<String>
//
//4. "인터페이스에는 '추상메서드'가 포함됨. override 필요."
//→ 판단: (맞음)
//→ 설명: 인터페이스의 추상 메서드는 구현체 클래스에서 반드시 오버라이드해야 합니다.
//       Comparator 인터페이스의 compare(T o1, T o2) 메서드가 추상 메서드입니다.
//       Mycompare 클래스가 @Override로 이를 구현했습니다.
//       구현하지 않으면 컴파일 에러가 발생합니다.
//→ 관련 코드: @Override public int compare(String s1, String s2)
//
//5. "implements를 통해 인터페이스를 상속할 수 있음."
//→ 판단: (거칠지만 맞음)
//→ 설명: 용어상 정확히는 "상속"이 아니라 "구현"입니다.
//       - extends: 클래스 상속 (부모 클래스의 기능을 물려받음)
//       - implements: 인터페이스 구현 (계약을 이행함)
//       실무에서는 "Comparator를 구현한다"라고 표현합니다.
//→ 관련 코드: implements Comparator<String>
//
//6. "compare는 뭐지? reversed는 또 뭐고. 저걸 다 알아야 하나?"
//→ 판단: (거칠지만 맞음)
//→ 설명: compare는 두 객체를 비교하는 메서드이고, reversed는 Comparator의 유틸리티 메서드입니다.
//       
//       [compare 메서드 규칙]
//       - 음수 반환: 첫 번째가 앞으로 (오름차순)
//       - 0 반환: 동일 (중복 제거)
//       - 양수 반환: 두 번째가 앞으로 (내림차순)
//       
//       [reversed() 메서드]
//       Java 8부터 제공되는 편의 메서드로, 기존 Comparator의 순서를 반대로 바꿉니다.
//       예: Comparator.naturalOrder().reversed()
//       
//       실무에서는 이런 유틸리티 메서드를 많이 사용하지만,
//       학습 단계에서는 직접 구현해보는 것이 원리 이해에 도움됩니다.
//→ 관련 코드: compare(String s1, String s2) 메서드
//
//7. "s1.compareToIgnoreCase(s2)는 기본값. 0과 하는 역할이 같음. *-1로 내림차순으로 변경"
//→ 판단: (거칠지만 맞음)
//→ 설명: compareToIgnoreCase는 대소문자 무시하고 문자열을 비교하는 메서드입니다.
//       
//       [동작 원리]
//       - s1.compareToIgnoreCase(s2): 사전순 오름차순 (a < z)
//       - s1.compareToIgnoreCase(s2) * -1: 사전순 내림차순 (z < a)
//       
//       "0과 역할이 같음"이라는 표현은 부정확합니다.
//       *-1을 하면 반환값의 부호가 반대가 되어 정렬 순서가 역전됩니다.
//       
//       [실무 팁]
//       내림차순은 s2.compareToIgnoreCase(s1)로 순서만 바꿔도 됩니다.
//       또는 Comparator.reverseOrder()를 사용하는 것이 더 명확합니다.
//→ 관련 코드: return (s1.compareToIgnoreCase(s2)*-1)
//
//8. "객체 생성만 ()안에서 하면 메서드가 자동적용되네. 어째서. 애당초 compare는 메서드인가"
//→ 판단: (거칠지만 맞음)
//→ 설명: TreeSet 생성자에 Comparator 객체를 전달하면, TreeSet이 내부적으로 자동으로 사용합니다.
//       
//       [동작 원리]
//       TreeSet은 생성 시 전달받은 Comparator 객체를 내부 필드에 저장합니다.
//       요소를 추가할 때마다 TreeSet이 자동으로 comparator.compare(...)를 호출해서 정렬 위치를 결정합니다.
//       개발자가 직접 compare()를 호출할 필요가 없습니다.
//       
//       [실무 패턴 - 전략 패턴]
//       이것을 "전략 패턴(Strategy Pattern)"이라고 합니다.
//       TreeSet(컨텍스트)은 정렬이 필요하지만, 정렬 방식(전략)은 외부에서 주입받습니다.
//       같은 TreeSet 코드로 오름차순, 내림차순, 길이순 등 다양한 정렬을 구현할 수 있습니다.
//→ 관련 코드: new TreeSet<String>(new Mycompare())
//
//9. "Comparables랑 Comparator는 뭐가 다른 거지"
//→ 판단: (맞음 - 핵심 질문)
//→ 설명: Comparable과 Comparator는 모두 정렬 기준을 정의하지만, 사용 시점과 방식이 다릅니다.
//       
//       [Comparable 인터페이스]
//       - 위치: 클래스 내부에 구현 (자기 자신과 다른 객체를 비교)
//       - 메서드: compareTo(T o)
//       - 의미: "자연 순서(natural ordering)"를 정의
//       - 예시: String, Integer는 이미 Comparable 구현됨
//       - 사용: TreeSet<Person> set = new TreeSet<>(); (Person이 Comparable 구현)
//       
//       [Comparator 인터페이스]
//       - 위치: 외부 별도 클래스로 구현 (두 객체를 비교)
//       - 메서드: compare(T o1, T o2)
//       - 의미: "임시 정렬 기준" 또는 "대체 정렬 기준"
//       - 예시: 현재 코드의 Mycompare
//       - 사용: TreeSet<String> set = new TreeSet<>(new Mycompare());
//       
//       [실무 선택 기준]
//       - 클래스에 하나의 기본 정렬만 필요 → Comparable 구현
//       - 여러 정렬 기준이 필요 → Comparator 여러 개 만들기
//       - 내가 수정할 수 없는 클래스(예: String) → Comparator 사용
//       
//       [실무 버그 사례]
//       TreeSet에 Comparable도 없고 Comparator도 안 주면 ClassCastException 발생:
//       class Person { String name; } // Comparable 없음
//       TreeSet<Person> set = new TreeSet<>(); // Comparator 없음
//       set.add(new Person("홍길동")); // 런타임 에러!
//→ 관련 코드: Comparable vs Comparator 개념
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• Comparator<T> 인터페이스 - 외부에서 정렬 기준을 정의하는 인터페이스
//└ 메서드: int compare(T o1, T o2)
//• compare(T o1, T o2) - 두 객체를 비교하여 정수 반환
//└ 음수: o1이 앞, 0: 동일, 양수: o2가 앞
//• Comparable<T> 인터페이스 - 클래스 내부에서 자연 순서를 정의
//└ 메서드: int compareTo(T o)
//• compareToIgnoreCase(String) - 대소문자 무시하고 문자열 비교
//└ 반환값: 음수(작음), 0(같음), 양수(큼)
//• Comparator.reverseOrder() - 역순 정렬 Comparator 반환 (Java 8+)
//• Comparator.naturalOrder() - 자연 순서 Comparator 반환 (Java 8+)
//• 함수형 인터페이스 - 추상 메서드가 1개만 있는 인터페이스
//└ 람다식으로 간결하게 구현 가능
//• 전략 패턴(Strategy Pattern) - 알고리즘을 외부에서 주입받는 디자인 패턴
//└ TreeSet + Comparator가 대표적 예시
//============================================
//보충 개념
//============================================
//• 실무에서 Comparator 사용 패턴
//
//(1) 익명 클래스 (현재 코드의 개선판)
//Set<String> set = new TreeSet<>(new Comparator<String>() {
//    @Override
//    public int compare(String s1, String s2) {
//        return s2.compareTo(s1); // 내림차순
//    }
//});
//
//(2) 람다식 (Java 8+, 가장 많이 사용)
//Set<String> set = new TreeSet<>((s1, s2) -> s2.compareTo(s1));
//
//(3) 메서드 참조
//Set<String> set = new TreeSet<>(Comparator.reverseOrder());
//
//(4) 복합 정렬 (나이순 → 이름순)
//TreeSet<Person> set = new TreeSet<>(
//    Comparator.comparing(Person::getAge)
//              .thenComparing(Person::getName)
//);
//
//• Comparable vs Comparator 실전 예시
//
//[Comparable 구현]
//class Person implements Comparable<Person> {
//    String name;
//    int age;
//    
//    @Override
//    public int compareTo(Person o) {
//        return this.age - o.age; // 나이 기준
//    }
//}
//TreeSet<Person> set = new TreeSet<>(); // 자동으로 나이순 정렬
//
//[Comparator 구현]
//Comparator<Person> byName = (p1, p2) -> p1.name.compareTo(p2.name);
//TreeSet<Person> set = new TreeSet<>(byName); // 이름순 정렬
//
//• compare 반환값 계산 실수 주의
//
//[위험한 코드]
//return o1.age - o2.age; // int 오버플로우 가능
//만약 o1.age = Integer.MAX_VALUE, o2.age = -1이면
//결과가 음수로 잘못 계산됩니다.
//
//[안전한 코드]
//return Integer.compare(o1.age, o2.age);
//
//• TreeSet 내부 동작 (Red-Black Tree)
//요소를 추가할 때마다:
//1. Comparator의 compare() 호출 (또는 Comparable의 compareTo())
//2. 비교 결과에 따라 트리의 왼쪽/오른쪽으로 이동
//3. Red-Black Tree 규칙에 따라 균형 조정
//4. 최종 위치에 요소 삽입
//→ 시간복잡도: O(log n)
//============================================
//막혔던 부분
//============================================
//• compare 메서드와 reversed 메서드의 역할
//→ 검색어: "Java Comparator compare 메서드 규칙", "Comparator reversed 사용법"
//
//• TreeSet 생성자에 Comparator를 넣으면 자동 적용되는 원리
//→ 검색어: "Java 전략 패턴 Strategy Pattern", "TreeSet Comparator 내부 동작"
//
//• Comparable과 Comparator 차이점
//→ 검색어: "Java Comparable vs Comparator 차이", "언제 Comparable 언제 Comparator", "TreeSet 정렬 기준"
