//#
package chapter15.hashmap;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Day17_03_MapDifference {

	public static void main(String[] args) {

		// HashMap 객체 생성 및 데이터 추가
		Map<String, String> hashMap = new HashMap<String, String>();

		hashMap.put("apple", "red");
		hashMap.put("banana", "yellow");
		hashMap.put("grape", "purple");
		hashMap.put("orange", "orange");

		// HashMap 출력(순서가 보장되지 않음)
		System.out.println("----------HashMap 출력(순서가 보장되지 않음)----------");
		for (Map.Entry<String, String> entry : hashMap.entrySet()) {
			System.out.println(entry.getKey() + ": " + entry.getValue());
		}
		
		Map<String, String> linkedhashMap = new LinkedHashMap<String, String>();
		
		linkedhashMap.put("apple", "red");
		linkedhashMap.put("banana", "yellow");
		linkedhashMap.put("grape", "purple");
		linkedhashMap.put("orange", "orange");

		// HashMap 출력(순서가 보장되지 않음)
		System.out.println("----------LinkedHashMap 출력(순서가 보장)----------");
		for (Map.Entry<String, String> entry : linkedhashMap.entrySet()) {
			System.out.println(entry.getKey() + ": " + entry.getValue());
		}

	}
}
// 넣는 건 put
// entrySet. (size가 아니네)
// (Map.Entry<String, String> entry : linkedhashMap.entrySet()를 못 외우겠어

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day17_03_MapDifference.java
//주제: HashMap vs LinkedHashMap (순서 보장 차이)
//작성일: 2026년 1월 13일
//============================================
//
//[코드 핵심 개념 - entrySet과 Map 순회]
//→ HashMap은 입력 순서를 보장하지 않고, LinkedHashMap은 입력 순서를 유지합니다.
//→ entrySet()과 for-each문으로 Map의 모든 key-value 쌍을 순회했습니다.
//
//1. "넣는 건 put"
//→ 판단: (맞음)
//→ 설명: Map 계열은 모두 put(key, value)로 데이터를 저장합니다.
//       List는 add, Map은 put, Queue는 offer로 메서드 이름이 다릅니다.
//→ 관련 코드: map.put("apple", "red")
//
//2. "entrySet. (size가 아니네)"
//→ 판단: (맞음)
//→ 설명: entrySet()은 Map의 모든 Entry(key-value 쌍)를 Set으로 반환합니다.
//       size()는 개수만 반환하지만, entrySet()은 실제 데이터를 순회할 수 있게 해줍니다.
//       
//       [Map 순회 방법]
//       - keySet(): key만 가져와서 순회
//       - entrySet(): key-value 쌍을 한 번에 가져와 순회 (더 효율적)
//       - values(): value만 순회
//→ 관련 코드: hashMap.entrySet()
//
//3. "(Map.Entry<String, String> entry : linkedhashMap.entrySet()를 못 외우겠어"
//→ 판단: (맞음 - 핵심 질문)
//→ 설명: 이 문법은 for-each문으로 Map을 순회하는 표준 패턴입니다.
//       
//       [문법 분해]
//       - Map.Entry<String, String>: key와 value를 함께 담는 Entry 타입
//       - entry: 각 Entry 객체를 담을 변수명 (임의로 변경 가능)
//       - linkedhashMap.entrySet(): Map의 모든 Entry를 Set으로 변환
//       
//       [외우는 팁]
//       "Map의 각 Entry를 하나씩 꺼내서 entry 변수에 담는다"로 이해하면 됩니다.
//       entry.getKey()로 key 접근, entry.getValue()로 value 접근합니다.
//       
//       실무에서는 람다식을 더 많이 씁니다:
//       map.forEach((key, value) -> System.out.println(key + ": " + value));
//→ 관련 코드: for (Map.Entry<String, String> entry : hashMap.entrySet())
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• HashMap - 순서 보장 안 함, 가장 빠름 (O(1))
//└ 내부: 해시 테이블만 사용
//• LinkedHashMap - 입력 순서 보장 (FIFO)
//└ 내부: 해시 테이블 + 이중 연결 리스트
//• entrySet() - Map의 모든 key-value 쌍을 Set<Entry>로 반환
//• Map.Entry<K, V> - key와 value를 함께 담는 내부 클래스
//- getKey(): key 반환
//- getValue(): value 반환
//============================================
//보충 개념
//============================================
//• HashMap vs LinkedHashMap 선택 기준
//- 순서 불필요, 성능 중요 → HashMap
//- 입력 순서 유지 필요 (캐시, LRU 등) → LinkedHashMap
//
//• Map 순회 3가지 방법
//1. keySet(): for (String key : map.keySet())
//2. entrySet(): for (Map.Entry<K,V> entry : map.entrySet())
//3. forEach: map.forEach((k, v) -> ...)
