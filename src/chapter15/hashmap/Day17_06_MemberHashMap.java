//#Iterator #HashMap
package chapter15.hashmap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

public class Day17_06_MemberHashMap {

	private HashMap<Integer, String> haspMap;

	// 생성자(HashMap 참조 메모리 확보)
	public Day17_06_MemberHashMap() { // 아, 젠장. 이걸 혼자서 생각 못 해냈어.
		haspMap = new HashMap<Integer, String>();
	}
	
	//addMember(멤버의 객체)
	public void addMember(Day17_06_Member member) {
		haspMap.put(member.memberId(), member.memberName());
	}

	//removeMember: hashMap.containsKey(memberId)
	public boolean removeMember(int memberId) {
		
		while(haspMap.containsKey(memberId)) {
			haspMap.remove(memberId);
			System.out.println();
			return true;
		}
		System.out.println(memberId+"가 존재하지 않습니다.");
		System.out.println();
		return false;
	} // 강사님이 짜신 코드
	
	
	/*
	public void removeMember(Integer memberId) {
		if (haspMap.containsKey(memberId)) {
			haspMap.remove(memberId);
			System.out.println(memberId+"번 학생의 데이터가 삭제되었습니다.");
		} else {
			System.out.println(memberId+"번 학생의 데이터는 존재하지 않습니다.");
		}
		
	}
	*/
	

