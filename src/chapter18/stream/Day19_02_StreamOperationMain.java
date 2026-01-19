//#배열의 스트림
package chapter18.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Day19_02_StreamOperationMain {

	public static void main(String[] args) {
		List<String> list = Arrays.asList("Sophia", "Emma", "Olivia", "Isabella", "Mia");

		Stream<String> stream = list.stream();
		// 중간연산 sorted() 수행 후 최종연산 forEach()
		stream.sorted().forEach(System.out::println);

		// 에러 : 한번 사용한 스트림은 재사용이 안 됨.
		// stream.filter(s ->s.contains("m")).forEach(System.out::println);

		System.out.println();
		System.out.println("m or M 이 들어간 이름 출력");
		// Stream<String> stream1= list.stream(); <- 생략 가능
		list.stream().filter(s -> s.toUpperCase().contains("M")).forEach(System.out::println);

		System.out.println();
		System.out.println("이름 길이가 5자 이상인 이름 출력");
		list.stream().filter(name -> name.length() >= 5).forEach(System.out::println);

		// --------------------------------------------------------------
		int arr[] = { 39, 58, 88, 56, 77, 99, 23 };

		// 오름차순 정렬 후 출력
		System.out.println();
		System.out.println("오름차순 정렬 후 출력");
		Arrays.stream(arr).sorted().forEach(s -> System.out.print(s+ " "));
		
		// 내림차순 정렬 후 출력
		System.out.println("\n");
		System.out.println("내림차순 정렬 후 출력");
		Arrays.stream(arr).map(s -> s * -1).sorted().map(s -> s * -1).forEach(s -> System.out.print(s+ " "));
		
		// 짝수 출력
		System.out.println("\n");
		System.out.println("짝수 출력");
		Arrays.stream(arr).filter(s -> s % 2 == 0).forEach(s -> System.out.print(s+ " "));

		// 배수(filter()) &&
		System.out.println("\n");
		System.out.println("2의 배수도 아니고, 3의 배수도 아닌 숫자 출력");
		Arrays.stream(arr).filter(s -> !(s % 2==0)&&!(s % 3==0)).forEach(s -> System.out.print(s+ " "));
		Arrays.stream(arr).filter(s -> s % 2!=0&&s % 3!=0).forEach(s -> System.out.print(s+ " "));

	}

}
//Multiple markers at this line
//- The type PrintStream does not define prinln(String) that is applicable here
//- The method forEach(Consumer<? super String>) in the type Stream<String> is not applicable for the arguments (System.out::prinln)
// 근데 UpperCase가 있으면 그 반대도 있나?
// The type String does not define toUpperCase(int) that is applicable here
//String cannot be resolved to a variable
//Arrays.stream(arr)라는 건 뭐지?
//Comparator.reverseOrder(): 기본 타입은 안 되고 래퍼 클래스만 됨.
//The operator * is undefined for the argument type(s) int[], int
//아, s가 Sting의 약어였네. int니까 i로 해도 됐을 것을.

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day19_02_StreamOperationMain.java
//주제: 스트림 재사용 제약, 중간·최종 연산, 배열 스트림
//작성일: 2026-01-15
//============================================
//
//[코드 핵심 개념 - 스트림의 일회성과 배열 스트림 변환]
//→ 스트림은 한 번 최종 연산을 수행하면 재사용할 수 없다는 특징을 보여줍니다.
//→ 배열을 Arrays.stream()으로 스트림으로 변환해서 filter, map, sorted를 체이닝하는 패턴을 연습합니다.
//
//1. "Multiple markers at this line / The type PrintStream does not define prinln(String)"
//→ 설명: System.out::prinln에서 철자가 틀렸습니다.
// 정확한 메서드명은 println (L이 두 개)인데, prinln (L이 하나)로 쓰셔서 "그런 메서드 없다"는 오류가 난 겁니다.
// System.out::println으로 수정하면 해결됩니다.
//→ 관련 코드: System.out::println
//
//2. "근데 UpperCase가 있으면 그 반대도 있나?"
//→ 설명: 네, toLowerCase()가 있습니다.
// toUpperCase()는 모든 문자를 대문자로, toLowerCase()는 모든 문자를 소문자로 바꿉니다.
// 대소문자 무시하고 비교할 때 자주 씁니다.
//→ 관련 코드: s.toUpperCase() / s.toLowerCase()
//
//3. "The type String does not define toUpperCase(int) that is applicable here"
//→ 설명: toUpperCase()는 괄호 안에 아무것도 안 넣어야 합니다.
// toUpperCase(int) 형태로 쓰면 "int를 받는 toUpperCase는 없다"는 오류가 납니다.
// 올바른 형태: s.toUpperCase()
//→ 관련 코드: s.toUpperCase()
//
//4. "String cannot be resolved to a variable"
//→ 설명: String을 변수처럼 사용하려고 했거나, import가 안 되어 있거나, 
// 클래스 선언 중괄호가 안 닫혀서 스코프가 꼬였을 때 나는 오류입니다.
// 보통 중괄호 짝이 안 맞거나, 클래스 밖에 코드를 쓴 경우가 많습니다.
//→ 관련 코드: 코드 전체 구조 확인 필요
//
//5. "Arrays.stream(arr)라는 건 뭐지?"
//→ 설명: Arrays.stream(배열)은 배열을 스트림으로 변환하는 static 메서드입니다.
// List는 list.stream()으로 스트림을 만들지만, 배열은 Arrays.stream(arr)로 만듭니다.
// 이후 filter, map, sorted 같은 스트림 메서드를 체이닝할 수 있습니다.
//→ 관련 코드: Arrays.stream(arr)
//
//6. "Comparator.reverseOrder(): 기본 타입은 안 되고 래퍼 클래스만 됨."
//→ 판단: 맞음
//→ 설명: int[]는 기본 타입 배열이라서 Comparator.reverseOrder()가 안 됩니다.
// 그래서 코드에서는 .map(s -> s * -1).sorted().map(s -> s * -1) 방식으로 우회했습니다.
// Integer[] 배열이었다면 boxed().sorted(Comparator.reverseOrder()) 형태로 쓸 수 있습니다.
//→ 관련 코드: Arrays.stream(arr).map(s -> s * -1).sorted().map(s -> s * -1)
//
//7. "The operator * is undefined for the argument type(s) int[], int"
//→ 설명: 배열 전체에 * 연산을 하려고 했거나, 람다식 밖에서 배열 변수를 직접 연산하려고 했을 때 나는 오류입니다.
// 배열은 각 요소에 접근해야 하므로, 스트림의 map 안에서 s -> s * -1 형태로 써야 합니다.
//→ 관련 코드: .map(s -> s * -1)
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• Arrays.stream(배열) - 배열을 스트림으로 변환하는 static 메서드. int[], String[] 등 모든 배열 지원
//• toUpperCase() - String을 모두 대문자로 변환
//• toLowerCase() - String을 모두 소문자로 변환
//• contains(CharSequence s) - 문자열 안에 특정 문자열이 포함되어 있는지 boolean 반환
//• IntStream - int 타입 전용 스트림. Arrays.stream(int[])이 반환하는 타입
//• 스트림 일회성 - 한 번 최종 연산(forEach, collect 등)을 실행하면 재사용 불가. 다시 쓰려면 stream() 재호출 필요
//• 람다 매개변수 이름 - s, i, n, x 등 자유롭게 지정 가능. 타입은 스트림이 알아서 추론
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//• int[] 배열의 내림차순 정렬은 Comparator.reverseOrder()가 안 되므로, 
//.map(s -> s * -1).sorted().map(s -> s * -1) 또는 .boxed().sorted(Comparator.reverseOrder()) 방식을 씁니다.
//• boxed()는 IntStream을 Stream<Integer>로 변환하는 메서드로, 기본 타입을 래퍼 클래스로 감쌉니다.
//• 실무에서는 복잡한 필터 조건을 filter 안에 && || 로 연결하거나, filter().filter() 체이닝으로 나눠 씁니다.
//└ 검색어: "java Arrays.stream int array", "java IntStream boxed", 
//          "java stream int descending sort", "java toLowerCase toUpperCase"
