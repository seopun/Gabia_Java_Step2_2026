//2026.01.14. 첫class
//#TreeMap #Entry #Map
package chapter15.treemap;

import java.util.Map;
import java.util.TreeMap;

public class Day18_01_TreeMapStudentScoreMain {
	
	public static void main(String[] args) {
		TreeMap<String, Integer> studentScore = new TreeMap<String, Integer>();
		
		//입력
		studentScore.put("David", 95);
		studentScore.put("Bob", 92);
		studentScore.put("Alice", 85);
		studentScore.put("Charlie", 78);
		System.out.println("==학생 성적 출력(이름순 정렬)==");
		
		for(Map.Entry<String, Integer> entry:studentScore.entrySet()) {
			System.out.println(entry.getKey()+": "+entry.getValue());
		}
		
		//특정 학생 조회
		String studentName = "Bob";
		System.out.println("\n" +studentName +"의 성적" + studentScore.get(studentName));
		
		
	}
	
}
// entrySet은 뭐야. entry는 Map에만 있는 개념이던가?
// Map.Entry<String, Integer> entry:studentScore.entrySet()는 문법 찾기가 쉽지 않군
// studentScore.get(studentName)도 쉬운데, 스스로는 떠올리지 못했어.
// getClass는 뭐지

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day18_01_TreeMapStudentScoreMain.java
//주제: TreeMap을 이용한 키 기반 자동 정렬 및 Map 순회
//작성일: 2026년 1월 14일
//============================================
//
//[코드 핵심 개념 - TreeMap과 Entry 기반 순회]
//→ TreeMap은 키(Key)를 기준으로 자동 오름차순 정렬되는 Map 구조입니다.
//→ entrySet()과 Map.Entry는 키-값 쌍을 하나의 단위로 순회할 때 사용하는 표준 패턴입니다.
//
//1. "entrySet은 뭐야. entry는 Map에만 있는 개념이던가?"
//→ 판단: (거칠지만 맞음)
//→ 설명: Entry는 Map 인터페이스에만 존재하는 개념이 맞습니다.
// Map.Entry는 키-값 쌍(pair)을 하나의 객체로 묶어 표현하는 내부 인터페이스이며,
// entrySet()은 Map에 저장된 모든 Entry 객체들을 Set 형태로 반환하는 메서드입니다.
// List나 Set에는 키-값 개념이 없으므로 Entry가 존재하지 않습니다.
// 실무에서는 for-each 순회 시 entrySet()을 사용하면 getKey()와 getValue()를 
// 한 번의 조회로 모두 얻을 수 있어 성능상 유리합니다.
//→ 관련 코드: for(Map.Entry<String, Integer> entry:studentScore.entrySet())
//
//2. "Map.Entry<String, Integer> entry:studentScore.entrySet()는 문법 찾기가 쉽지 않군"
//→ 판단: (맞음)
//→ 설명: 이 문법은 "향상된 for문(Enhanced for loop)"과 "제네릭(Generics)"이 결합된 형태입니다.
// Map.Entry<String, Integer>는 타입 선언이고, 
// entry는 반복 변수명, 
// studentScore.entrySet()은 순회 대상(Iterable 객체)입니다.
// entrySet()이 Set<Map.Entry<String, Integer>>를 반환하므로 
// for-each로 각 Entry를 하나씩 꺼내 처리할 수 있습니다.
// 공식 문서나 교재에서는 "Iterating over Map entries" 또는 "Map traversal"로 검색하면 
// 이 패턴을 찾을 수 있습니다.
//→ 관련 코드: for(Map.Entry<String, Integer> entry:studentScore.entrySet())
//
//3. "studentScore.get(studentName)도 쉬운데, 스스로는 떠올리지 못했어."
//→ 판단: (맞음)
//→ 설명: get(key) 메서드는 Map의 가장 기본적인 조회 메서드입니다.
// HashMap, TreeMap, LinkedHashMap 모두 동일하게 사용할 수 있습니다.
// 실무에서는 get() 호출 전에 containsKey()로 키 존재 여부를 확인하거나,
// getOrDefault(key, defaultValue)를 사용해 키가 없을 때 기본값을 반환하도록 
// 방어적으로 코딩하는 경우가 많습니다.
// 예: studentScore.getOrDefault("Unknown", 0)
//→ 관련 코드: studentScore.get(studentName)
//
//4. "getClass는 뭐지"
//→ 판단: (맞음 - 코드에는 없지만 궁금증 표현)
//→ 설명: getClass()는 Object 클래스의 메서드로, 해당 객체의 런타임 클래스 정보를 반환합니다.
// 예: studentScore.getClass()를 호출하면 "class java.util.TreeMap"이 출력됩니다.
// 실무에서는 디버깅이나 리플렉션(Reflection) 작업 시 사용되며,
// 일반적인 비즈니스 로직에서는 거의 사용되지 않습니다.
// 코드에는 등장하지 않았으므로 추후 학습 시 참고하시면 됩니다.
//→ 관련 코드: (코드에 없음)
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• entrySet() - Map의 모든 키-값 쌍을 Set<Map.Entry> 형태로 반환
//└ 어원: entry(항목) + set(집합), 즉 "항목들의 집합"
//• Map.Entry - 키와 값을 하나의 객체로 묶은 인터페이스
//└ 어원: entry는 "항목, 기입", Map 내부의 하나의 데이터 단위를 의미
//• getKey() - Entry 객체에서 키(Key)를 반환
//• getValue() - Entry 객체에서 값(Value)을 반환
//• get(key) - 주어진 키에 해당하는 값을 반환, 없으면 null 반환
//• put(key, value) - 키-값 쌍을 Map에 저장, 키가 중복되면 값이 덮어씌워짐
//• TreeMap - Red-Black Tree 구조로 키를 자동 정렬하는 Map 구현체
//└ 어원: Tree(트리 구조) + Map(키-값 저장소)
//
//============================================
//막혔던 부분
//============================================
//• "entrySet은 뭐야. entry는 Map에만 있는 개념이던가?"
//→ 검색어: "Java Map.Entry 개념", "entrySet() 사용법", "Java Map traversal"
//
//• "Map.Entry<String, Integer> entry:studentScore.entrySet()는 문법 찾기가 쉽지 않군"
//→ 검색어: "Java enhanced for loop Map", "Java iterate over map", "entrySet for-each"
//
//• "studentScore.get(studentName)도 쉬운데, 스스로는 떠올리지 못했어."
//→ 검색어: "Java Map get() method", "HashMap 값 조회", "Map key로 value 가져오기"
//
//• "getClass는 뭐지"
//→ 검색어: "Java getClass() 메서드", "Object getClass 사용법", "Java reflection basics"
