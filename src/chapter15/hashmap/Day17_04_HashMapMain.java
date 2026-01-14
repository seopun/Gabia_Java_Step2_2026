//#
package chapter15.hashmap;

import java.util.Hashtable;
import java.util.Map;
import java.util.Scanner;

public class Day17_04_HashMapMain {

	public static void main(String[] args) {

		// #1. Hashtable 객체 생성을 이용한 동기화 작업
		Hashtable<String, Integer> inventory = new Hashtable<String, Integer>();

		// 상품명과 재고 수량을 키와 값으로 Hashtable에 추가
		inventory.put("apple", 50);
		inventory.put("banana", 30);
		inventory.put("grape", 20);
		inventory.put("Mango", 10);

		// 상품 재고 출력
		System.out.println("----------상품 재고 출력----------");
		for (Map.Entry<String, Integer> entry : inventory.entrySet()) { // 왜 안 되나 했더니, 복붙하고 Entry<String, String> 을 안
																		// 고쳤네
			System.out.println(entry.getKey() + ": " + entry.getValue() + "개");
		}

		// 특정 상품의 재고 확인
		Scanner scan = new Scanner(System.in);
		System.out.print("\n재고를 확인할 상품명을 입력하세요: ");
		String product = scan.nextLine(); // key

		if (inventory.containsKey(product)) {
			System.out.println(product + "의 재고는: " + inventory.get(product) + "개입니다.");
		} else {
			System.out.println("해당 상품은 재고에 없습니다.");
		}

		// 상품 재고 업데이트
		System.out.print("\n재고를 업데이트할 상품명을 입력하세요: ");
		String updateProduct = scan.nextLine(); // Key(Mango)

		if (inventory.containsKey(updateProduct)) {
			System.out.print("추가할 수량을 입력하세요: ");
			int addQuantity = scan.nextInt(); // value(50)
			inventory.put(updateProduct, inventory.get(updateProduct) + addQuantity);
			System.out.println(updateProduct + "의 재고는 현재 " + inventory.get(updateProduct) + "개 입니다.");
		} else {
			System.out.println("해당 상품은 재고에 없습니다.");
//			System.out.print("수량을 입력하세요: ");
//			int addNewQuantity = scan.nextInt();
//			inventory.put(updateProduct, addNewQuantity);
		}

	}// main
}
// containsKey는 boolean
// inventory라는 가방 안에서 get을 통해서 상품명을 꺼내옴.
// 오타라도 나면 오류날 수 있으므로 예외처리 필수. containsKey를 쓰면 편함.
// 업데이트니까 기존 값(inventory.get(updateProduct))에 +를 하는구나.
// 근데 입력할 때 mango라고 적으면 어떻게 되는 거임? -> 하드코딩해야 한다는 모양.

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day17_04_HashMapMain.java
//주제: Hashtable을 활용한 재고 관리 시스템
//작성일: 2026년 1월 13일
//============================================
//
//[코드 핵심 개념 - Hashtable과 재고 업데이트 로직]
//→ Hashtable로 상품명(key)과 재고량(value)을 관리했습니다.
//→ containsKey로 존재 확인 후 get/put으로 조회/수정하는 패턴을 사용했습니다.
//
//1. "containsKey는 boolean"
//→ 판단: (맞음)
//→ 설명: containsKey(key)는 해당 key가 존재하면 true, 없으면 false를 반환합니다.
//       if문 조건으로 사용하기 적합합니다.
//→ 관련 코드: if (inventory.containsKey(product))
//
//2. "inventory라는 가방 안에서 get을 통해서 상품명을 꺼내옴."
//→ 판단: (거칠지만 맞음)
//→ 설명: 정확히는 "상품명(key)을 주면 재고량(value)을 꺼내옴"입니다.
//       get(product)는 product라는 key에 해당하는 value(Integer)를 반환합니다.
//       "상품명을 꺼낸다"가 아니라 "상품명으로 재고량을 찾는다"가 정확한 표현입니다.
//→ 관련 코드: inventory.get(product)
//
//3. "오타라도 나면 오류날 수 있으므로 예외처리 필수. containsKey를 쓰면 편함."
//→ 판단: (맞음)
//→ 설명: containsKey 없이 바로 get()을 호출하면 null이 반환될 수 있습니다.
//       
//       [위험한 코드]
//       int quantity = inventory.get("없는상품"); // NullPointerException
//       
//       [안전한 코드]
//       if (inventory.containsKey("없는상품")) {
//           int quantity = inventory.get("없는상품");
//       }
//       
//       실무에서는 getOrDefault("상품명", 0)을 사용하기도 합니다.
//→ 관련 코드: containsKey 체크 후 get 호출
//
//4. "업데이트니까 기존 값(inventory.get(updateProduct))에 +를 하는구나."
//→ 판단: (맞음)
//→ 설명: 재고 증가 로직입니다.
//       
//       [동작 흐름]
//       1. 현재 재고 조회: inventory.get(updateProduct) → 예: 10개
//       2. 추가 수량 입력: addQuantity → 예: 50개
//       3. 합계 계산: 10 + 50 = 60개
//       4. 같은 key로 put: inventory.put(updateProduct, 60)
//       
//       HashMap/Hashtable에서 같은 key로 put하면 value가 덮어씌워집니다.
//       이것이 "업데이트"의 원리입니다.
//→ 관련 코드: inventory.put(updateProduct, inventory.get(updateProduct) + addQuantity)
//
//5. "근데 입력할 때 mango라고 적으면 어떻게 되는 거임? -> 하드코딩해야 한다는 모양."
//→ 판단: (맞음)
//→ 설명: 대소문자를 구분하므로 "Mango"와 "mango"는 다른 key입니다.
//       
//       [문제 상황]
//       - Hashtable에 저장: "Mango" (대문자 M)
//       - 사용자 입력: "mango" (소문자 m)
//       - containsKey("mango") → false (상품 없음)
//       
//       [해결 방법]
//       1. 입력값을 소문자로 통일: product.toLowerCase()
//       2. key를 저장할 때 소문자로 통일: inventory.put("mango", 10)
//       3. 대소문자 무시 검색 로직 추가 (복잡함)
//       
//       실무에서는 보통 key를 소문자로 통일하거나, DB에서 LOWER() 함수를 사용합니다.
//→ 관련 코드: inventory.put("Mango", 10)
//
//6. "왜 안 되나 했더니, 복붙하고 Entry<String, String> 을 안 고쳤네"
//→ 판단: (맞음)
//→ 설명: Hashtable<String, Integer>인데 Entry<String, String>으로 쓰면 타입 불일치 에러가 발생합니다.
//       제네릭 타입은 선언부와 사용부가 일치해야 합니다.
//       Entry<String, Integer>로 수정해야 getValue()가 Integer를 반환합니다.
//→ 관련 코드: Map.Entry<String, Integer> entry
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• Hashtable - HashMap과 유사하지만 동기화(thread-safe) 지원
//└ 멀티스레드 환경에서 안전, 단일 스레드는 HashMap이 더 빠름
//• getOrDefault(key, defaultValue) - key 없으면 기본값 반환
//└ null 체크 불필요
//• put으로 업데이트 - 같은 key에 새 value를 넣으면 덮어쓰기
//============================================
//보충 개념
//============================================
//• 대소문자 문제 해결
//입력값 통일: String product = scan.nextLine().toLowerCase();
//저장 시 통일: inventory.put("mango", 10);
//
//• getOrDefault 활용
//int quantity = inventory.getOrDefault(product, 0);
//if (quantity == 0) { System.out.println("재고 없음"); }
