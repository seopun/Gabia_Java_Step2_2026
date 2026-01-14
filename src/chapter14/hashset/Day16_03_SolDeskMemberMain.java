//2026.01.12. 마지막 class
//#컬렉션 #add #hashCode()
package chapter14.hashset;

public class Day16_03_SolDeskMemberMain {

	public static void main(String[] args) {

		//Day16_03_SolDeskMember의 객체(멤버)가 저장될 수 있는 HashSet이 생성됨
		Day16_03_SolDeskMemberManager manager = new Day16_03_SolDeskMemberManager();
		
		//회원가입할 때 필요한 정보를 저장
		//addMember 메서드를 실행하기 위해서는 객체가 필요
		Day16_03_SolDeskMember member1 = new Day16_03_SolDeskMember(1001, "이자바");
		Day16_03_SolDeskMember member2 = new Day16_03_SolDeskMember(1002, "김자바");
		Day16_03_SolDeskMember member3 = new Day16_03_SolDeskMember(1003, "박자바");
		Day16_03_SolDeskMember member4 = new Day16_03_SolDeskMember(1004, "정자바");
		
		manager.addMember(member1);
		manager.addMember(member2);
		manager.addMember(member3);
		manager.addMember(member4);
		
		manager.showAllMember();
		
		//만약 중복이 있다면?
		manager.addMember(new Day16_03_SolDeskMember(1003, "박자바"));
		
		//전체 회원 목록
		System.out.println("=====================전체 회원 목록=====================");
		manager.showAllMember();
		
		
	}

}
//Day16_03_SolDeskMemberManager는 일반 객체. 컬렉션이 아니다. add가 안 됨. <- 무슨 말인지 이해가 잘 안 됨.
//컬렉션이 뭐더라? 하나 배우면 하나 잊어버리는 느낌?
//toString은 멤버에서 해놔야 함
//멤버에서 hashCode까지 하니까 값이 순서대로 나오기 시작함. 왜일까?

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day16_03_SolDeskMemberMain.java
//주제: 회원 관리 시스템 실행 및 중복 테스트
//작성일: 2026년 1월 12일
//============================================
//
//[코드 핵심 개념 - Manager를 통한 회원 CRUD]
//→ Manager 객체를 통해 회원 추가 및 조회 기능을 사용합니다.
//
//1. "Day16_03_SolDeskMemberManager는 일반 객체. 컬렉션이 아니다. add가 안 됨. <- 무슨 말인지 이해가 잘 안 됨."
//→ 판단: (거칠지만 맞음)
//→ 설명: Manager는 컬렉션이 아니므로 직접 add()를 호출할 수 없습니다.
// 
// 차이점:
// • members.add(member1); // members는 Set이므로 add() 가능
// • manager.add(member1); // 컴파일 에러! Manager는 일반 클래스라서 add() 없음
// • manager.addMember(member1); // OK, Manager가 제공하는 메서드 사용
// 
// Manager 내부에서는 members.add()를 사용하지만,
// 외부에서는 manager.addMember()를 사용해야 합니다.
//→ 관련 코드: manager.addMember(member1);
//
//2. "컬렉션이 뭐더라? 하나 배우면 하나 잊어버리는 느낌?"
//→ 판단: (질문/재확인 필요)
//→ 설명: 컬렉션은 여러 객체를 모아서 관리하는 자료구조의 총칭입니다.
// 
// 컬렉션 종류:
// • List: 순서 있음, 중복 허용 (ArrayList, LinkedList)
// • Set: 순서 없음, 중복 불허 (HashSet, TreeSet)
// • Queue: 대기열 구조 (LinkedList, PriorityQueue)
// • Map: 키-값 쌍 저장 (HashMap, TreeMap)
// 
// Manager는 컬렉션이 아닙니다. Manager는 내부에 컬렉션(members)을 가지고 있는 일반 클래스입니다.
//→ 관련 개념: 컬렉션 프레임워크
//
//3. "toString은 멤버에서 해놔야 함"
//→ 판단: (맞음)
//→ 설명: toString()은 출력하고자 하는 객체(SolDeskMember)에 정의해야 합니다.
// showAllMember()에서 System.out.println(member);를 호출하면
// member.toString()이 자동 호출됩니다.
// Manager 클래스가 아니라 Member 클래스에 toString()이 있어야 합니다.
//→ 관련 코드: System.out.println(member); (showAllMember 내부)
//
//4. "멤버에서 hashCode까지 하니까 값이 순서대로 나오기 시작함. 왜일까?"
//→ 판단: (오해)
//→ 설명: hashCode()를 구현했다고 순서대로 나오는 것은 아닙니다.
// 
// 실제 이유:
// HashSet은 순서를 보장하지 않습니다. 다만, hashCode()를 memberId로 반환하면
// 비슷한 ID끼리 같은 버킷에 저장될 가능성이 높아서 "우연히" 순서대로 보일 수 있습니다.
// 하지만 이것은 보장되지 않으며, 데이터가 많아지면 순서가 섞입니다.
// 
// 순서가 필요하다면:
// • TreeSet 사용: 자동 정렬 (ID 순서)
// • LinkedHashSet 사용: 삽입 순서 유지
// 
// 현재는 우연일 뿐, HashSet의 특성이 아닙니다.
//→ 올바른 멘탈 모델: HashSet은 순서를 보장하지 않으며, 순서가 필요하면 TreeSet이나 LinkedHashSet을 사용해야 합니다.
//→ 관련 코드: members = new HashSet<Day16_03_SolDeskMember>();
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• 컬렉션(Collection) - 여러 객체를 담는 자료구조 (List, Set, Queue 등)
//• Manager 패턴 - 컬렉션을 내부에 두고 비즈니스 로직으로 감싸는 설계
//• HashSet 출력 순서 - 순서 보장 안 됨, 해시코드 기반 무작위
//
//============================================
//막혔던 부분
//============================================
//• Manager가 컬렉션이 아닌 이유
//→ 검색어: "Java 컬렉션 정의", "일반 클래스 vs 컬렉션"
//
//• HashSet 출력 순서
//→ 검색어: "HashSet 순서 보장", "HashSet vs TreeSet 순서"

