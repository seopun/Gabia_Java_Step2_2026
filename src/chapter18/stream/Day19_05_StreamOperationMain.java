//#
package chapter18.stream;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day19_05_StreamOperationMain {

	public static void main(String[] args) {

		Day19_05_Student[] stuArr = { new Day19_05_Student(1, "홍길동", 85), new Day19_05_Student(2, "이범석", 77), new Day19_05_Student(3, "김홍석", 84),
				new Day19_05_Student(4, "최민호", 56), new Day19_05_Student(5, "김수정", 66), new Day19_05_Student(6, "최혜진", 79) };
		
		//학생 이름만 추출 후 리스트에 저장
		List<String> names = Stream.of(stuArr) //스트림 변환
				.map(Day19_05_Student::getName) //이름만 추출
				.collect(Collectors.toList()); //최종 리스트로 변환
		System.out.println(names);
		
		//영어 점수만 가져오기
		List<Integer> eng = Stream.of(stuArr)
				.map(Day19_05_Student::getEng)
				.collect(Collectors.toList());
		System.out.println(eng);
		
		//영어 점수가 70점 이상인 학생의 이름만 가져오기
		List<String> eng70 = Stream.of(stuArr)
				.filter(i -> i.getEng() >=70)
				.map(Day19_05_Student::getName)
				.collect(Collectors.toList());
		System.out.println(eng70);
		
		
		
		
	}

}
// 객체는 Stream.of로 담아라.
//Stream<Student> stream = Stream.of(stuArr);
//List<Student> list = Arrays.asList(stuArr); - 이렇게는 안 되나?
//Collectors.toList()는 뭐지?
//List<> <-여기에는 String밖에 못 넣나? -> getName이 String이어서 String인 모양. Eng는 Integer만 되더라
//문제를 잘못 읽었어. i는 Student의 객체.

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day19_05_Student.java / Day19_05_StreamOperationMain.java
//주제: 객체 스트림, map으로 필드 추출, collect
//작성일: 2026-01-15
//============================================
//
//[코드 핵심 개념 - 객체 배열에서 특정 필드만 추출하기]
//→ Student 객체 배열을 Stream.of()로 스트림으로 만들고, map()으로 이름이나 점수만 추출해서 List에 담는 패턴입니다.
//→ filter()와 map()을 체이닝해서 "70점 이상인 학생의 이름만" 같은 조건부 추출도 가능합니다.
//
//1. "객체는 Stream.of로 담아라."
//→ 판단: 맞음
//→ 설명: 객체 배열을 스트림으로 만들 때는 Stream.of(배열)을 씁니다.
// Arrays.stream()도 가능하지만, Stream.of()가 더 간결하고 일반적입니다.
//→ 관련 코드: Stream.of(stuArr)
//
//2. "List<Student> list = Arrays.asList(stuArr); - 이렇게는 안 되나?"
//→ 설명: 됩니다.
// Arrays.asList(stuArr)는 배열을 List로 변환하고, 그 다음 list.stream()을 호출하면 됩니다.
// 다만 Stream.of(stuArr)가 한 줄로 끝나서 더 간결합니다.
// 실무에서는 둘 다 씁니다.
//→ 관련 코드: Stream.of(stuArr) vs Arrays.asList(stuArr).stream()
//
//3. "Collectors.toList()는 뭐지?"
//→ 설명: Collectors.toList()는 스트림의 요소를 모아서 List로 만드는 최종 연산입니다.
// collect()는 스트림을 컬렉션(List, Set, Map 등)으로 변환할 때 쓰는 메서드이고,
// Collectors.toList()는 "List로 변환하라"는 수집기(Collector)입니다.
// 실무에서 스트림 결과를 저장할 때 가장 자주 쓰는 패턴입니다.
//→ 관련 코드: .collect(Collectors.toList())
//
//4. "List<> <-여기에는 String밖에 못 넣나? -> getName이 String이어서 String인 모양. Eng는 Integer만 되더라"
//→ 판단: 맞음
//→ 설명: List<String>은 String만, List<Integer>는 Integer만 담을 수 있습니다.
// map(Day19_05_Student::getName)은 getName()이 String을 리턴하므로 Stream<String>이 되고,
// collect(Collectors.toList())하면 List<String>이 됩니다.
// map(Day19_05_Student::getEng)는 getEng()가 int를 리턴하는데, 
// 스트림은 기본형을 자동으로 Integer로 박싱해서 Stream<Integer>가 되고, 최종적으로 List<Integer>가 됩니다.
//→ 관련 코드: List<String> names / List<Integer> eng
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• Stream.of(T... values) - 객체 배열을 스트림으로 변환하는 static 메서드
//└ 어원: of = "~의" → "이것들의 스트림"
//• map(Function) - 스트림의 각 요소를 다른 형태로 변환. 1:1 매핑
//└ 어원: mapping(대응) → 각 요소를 다른 것으로 대응시킴
//• collect(Collector) - 스트림 요소를 모아서 컬렉션으로 변환하는 최종 연산
//└ 어원: collect(모으다) → 흩어진 스트림 요소를 한 곳에 모음
//• Collectors.toList() - 스트림을 List로 수집하는 Collector
//• 메서드 레퍼런스 Day19_05_Student::getName - Student 객체에서 getName() 호출하는 람다식 축약 표현
//• 박싱(Boxing) - 기본형(int)을 래퍼 클래스(Integer)로 자동 변환하는 것
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//• Stream.of(배열)과 Arrays.stream(배열)은 거의 같지만, 
//Arrays.stream()은 기본형 배열(int[], double[])도 IntStream, DoubleStream으로 변환할 수 있습니다.
//• collect() 외에도 Collectors.toSet(), Collectors.toMap() 같은 수집기가 있습니다.
//• filter().map() 순서를 바꾸면 결과가 달라질 수 있으므로, 
//"필터링 먼저 → 변환 나중"이 더 효율적입니다 (불필요한 변환 방지).
//└ 검색어: "java Collectors.toList", "java stream collect examples", 
//          "java method reference", "java boxing autoboxing"

