//#암기 #중요
package chapter18.stream;

import java.util.Arrays;
import java.util.List;

public class Day19_01_StreamMain {

	public static void main(String[] args) {

		//List<String> names = Arrays.asList("안정수", "이다영", "고경수", "서지훈", "가은호");
		List<String> names = Arrays.asList("Je", "emily", "Kevin", "brian", "e");

		// 길이가 3이상인 이름을 대문자로 바꾸고 정렬하여 출력
		names.stream().filter(name -> name.length() >= 3).map(String::toUpperCase).sorted()
				.forEach(System.out::println);

	}

}
//============================================
//코드 리뷰 및 분석 리포트
//파일: Day19_01_StreamMain.java
//주제: 스트림 API, filter, map, sorted, forEach
//작성일: 2026-01-15
//============================================
//
//[코드 핵심 개념 - 스트림 API 체이닝]
//→ 컬렉션(List)에서 스트림을 만들고, filter-map-sorted-forEach를 연결해서 
// "길이 3 이상 필터링 → 대문자 변환 → 정렬 → 출력"을 한 줄로 처리하는 코드입니다.
//→ 자바 8 스트림 API는 for문과 if문 없이 데이터를 변환·필터링·정렬하는 
// 함수형 프로그래밍 스타일을 제공합니다.
//
//1. "Arrays.asList랑 ArrayList는 뭐가 다른 거지?"
//→ 설명: Arrays.asList()는 배열을 List로 감싸는 래퍼로, 고정 크기라서 add/remove가 안 됩니다.
// 원본 배열 주소를 참조하기 때문에 List를 수정하면 원본 배열도 바뀝니다.
// new ArrayList<>()는 독립적인 리스트 객체를 만들어서 add/remove가 가능하고, 원본 배열과 별개입니다.
// Arrays.asList는 간단히 배열을 List처럼 쓸 때, ArrayList는 크기를 변경해야 할 때 씁니다.
//→ 관련 코드: List<String> names = Arrays.asList("Je", "emily", "Kevin", "brian", "e");
//
//2. "Arrays 메서드는 외워야 함. 되게 편리하다 <- 강사님의 설명"
//→ 설명: Arrays 클래스에는 asList 외에도 sort(), binarySearch(), fill(), copyOf() 같은 
// 배열 관련 유틸리티 메서드가 많습니다.
// 실무에서 배열을 다룰 때 거의 필수로 쓰이므로 주요 메서드는 외워두는 게 좋습니다.
//→ 관련 코드: Arrays.asList()
//
//3. "그러네. 보통 배열이면 []인데, 저건 ()네. 왜지? 대괄호는 안 되나?"
//→ 설명: Arrays.asList()는 메서드이기 때문에 괄호()를 씁니다.
// 대괄호[]는 배열 선언이나 인덱스 접근에만 씁니다.
// asList는 가변 인자(String... args)를 받는 메서드라서 
// Arrays.asList("a", "b", "c") 또는 Arrays.asList(배열) 둘 다 가능합니다.
//→ 관련 코드: Arrays.asList("Je", "emily", "Kevin", "brian", "e")
//
//4. "Arrays의 인스턴스 변수 stream()."
//→ 판단: 불완전
//→ 설명: stream()은 Arrays 클래스의 메서드가 아니라 List 인터페이스의 디폴트 메서드입니다.
// names는 List<String> 타입이므로 List.stream()을 호출한 것입니다.
// Arrays 클래스에도 Arrays.stream(배열) 같은 static 메서드가 있긴 하지만, 
// 여기서는 List의 stream()을 쓴 것입니다.
//→ 관련 코드: names.stream()
//
//5. "map(String::toUpperCase).sorted()는 외워라. 무슨 의미지?"
//→ 설명: map은 스트림의 각 요소를 변환하는 메서드입니다.
// String::toUpperCase는 메서드 레퍼런스로, 각 문자열에 대해 toUpperCase()를 호출해서 대문자로 바꿉니다.
// sorted()는 스트림을 정렬하는 메서드로, 기본은 오름차순(사전순)입니다.
// 실무에서 데이터 변환과 정렬은 거의 항상 함께 쓰여서 이 패턴은 외워두는 게 좋습니다.
//→ 관련 코드: map(String::toUpperCase).sorted()
//
//6. "System.out::println는 왜 저렇게 쓰지?"
//→ 설명: System.out::println은 메서드 레퍼런스 문법으로, 람다식 x -> System.out.println(x)를 줄인 표현입니다.
// forEach는 Consumer를 받는데, System.out::println이 딱 그 역할을 하므로 간결하게 쓸 수 있습니다.
// 실무에서 출력할 때 거의 이 형태로 씁니다.
//→ 관련 코드: forEach(System.out::println)
//
//7. "가나다순으로 나오네. 왜지? map이라서?"
//→ 설명: 이유는 sorted() 메서드 때문입니다.
// map은 정렬과 무관하고, sorted()가 기본적으로 오름차순 정렬을 합니다.
// 영문은 A < B < C 순서로, "BRIAN", "EMILY", "KEVIN" 순으로 출력됩니다.
//→ 관련 코드: sorted()
//
//8. "향상된 for문을 for-each문이라고 하는 거랑 forEach가 관계가 있나?"
//→ 설명: 이름은 비슷하지만 별개입니다.
// 향상된 for문(for-each문)은 for(String s : list) 같은 문법이고, 
// forEach는 스트림이나 Iterable의 메서드입니다.
// 둘 다 "각 요소에 대해 동작을 반복"한다는 개념은 같지만, 
// forEach는 함수형 인터페이스를 받아서 람다식으로 동작을 정의하는 방식이고, 
// for-each는 전통적인 반복문 문법입니다.
//→ 관련 코드: forEach(System.out::println) vs for(String name : names)
//
//9. "애당초 stream이 뭐야?"
//→ 설명: 스트림은 "데이터의 흐름"으로, 컬렉션이나 배열의 요소를 하나씩 처리하는 파이프라인입니다.
// for문 대신 filter, map, sorted 같은 메서드를 체이닝해서 데이터를 변환·필터링·정렬할 수 있습니다.
// 스트림은 원본 데이터를 바꾸지 않고, 중간 연산(filter, map, sorted)과 최종 연산(forEach, collect)으로 나뉩니다.
// 자바 8 이후 함수형 프로그래밍의 핵심 기능입니다.
//→ 관련 코드: names.stream()
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• Arrays.asList(T... a) - 배열을 고정 크기 List로 감싸는 래퍼. add/remove 불가, 원본 배열 주소 공유
//• stream() - List, Set 등 컬렉션에서 스트림을 생성하는 디폴트 메서드
//• filter(Predicate) - 조건에 맞는 요소만 통과시키는 중간 연산
//• map(Function) - 각 요소를 다른 형태로 변환하는 중간 연산
//• sorted() - 스트림을 기본 오름차순 정렬하는 중간 연산
//• forEach(Consumer) - 각 요소에 대해 동작을 수행하는 최종 연산
//• String::toUpperCase - 메서드 레퍼런스, str -> str.toUpperCase()와 동일
//• System.out::println - 메서드 레퍼런스, x -> System.out.println(x)와 동일
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//• 스트림은 중간 연산(filter, map, sorted)과 최종 연산(forEach, collect)으로 나뉘며, 
//최종 연산이 호출되기 전까지는 실행되지 않습니다(지연 연산).
//• 메서드 레퍼런스는 람다식을 더 짧게 쓰는 문법으로, 클래스::메서드 형태로 씁니다.
//• 실무에서는 for문보다 스트림 API를 선호하는 경향이 있습니다. 
//가독성과 병렬 처리에 유리하기 때문입니다.
//└ 검색어: "java stream api tutorial", "java method reference vs lambda", 
//          "Arrays.asList vs ArrayList", "java stream filter map sorted forEach"