//============================================
//번외: hashCode()의 역할과 필요성
//============================================

//hashCode()는 객체를 정수값으로 변환하는 메서드입니다.

//역할:
//HashSet, HashMap 같은 해시 기반 자료구조가 객체를 빠르게 저장/검색하기 위해 사용합니다.

//동작 원리:
//1. HashSet에 객체 추가
// → hashCode() 호출하여 정수값 얻음
// → 이 값으로 저장할 "버킷(bucket)" 위치 결정
// → 해당 버킷에 객체 저장
//
//2. 객체 검색 시
// → hashCode()로 버킷 위치 바로 찾아감
// → 전체를 순회하지 않아서 O(1) 시간에 검색 완료

//왜 이전에는 안 했는가?
//이전에 사용한 String, Integer는 이미 hashCode()가 구현되어 있었습니다.
//
//String s = "hello";
//s.hashCode(); // String 클래스에 이미 구현됨
//
//하지만 SolDeskMember 같은 커스텀 클래스는 직접 구현해야 합니다.

//hashCode() 없이 HashSet에 넣으면?
//Object의 기본 hashCode()(메모리 주소 기반)를 사용하므로:
//• 같은 내용의 객체도 다른 hashCode를 가짐
//• 중복 제거가 제대로 안 됨
//• 순서가 완전히 무작위로 엉망

//hashCode() 구현 후:
//memberId를 hashCode로 사용하므로:
//• 같은 ID면 같은 hashCode
//• 중복 제거가 제대로 됨
//• 연속된 값이라 저장 위치가 비슷해져서 "우연히" 순서대로 보임

//정리:
//hashCode()는 HashSet/HashMap이 객체를 빠르게 찾기 위한 "주소번호"입니다.
//String/Integer는 이미 구현되어 있어서 몰랐지만,
//커스텀 객체는 직접 구현해야 합니다.

//============================================
//번외2. equals와 hashCode를 함께 오버라이드해야 하는 이유
//============================================

//HashSet/HashMap이 중복을 판단하는 과정:
//1단계: hashCode() 비교 (빠름)
// → 다르면 즉시 다른 객체로 판단, 끝
// → 같으면 2단계로 진행
//2단계: equals() 비교 (정확함)
// → true면 같은 객체 (중복)
// → false면 다른 객체 (해시 충돌)

//equals만 오버라이드하면?
//SolDeskMember m1 = new SolDeskMember(1001, "홍길동");
//SolDeskMember m2 = new SolDeskMember(1001, "홍길동");

//m1.equals(m2);  // true (오버라이드했으므로)
//m1.hashCode(); // 1234567 (Object 기본 구현, 메모리 주소 기반)
//m2.hashCode(); // 9876543 (다른 주소이므로 다른 값)

//HashSet에 추가하면:
//1단계: hashCode 비교 → 1234567 ≠ 9876543
//→ 다르므로 다른 객체로 판단, equals() 호출 안 함
//→ 중복인데도 둘 다 추가됨! (문제!)

//둘 다 오버라이드하면?
//m1.hashCode(); // 1001 (memberId 반환)
//m2.hashCode(); // 1001 (memberId 반환)

//HashSet에 추가하면:
//1단계: hashCode 비교 → 1001 == 1001
//2단계: equals 비교 → true
//→ 중복으로 판단, m2 추가 안 됨 (정상!)

//Java의 규칙:
//equals()가 true이면, hashCode()도 반드시 같아야 함

//정리:
//HashSet/HashMap은 성능을 위해 hashCode()를 먼저 확인합니다.
//equals()만 오버라이드하면 hashCode()가 달라서 중복 체크가 실패합니다.
//따라서 둘 다 같은 필드(예: memberId)를 기준으로 오버라이드해야 합니다

