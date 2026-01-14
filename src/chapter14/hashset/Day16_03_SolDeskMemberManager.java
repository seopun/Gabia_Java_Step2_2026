//#Set은 인터페이스 #
package chapter14.hashset;

import java.util.HashSet;
import java.util.Set;

public class Day16_03_SolDeskMemberManager {

	//HashSet 공간을 이용해서 멤버정보를 관리
	private Set<Day16_03_SolDeskMember> members;
	
	
	
	// 생성자를 통해서 객체의 메모리 확보
	public Day16_03_SolDeskMemberManager() {
		members = new HashSet<Day16_03_SolDeskMember>();
		
	}
	
	public void addMember(Day16_03_SolDeskMember member) {
		if(members.add(member)) {
			System.out.println(member.getMemberId()+"님 회원가입 완료");
		} else {
			System.out.println(member.getMemberId()+"는(은) 이미 존재하는 아이디입니다.");
		}
	}//addMember
	
	//출력
	public void showAllMember() {
		
		for(Day16_03_SolDeskMember member:members) {
			System.out.println(member);
		}
	}//showAllMember
	
	
	
	
}
//Set은 뭐야
//여기서는 add가 된다. list여서. 

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day16_03_SolDeskMemberManager.java
//주제: HashSet을 활용한 회원 관리 로직
//작성일: 2026년 1월 12일
//============================================
//
//[코드 핵심 개념 - Manager 패턴으로 회원 관리]
//→ Set에 회원을 추가하고 조회하는 비즈니스 로직을 Manager 클래스에 캡슐화합니다.
//
//1. "Set은 뭐야"
//→ 판단: (이전에 설명됨, 재확인)
//→ 설명: Set은 중복을 허용하지 않는 컬렉션 인터페이스입니다.
// HashSet, TreeSet 등의 상위 타입으로, "규칙"만 정의하고 실제 구현은 하위 클래스가 담당합니다.
//→ 관련 코드: private Set<Day16_03_SolDeskMember> members;
//
//2. "여기서는 add가 된다. list여서."
//→ 판단: (틀림/오해)
//→ 설명: add()가 되는 이유는 List여서가 아니라 Set이기 때문입니다.
// 
// 정확한 이해:
// • Set도 add() 메서드를 가지고 있습니다
// • List와 Set 모두 Collection 인터페이스를 상속받아서 add()를 사용합니다
// • List가 아니라 Set입니다
// 
// 차이점:
// • List.add(): 항상 추가됨, true 반환
// • Set.add(): 중복이면 추가 안 됨, false 반환
// 
// 코드에서의 동작:
// members.add(member)는 Set의 add()를 호출합니다.
// 같은 ID의 회원이 있으면 false를 반환하고, 없으면 true를 반환합니다.
//→ 올바른 멘탈 모델: Set도 add()를 가지고 있으며, 중복 체크 후 추가합니다.
//→ 관련 코드: if(members.add(member))
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• Set.add(E element) - 중복이 아니면 추가 후 true, 중복이면 false 반환
//• 향상된 for 루프 - for(타입 변수 : 컬렉션) 형태로 전체 순회
//• Manager 패턴 - 비즈니스 로직을 별도 클래스로 분리하는 설계 패턴
//
//============================================
//코드 동작 분석
//============================================
//• addMember() 메서드:
//members.add(member)의 반환값(boolean)으로 성공/실패를 판단합니다.
//true면 가입 완료, false면 중복 ID 메시지 출력.
//
//• showAllMember() 메서드:
//향상된 for 루프로 members의 모든 요소를 순회합니다.
//member.toString()이 자동 호출되어 "이름 회원님의 아이디는 ID입니다." 형식으로 출력됩니다.
//
//============================================
//막혔던 부분
//============================================
//• Set에서 add()를 사용할 수 있는지
//→ 검색어: "Java Set add 메서드", "Set vs List 메서드"
