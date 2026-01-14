//#
package chapter15.hashmap;

public class Day17_06_MemberHashMapMain {

	public static void main(String[] args) {

		Day17_06_MemberHashMap memberHashMap = new Day17_06_MemberHashMap();

		memberHashMap.addMember(new Day17_06_Member(1001, "이수정"));
		memberHashMap.addMember(new Day17_06_Member(1002, "박진영"));
		memberHashMap.addMember(new Day17_06_Member(1003, "김우진"));

		Day17_06_Member memberJung = new Day17_06_Member(1004, "정하나");
		memberHashMap.addMember(memberJung);

		memberHashMap.showAllMember();

		memberHashMap.removeMember(1002);
		// 중복이 안됨
		memberHashMap.addMember(new Day17_06_Member(1003, "김우진"));
		memberHashMap.showAllMember();
	}

}
//============================================
//코드 리뷰 및 분석 리포트
//파일: Day17_06_MemberHashMapMain.java
//주제: MemberHashMap 클래스 사용 (Main 실행부)
//작성일: 2026년 1월 13일
//============================================
//
//[코드 핵심 개념 - HashMap의 중복 방지 특성 확인]
//→ MemberHashMap 객체를 생성하고 Member를 추가/삭제하며 동작을 테스트했습니다.
//→ 같은 key(1003)로 재추가해도 중복되지 않고 덮어씌워지는 특성을 확인했습니다.
//
//1. "중복이 안됨"
//→ 판단: (맞음)
//→ 설명: HashMap은 key가 중복되면 value를 덮어씁니다.
//       
//       [동작 흐름]
//       1. addMember(new Member(1003, "김우진")) → {1003: "김우진"} 저장
//       2. 다시 addMember(new Member(1003, "김우진")) → 같은 key(1003)
//       3. 기존 값이 새 값으로 덮어씌워짐 (개수는 그대로)
//       
//       만약 이름이 다르면:
//       addMember(new Member(1003, "다른이름")) → {1003: "다른이름"}으로 변경됨
//       
//       실무에서는 이 특성을 "수정" 기능으로 활용합니다.
//       같은 id로 put하면 자동으로 업데이트됩니다.
//→ 관련 코드: memberHashMap.addMember(new Day17_06_Member(1003, "김우진"))
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• HashMap의 key 중복 처리 - 같은 key면 value 덮어쓰기
//└ 새 Entry가 추가되지 않고 기존 Entry의 value만 변경
//• 객체 생성 2가지 방법
//- 즉시 전달: addMember(new Member(...))
//- 변수 저장 후 전달: Member m = new Member(...); addMember(m)
//============================================
//보충 개념
//============================================
//• 중복 테스트 결과 예상
//초기 상태: {1001: "이수정", 1002: "박진영", 1003: "김우진", 1004: "정하나"}
//1002 삭제 후: {1001: "이수정", 1003: "김우진", 1004: "정하나"}
//1003 재추가: {1001: "이수정", 1003: "김우진", 1004: "정하나"} (변화 없음)

