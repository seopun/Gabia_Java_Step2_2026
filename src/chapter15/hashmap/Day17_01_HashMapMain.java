//#
package chapter15.hashmap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class Day17_01_HashMapMain {

	public static void main(String[] args) {

		Map<String, Integer> map = new HashMap<String, Integer>();

		map.put("김우진", 85);
		map.put("이수정", 90);
		map.put("박진영", 98);
		map.put("정하나", 75);
		System.out.println("총 Entry 수: " + map.size());

		// 객체 찾기
		System.out.println("\n이수정: " + map.get("이수정"));
		System.out.println();

		// 객체 키 모두 받기
		Set<String> keySet = map.keySet();
		// iterator 라는 반복구조
		Iterator<String> keyIterator = keySet.iterator();

		while (keyIterator.hasNext()) {
			String key = keyIterator.next();
			Integer value = map.get(key);
			System.out.println(key+ ": " +value);
			
		}
		
		map.clear();
		System.out.println("총 Entry 수: "+map.size());
		

	}

}
// 앞의 것이 Key. 뒤의 것이 Value
// Map<String, Integer>에서 <String, Integer>는 고정이 아님.
// map.size를 엔트리라고 한다.
// 제이슨? 은 다 읽는다. 예전에는 메모장을 쓰기도 했다.
// key는 Set으로 받아야 한다.
// iterator라는 것도 있었지. 뭐더라. for문을 써도 된다.
// hasNext()가 뭐더라.
// 뭐여 get도 숫자를 빼오는 역할이던가? 확인만 하는 게 뭐더라.


//============================================
//코드 리뷰 및 분석 리포트
//파일: Day17_01_HashMapMain.java
//주제: HashMap 구조, keySet + Iterator 순회
//작성일: 2026년 1월 13일
//============================================
//
//[코드 핵심 개념 - Key/Value 쌍과 Map 순회]
//→ HashMap에 키/값 쌍을 저장하고, keySet과 Iterator로 전체 엔트리를 순회했습니다.
//→ put, get, size, clear 같은 Map의 기본 연산을 실습했습니다.
//
//1. "앞의 것이 Key. 뒤의 것이 Value"
//→ 판단: (맞음)
//→ 설명: put(key, value)에서 첫 번째 인자가 key, 두 번째 인자가 value입니다.
//Map<String, Integer>에서는 String이 key, Integer가 value 타입입니다.
//→ 관련 코드: map.put("김우진", 85);
//
//2. "Map<String, Integer>에서 <String, Integer>는 고정이 아님."
//→ 판단: (맞음)
//→ 설명: 제네릭 타입이므로 Map<String, Integer>, Map<Integer, String>, Map<String, String> 등 자유롭게 바꿀 수 있습니다.
//단, 하나의 Map 인스턴스 안에서는 타입이 고정됩니다.
//→ 관련 코드: Map<String, Integer> map = new HashMap<String, Integer>();
//
//3. "map.size를 엔트리라고 한다."
//→ 판단: (거칠지만 맞음)
//→ 설명: size()는 "엔트리 개수"를 반환합니다. 엔트리(entry)는 key-value 쌍 한 개를 의미합니다.
//"총 Entry 수"라는 표현은 맞지만, 메서드 이름은 size()입니다.
//→ 관련 코드: map.size()
//
//4. "제이슨? 은 다 읽는다. 예전에는 메모장을 쓰기도 했다."
//→ 판단: (틀림/오해)
//→ 설명: JSON은 단순히 데이터를 표현하는 문자열 포맷이며, HashMap이 자동으로 JSON을 "다 읽는" 것은 아닙니다.
//JSON 문자열을 HashMap으로 변환하려면 Jackson, Gson 같은 라이브러리로 파싱해야 합니다.
//HashMap은 "키-값 구조"가 JSON의 객체 구조와 비슷해서 자주 함께 쓰일 뿐입니다.
//→ 관련 코드: Map 구조와 JSON 개념 혼동
//
//5. "key는 Set으로 받아야 한다."
//→ 판단: (맞음)
//→ 설명: map.keySet()은 Map의 모든 key를 "중복 없는 Set"으로 반환합니다.
//key는 중복될 수 없기 때문에 Set이 적합한 반환 타입입니다.
//→ 관련 코드: Set<String> keySet = map.keySet();
//
//6. "iterator라는 것도 있었지. 뭐더라. for문을 써도 된다."
//→ 판단: (맞음)
//→ 설명: keySet.iterator()는 Set을 순회하기 위한 Iterator를 반환합니다.
//while(hasNext()) + next() 패턴으로 순회할 수 있고, 향상된 for문으로도 대체 가능합니다.
//for (String key : keySet) { ... } 형태가 더 간결합니다.
//→ 관련 코드: Iterator<String> keyIterator = keySet.iterator();
//
//7. "hasNext()가 뭐더라."
//→ 판단: (맞음 - 핵심 질문)
//→ 설명: hasNext()는 "다음 요소가 있는지"를 boolean으로 알려주는 메서드입니다.
//true면 next()를 호출해도 안전하다는 뜻입니다.
//while (iterator.hasNext())는 "더 이상 읽을 요소가 없을 때까지 반복"이라는 전형적인 패턴입니다.
//→ 관련 코드: while (keyIterator.hasNext()) {
//
//8. "뭐여 get도 숫자를 빼오는 역할이던가? 확인만 하는 게 뭐더라."
//→ 판단: (거칠지만 맞음)
//→ 설명: get(key)는 "해당 key의 value를 가져오는" 메서드입니다. 읽기 전용이며 Map을 변경하지 않습니다.
//key 존재 여부를 확인하려면 containsKey(key)를 사용합니다. 둘은 역할이 다릅니다.
//- get(key): 값 반환 (없으면 null)
//- containsKey(key): 키 존재 여부(boolean)
//→ 관련 코드: map.get("이수정"), map.get(key)
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//- put(K key, V value) - key에 value를 저장하거나 덮어씀
//- get(Object key) - key에 해당하는 value를 반환 (없으면 null)
//- size() - 엔트리 개수(키-값 쌍 개수)를 반환
//- clear() - 모든 엔트리를 삭제
//- keySet() - 모든 key를 Set으로 반환 (중복 없음)
//- Iterator<E>
//- hasNext() : 다음 요소가 있으면 true
//- next() : 다음 요소 반환
//- containsKey(Object key) - 해당 key가 존재하는지 확인 (boolean)
//
//============================================
//막혔던 부분
//============================================
//- hasNext() 의미가 헷갈릴 때
//→ 검색어: "Java Iterator hasNext next 사용법", "자바 iterator 예제"
//
//- get과 containsKey 차이
//→ 검색어: "Java HashMap get vs containsKey", "map key 존재 여부 확인"