	public void showAllMember() {
		Iterator<Integer> ir=haspMap.keySet().iterator();
		
		while (ir.hasNext()) {
			int key = ir.next(); //자동 언박싱
			String member = haspMap.get(key);
			System.out.println(member);
		} // - 강사님이 짜신 코드
			
		
		/*
		Set<Integer> keySet = haspMap.keySet();
		Iterator<Integer> keyIterator = keySet.iterator();
		
		while (keyIterator.hasNext()) {
			Integer key = keyIterator.next();
			String value = haspMap.get(key);
			System.out.println(key+ ": " +value);
			
		}*/ // - 내가 슬쩍해온 코드. Set이 필요 없는 건가.
		// 어라, member만 읽으면 되는 거였어?
		
	}

}// class
// ArrayList를 쓰고 안 쓰고를 결정하는 기준이 뭔지 모르겠네.
// 아, 젠장. put <Integer, String>에서 전자는 member.memberId(), member.memberName()면 되는구나.
// Iterator는 그냥 다른 코드에서 복붙한 거라 어떻게 실행되는 건지 잘 모르겠음.
// 생성자 생성 저렇게 할 수도 있는 거였구나. 젠장할. 자동완성으로 되는 게 아니군.
// for (Member m : hashMap.values()) {
// System.out.println(m);
// } 도 가능은 하지만, Iterator 쪽이 더 효율이 좋긴 하다.

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day17_06_MemberHashMap.java (강사 코드 버전)
//주제: HashMap 래핑 클래스 설계 (코드 비교)
//작성일: 2026년 1월 13일
//============================================
//
//[코드 핵심 개념 - record 객체를 HashMap에 저장]
//→ Day17_06_Member(record)를 받아서 id는 key로, name은 value로 저장했습니다.
//→ 앞서 분석한 코드와 동일한 구조이므로 추가 주석만 분석합니다.
//
//1. "Set이 필요 없는 건가."
//→ 판단: (맞음)
//→ 설명: 필요 없습니다. Set 변수는 중간 단계일 뿐입니다.
//       
//       [사용자 코드 - 2단계]
//       Set<Integer> keySet = haspMap.keySet();
//       Iterator<Integer> keyIterator = keySet.iterator();
//       
//       [강사 코드 - 1단계(메서드 체이닝)]
//       Iterator<Integer> ir = haspMap.keySet().iterator();
//       
//       keySet()의 반환값에 바로 .iterator()를 호출하므로 중간 변수가 불필요합니다.
//       실무에서는 강사 방식이 더 간결하고 일반적입니다.
//→ 관련 코드: haspMap.keySet().iterator()
//
//2. "어라, member만 읽으면 되는 거였어?"
//→ 판단: (맞음)
//→ 설명: 요구사항에 따라 다릅니다.
//       
//       [사용자 코드]
//       System.out.println(key + ": " + value);
//       → key(학번)와 value(이름)을 함께 출력
//       
//       [강사 코드]
//       System.out.println(member);
//       → value(이름)만 출력
//       
//       어느 쪽이 맞다/틀리다가 아니라 "무엇을 보여주고 싶은가"에 따른 선택입니다.
//       학번까지 보여주는 게 더 정보가 많으므로 사용자 코드가 더 유용할 수 있습니다.
//→ 관련 코드: System.out.println(member) vs System.out.println(key + ": " + value)
//
//3. "자동 언박싱"
//→ 판단: (맞음)
//→ 설명: int key = ir.next()는 자동 언박싱입니다.
//       
//       [동작 원리]
//       - Iterator<Integer>의 next()는 Integer 객체를 반환
//       - int 변수에 대입하면 자동으로 Integer → int 변환 (언박싱)
//       - Integer key = ir.next()로 받아도 되지만, int가 더 가볍습니다.
//→ 관련 코드: int key = ir.next()
//
//4. "강사님이 짜신 removeMember 코드"
//→ 판단: (거칠지만 맞음)
//→ 설명: 강사 코드에는 논리적 문제가 있습니다.
//       
//       [강사 코드 분석]
//       while(haspMap.containsKey(memberId)) {
//           haspMap.remove(memberId);
//           return true;
//       }
//       
//       while을 쓸 이유가 없습니다. 한 번만 실행되고 return true로 빠져나가기 때문입니다.
//       if로 바꿔야 논리적으로 맞습니다.
//       
//       [개선된 코드]
//       if (haspMap.containsKey(memberId)) {
//           haspMap.remove(memberId);
//           return true;
//       }
//       System.out.println(memberId + "가 존재하지 않습니다.");
//       return false;
//       
//       사용자의 원래 코드(if-else 방식)가 더 명확하고 좋습니다.
//       강사 코드의 장점은 boolean 반환으로 호출부에서 결과를 확인할 수 있다는 점입니다.
//→ 관련 코드: while(haspMap.containsKey(memberId))
//
//5. "for (Member m : hashMap.values()) { System.out.println(m); } 도 가능은 하지만, Iterator 쪽이 더 효율이 좋긴 하다."
//→ 판단: (거칠지만 맞음)
//→ 설명: 성능 차이는 거의 없습니다. 가독성 차이만 있습니다.
//       
//       [for-each vs Iterator 비교]
//       - for-each: 간결, 읽기 쉬움
//       - Iterator: 순회 중 remove() 가능
//       
//       "Iterator가 더 효율적"이라는 말은 과거 버전(Java 5 이전)의 이야기입니다.
//       현대 자바에서는 for-each가 내부적으로 Iterator를 사용하므로 성능 차이가 없습니다.
//       
//       단, HashMap은 순회 중 remove()를 해야 한다면 Iterator.remove()를 써야 합니다.
//       for-each로 순회 중 map.remove()를 호출하면 ConcurrentModificationException 발생합니다.
//       
//       현재 코드는 단순 출력이므로 for-each가 더 간결하고 좋습니다.
//→ 관련 코드: Iterator vs for-each 선택
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• 메서드 체이닝 - 반환값에 바로 메서드 호출
//└ map.keySet().iterator() 같은 형태
//• 자동 언박싱(Auto-unboxing) - Wrapper 타입을 기본 타입으로 자동 변환
//└ Integer → int
//• boolean 반환 - 메서드 성공/실패를 호출부에 알림
//└ if (removeMember(id)) { ... }
//============================================
//보충 개념
//============================================
//• for-each vs Iterator (실무 선택 기준)
//- 단순 순회: for-each (간결)
//- 순회 중 삭제: Iterator (안전)
//
//• 코드 개선 포인트
//1. while → if로 변경
//2. 삭제 성공 메시지 추가
//3. key + value 함께 출력하는 게 더 유용

