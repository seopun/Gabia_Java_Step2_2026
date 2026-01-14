//#
package chapter15.hashmap;

import java.util.Collections;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.Scanner;

public class Day17_05_HashMapMain {

	public static void main(String[] args) {

		// #1. Collections.synchronizedMap 객체 생성을 이용한 동기화 작업
		Map<String, Integer> inventory = Collections.synchronizedMap(new HashMap<>()); // 왜 <>가 붙는거지
		
		// 상품명과 재고 수량을 키와 값으로 HashMap에 추가
		inventory.put("apple", 50);
		inventory.put("banana", 30);
		inventory.put("grape", 20);
		inventory.put("Mango", 10);

		// 상품 재고 출력
		System.out.println("----------상품 재고 출력----------");
		for (Map.Entry<String, Integer> entry : inventory.entrySet()) { //왜 안 되나 했더니, 복붙하고 Entry<String, String> 을 안 고쳤네
			System.out.println(entry.getKey() + ": " + entry.getValue()+"개");
		}
		
		//특정 상품의 재고 확인
		Scanner scan = new Scanner(System.in);
		System.out.print("\n재고를 확인할 상품명을 입력하세요: ");
		String product = scan.nextLine(); //key
		
		if(inventory.containsKey(product)) {
			System.out.println(product+"의 재고는: "+inventory.get(product)+"개입니다.");
		} else {
			System.out.println("해당 상품은 재고에 없습니다.");
		}
		
		// 상품 재고 업데이트
		System.out.print("\n재고를 업데이트할 상품명을 입력하세요: ");
		String updateProduct = scan.nextLine(); //Key(Mango)
		
		if(inventory.containsKey(updateProduct)) {
			System.out.print("추가할 수량을 입력하세요: ");
			int addQuantity = scan.nextInt(); // value(50)
			inventory.put(updateProduct, inventory.get(updateProduct) + addQuantity);
			System.out.println(updateProduct + "의 재고는 현재 "+inventory.get(updateProduct)+"개 입니다.");
		} else {
			System.out.println("해당 상품은 재고에 없습니다.");
//			System.out.print("수량을 입력하세요: ");
//			int addNewQuantity = scan.nextInt();
//			inventory.put(updateProduct, addNewQuantity);
		}
		
		
		
		
		
		
		
		
		
	}//main
}
// Collections.synchronizedMap이 좀 더 기능이 많다고?

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day17_05_HashMapMain.java
//주제: Collections.synchronizedMap을 이용한 동기화
//작성일: 2026년 1월 13일
//============================================
//
//[코드 핵심 개념 - 동기화된 HashMap 생성]
//→ Collections.synchronizedMap()으로 HashMap을 감싸서 멀티스레드 환경에서 안전하게 만들었습니다.
//→ 기능 자체는 Hashtable과 동일하지만, 생성 방식과 유연성에서 차이가 있습니다.
//
//1. "왜 <>가 붙는거지"
//→ 판단: (맞음)
//→ 설명: new HashMap<>()는 다이아몬드 연산자입니다.
//       
//       [전체 형태]
//       new HashMap<String, Integer>() → 타입 명시
//       
//       [다이아몬드 연산자]
//       new HashMap<>() → 타입 생략 (Java 7+)
//       
//       왼쪽에 Map<String, Integer>로 타입이 선언되어 있으므로,
//       오른쪽에서 <String, Integer>를 반복할 필요 없이 <>만 써도 자동 추론됩니다.
//       
//       코드 간결화를 위한 문법입니다.
//→ 관련 코드: new HashMap<>()
//
//2. "Collections.synchronizedMap이 좀 더 기능이 많다고?"
//→ 판단: (틀림/오해)
//→ 설명: 기능이 더 많은 게 아니라 "유연성이 더 높다"가 정확합니다.
//       
//       [Hashtable]
//       - 클래스 자체가 동기화됨 (레거시)
//       - 변경 불가, 무조건 동기화됨
//       - null key/value 불가
//       
//       [Collections.synchronizedMap]
//       - HashMap을 동기화로 "감싸는" 방식
//       - 필요할 때만 동기화 적용 가능
//       - HashMap, TreeMap, LinkedHashMap 등 어떤 Map이든 동기화 가능
//       - null key/value 가능 (내부 Map에 따라)
//       
//       [장점]
//       평소에는 HashMap 사용 → 빠름
//       멀티스레드 환경에서만 synchronizedMap 사용 → 유연함
//       
//       실무에서는 Hashtable보다 synchronizedMap이나 ConcurrentHashMap을 더 선호합니다.
//→ 관련 코드: Collections.synchronizedMap(new HashMap<>())
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• Collections.synchronizedMap(Map) - Map을 동기화된 Map으로 감싸기
//└ 반환 타입: Map (인터페이스)
//• 다이아몬드 연산자 <> - 타입 추론으로 제네릭 생략 (Java 7+)
//• 동기화(Synchronization) - 멀티스레드 환경에서 안전하게 데이터 접근
//============================================
//보충 개념
//============================================
//• Hashtable vs Collections.synchronizedMap
//- Hashtable: 레거시, 항상 동기화, 느림
//- synchronizedMap: 현대적, 선택적 동기화, 유연함
//
//• 실무 권장 순서
//1. 단일 스레드 → HashMap (빠름)
//2. 멀티 스레드 → ConcurrentHashMap (가장 빠름)
//3. 호환성 필요 → Collections.synchronizedMap
//4. 레거시 코드 → Hashtable
