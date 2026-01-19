//#Arrays.asList #distinct #indexOf
package chapter18.stream;

import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day19_03_StreamOperationMain {

	public static void main(String[] args) {

		// Stream.of(): 객체를 스트림으로 변환
		Stream<File> stream = Stream.of(new File("file1.txt"), new File("file2.txt"), new File("Ex2"),
				new File("Ex2.bak"), new File("Test.java"));
		
		//파일의 확장자를 추출 후 중복 제거하여 출력
		stream.map(File::getName) //파일 이름 모으기
		.filter(f->f.indexOf(".")> -1) //이름에서 확장자가 있는 파일만 추출
		.map(f -> f.substring(f.lastIndexOf(".")+1)) //확장자만 모음
		.distinct() // 중복제거
		.forEach(System.out::println);
		
		System.out.println("-------------------------------------------------");
		
		
		// Arrays.asList(): 배열을 스트림으로 변환
		List<String> list = Arrays.asList("Reflection", "Collection", "Stream", "Structure", "State", "Flow", "Sorting",
				"Mapping", "Reduction", "Stream");
		
		//중간결과 저장
		Set<String> intermediaResults = new HashSet<String>();
		
		List<String> result = list.stream() //streamd으로 형 변환
				.filter(s -> s.startsWith("S")) //S로 시작하는 문자열
				.map(String::toUpperCase) // 모두 대문자
				.distinct() //중복 제거
				.sorted() //정렬
				.peek(s -> intermediaResults.add(s)) //중간 결과 저장
				.collect(Collectors.toList()); //새로운 리스트 생성
		
		System.out.println();
		//중간연산결과
		System.out.println("result Result");
		result.forEach((i) -> System.out.println(i+" "));
		
		
		
	}
}
//File이 뭐임?
//Type mismatch: cannot convert from int to List<String>
//f.indexOf(".")> -1. 왜 -1이지?
//distinct()?
//substring이 뭐더라.
//file(객체)은 Stream.of, List는 arrays.alList, 배열은 Arrays.stream 
//List는 두 번의 과정을 거친다. 
//peek(s -> intermediaResults.add(s))이 뭐더라? 왜 peek랑 add를 둘 다 쓰지?

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day19_03_StreamOperationMain.java
//주제: Stream.of, 확장자 추출, distinct, peek, collect
//작성일: 2026-01-15
//============================================
//
//[코드 핵심 개념 - 객체 스트림 생성과 중간 결과 확인]
//→ Stream.of()로 객체 배열을 스트림으로 변환하고, 파일 확장자를 추출·중복 제거하는 연습입니다.
//→ peek()로 중간 연산 과정을 확인하고, collect()로 최종 결과를 List에 담는 패턴을 보여줍니다.
//
//1. "File이 뭐임?"
//→ 설명: File은 java.io 패키지의 클래스로, 파일이나 디렉토리 경로를 표현하는 객체입니다.
// 실제 파일이 존재하지 않아도 경로만으로 File 객체를 만들 수 있습니다.
// getName(), getPath(), exists(), isDirectory() 같은 메서드로 파일 정보를 다룹니다.
//→ 관련 코드: new File("file1.txt")
//
//2. "Type mismatch: cannot convert from int to List<String>"
//→ 설명: 반환 타입이 맞지 않을 때 나는 오류입니다.
// List<String> 변수에 int를 넣으려고 하거나, 메서드 반환값 타입이 다를 때 발생합니다.
// 코드에서 어디서 이 오류가 났는지 확인해야 정확한 원인을 찾을 수 있습니다.
//→ 관련 코드: 오류 위치 확인 필요
//
//3. "f.indexOf(\".\")> -1. 왜 -1이지?"
//→ 설명: indexOf()는 문자열에서 특정 문자를 찾아 인덱스를 반환하는데, 못 찾으면 -1을 리턴합니다.
// f.indexOf(".") > -1 은 "점(.)이 있는가?"를 확인하는 조건입니다.
// 즉, 확장자가 있는 파일만 필터링하는 코드입니다.
// Ex2처럼 확장자 없는 파일은 -1이 나와서 필터에서 걸러집니다.
//→ 관련 코드: .filter(f->f.indexOf(".")> -1)
//
//4. "distinct()?"
//→ 설명: distinct()는 스트림에서 중복을 제거하는 중간 연산입니다.
// equals() 메서드로 동일성을 비교해서 중복된 요소를 하나만 남깁니다.
// 실무에서 "txt", "txt", "java" → "txt", "java" 같이 중복 제거할 때 씁니다.
//→ 관련 코드: .distinct()
//
//5. "substring이 뭐더라."
//→ 설명: substring(start)은 문자열의 start 인덱스부터 끝까지 잘라내는 메서드입니다.
// f.lastIndexOf(".")는 마지막 점의 위치를 찾고, +1을 해서 점 다음부터 끝까지 자르면 확장자만 남습니다.
// 예: "file1.txt" → lastIndexOf(".") = 5 → substring(6) = "txt"
//→ 관련 코드: f.substring(f.lastIndexOf(".")+1)
//
//6. "file(객체)은 Stream.of, List는 arrays.asList, 배열은 Arrays.stream. List는 두 번의 과정을 거친다."
//→ 판단: 불완전
//→ 설명: 정확하게는 이렇습니다.
// - 객체 여러 개 → Stream.of(obj1, obj2, ...)
// - 배열 → Arrays.stream(배열)
// - List → list.stream()
// Arrays.asList()는 배열을 List로 변환하는 메서드이지, 스트림으로 바꾸는 게 아닙니다.
// List를 스트림으로 바꾸려면 list.stream()을 호출하면 됩니다.
//→ 관련 코드: Stream.of(...) / Arrays.stream(arr) / list.stream()
//
//7. "peek(s -> intermediaResults.add(s))이 뭐더라? 왜 peek랑 add를 둘 다 쓰지?"
//→ 설명: peek()는 중간 연산 과정에서 "각 요소를 확인"할 때 쓰는 메서드입니다.
// forEach와 비슷하지만, peek는 중간 연산이라 체이닝이 계속되고, forEach는 최종 연산이라 거기서 끝납니다.
// 여기서는 peek 안에서 intermediaResults.add(s)를 호출해서 중간 결과를 Set에 담고 있습니다.
// 디버깅이나 중간 상태 로깅할 때 자주 씁니다.
//→ 관련 코드: .peek(s -> intermediaResults.add(s))
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• File - java.io 패키지의 파일/디렉토리 경로를 표현하는 클래스. getName(), exists() 등 제공
//• Stream.of(T... values) - 개별 객체들을 받아서 스트림으로 변환하는 static 메서드
//• indexOf(String str) - 문자열에서 특정 문자의 인덱스를 반환. 없으면 -1 리턴
//• lastIndexOf(String str) - 문자열에서 특정 문자가 마지막으로 나타나는 인덱스 반환
//• substring(int start) - 문자열의 start 인덱스부터 끝까지 잘라내기
//• distinct() - 스트림에서 중복 제거하는 중간 연산. equals() 기준으로 비교
//• peek(Consumer) - 중간 연산으로, 각 요소를 확인하거나 디버깅할 때 사용. 스트림 체이닝 계속 가능
//• collect(Collectors.toList()) - 스트림을 List로 변환하는 최종 연산
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//• indexOf() vs lastIndexOf(): indexOf는 앞에서부터, lastIndexOf는 뒤에서부터 찾습니다.
//확장자 추출할 때는 마지막 점을 찾아야 하므로 lastIndexOf를 씁니다.
//• peek는 중간 연산, forEach는 최종 연산입니다.
//peek 후에도 map, filter 같은 연산을 이어갈 수 있지만, forEach는 스트림이 종료됩니다.
//• Stream.of()는 가변 인자를 받으므로 Stream.of(1, 2, 3) 또는 Stream.of(배열) 둘 다 가능합니다.
//└ 검색어: "java File class usage", "java indexOf vs lastIndexOf", 
//          "java stream peek vs forEach", "java stream distinct", "java substring method"
